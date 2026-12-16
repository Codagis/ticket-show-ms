-- -----------------------------------------------------------------------------------------------------
-- checkin: equipe de portaria (sem conta), tokens por aparelho, chave de assinatura do QR por evento e
-- leituras de check-in. REGRAS §6.17, §6.18; RNF-24; PA-09.
-- -----------------------------------------------------------------------------------------------------
create table checkin_staff (
	id                  uuid          primary key,
	organizer_id        uuid          not null references organizer (id) on delete cascade,
	event_id            uuid          not null references event (id) on delete cascade,
	name                varchar(120)  not null,
	contact             varchar(200)  not null,
	contact_normalized  varchar(200)  not null,  -- e-mail minúsculo ou celular só com dígitos
	contact_type        varchar(5)    not null,
	role                varchar(10)   not null default 'GATE',
	gate                varchar(60),             -- nulo = todos os portões
	scope               varchar(10)   not null default 'EVENT',
	validity            varchar(13)   not null default 'END_OF_EVENT',
	status              varchar(9)    not null default 'INVITED',
	last_used_at        timestamptz,
	created_by          uuid          references "user" (id) on delete set null,
	created_at          timestamptz   not null default now(),
	updated_at          timestamptz   not null default now(),
	version             bigint        not null default 0,
	constraint uq_checkin_staff_contact unique (event_id, contact_normalized),
	constraint ck_checkin_staff_contact_type check (contact_type in ('EMAIL','PHONE')),
	constraint ck_checkin_staff_contact check (
		(contact_type = 'EMAIL' and contact_normalized ~ '^[^@\s]+@[^@\s]+\.[^@\s]+$' and contact_normalized = lower(contact_normalized)) or
		(contact_type = 'PHONE' and contact_normalized ~ '^[0-9]{10,13}$')),
	constraint ck_checkin_staff_role check (role in ('GATE','SUPERVISOR')),
	constraint ck_checkin_staff_scope check (scope in ('EVENT','ALL_EVENTS')),
	constraint ck_checkin_staff_validity check (validity in ('END_OF_EVENT','END_OF_DAY','UNTIL_REMOVED')),
	constraint ck_checkin_staff_status check (status in ('INVITED','REQUESTED','ACTIVE','PAUSED'))
);

create index ix_checkin_staff_event on checkin_staff (event_id, status);
-- Entrada na portaria pelo contato em qualquer evento do organizador (escopo "todos os eventos").
create index ix_checkin_staff_organizer_contact on checkin_staff (organizer_id, contact_normalized);

alter table ticket
	add constraint fk_ticket_checked_in_by_staff foreign key (checked_in_by_staff_id) references checkin_staff (id) on delete set null;

-- Um token por aparelho; guardado só como hash. Aparelho de pessoa não cadastrada com "aprovar novos
-- aparelhos" ligado nasce sem approved_at e só vale depois que o organizador aprova (o app consulta
-- de novo a cada 10 s com o id do pedido).
create table checkin_staff_token (
	id            uuid          primary key,
	staff_id      uuid          not null references checkin_staff (id) on delete cascade,
	token_hash    varchar(64)   not null,
	device_name   varchar(120),
	created_at    timestamptz   not null default now(),
	approved_at   timestamptz,
	last_used_at  timestamptz,
	expires_at    timestamptz,
	revoked_at    timestamptz,
	constraint uq_checkin_staff_token_hash unique (token_hash),
	constraint ck_checkin_staff_token_hash check (token_hash ~ '^[0-9a-f]{64}$')
);

create index ix_checkin_staff_token_staff on checkin_staff_token (staff_id) where revoked_at is null;
-- PA-09: revogar tokens vencidos.
create index ix_checkin_staff_token_expiry on checkin_staff_token (expires_at) where revoked_at is null and expires_at is not null;

-- Chave Ed25519 por evento para assinar os QR: a pública vai para o app de check-in (validação
-- offline); a privada fica no cofre e aqui só a sua referência.
create table event_signing_key (
	event_id            uuid          primary key references event (id) on delete cascade,
	algorithm           varchar(10)   not null default 'ED25519',
	public_key          text          not null,
	private_key_ref     varchar(255)  not null,
	created_at          timestamptz   not null default now(),
	rotated_at          timestamptz,
	constraint ck_event_signing_key_algorithm check (algorithm in ('ED25519'))
);

-- Toda leitura é gravada, inclusive as inválidas. Volume alto e só de inserção: chave bigint.
-- Leituras offline chegam em lote; repetir o mesmo (staff, id local) é idempotente.
create table checkin_scan (
	id               bigint        generated always as identity primary key,
	event_id         uuid          not null references event (id) on delete cascade,
	ticket_id        uuid          references ticket (id) on delete set null,
	staff_id         uuid          references checkin_staff (id) on delete set null,
	scanned_content  varchar(512)  not null,
	result           varchar(12)   not null,
	gate             varchar(60),
	device_local_id  uuid          not null,
	scanned_at       timestamptz   not null,
	received_at      timestamptz   not null default now(),
	constraint ck_checkin_scan_result check (result in (
		'VALID','ALREADY_USED','INVALID','OTHER_EVENT','CANCELLED','REFUNDED'))
);

create unique index ux_checkin_scan_device on checkin_scan (staff_id, device_local_id);
create index ix_checkin_scan_event on checkin_scan (event_id, scanned_at desc);
create index ix_checkin_scan_ticket on checkin_scan (ticket_id, scanned_at) where ticket_id is not null;
-- Limpeza após 6 meses (PA-10).
create index ix_checkin_scan_received on checkin_scan using brin (received_at);
