-- -----------------------------------------------------------------------------------------------------
-- organizer: produtoras, verificação (KYC), equipe e conta bancária. REGRAS §3.1, §6.2, §6.3, §6.4.
-- -----------------------------------------------------------------------------------------------------
create table organizer (
	id                     uuid          primary key,
	owner_user_id          uuid          not null references "user" (id),
	public_name            varchar(120)  not null,
	document_type          varchar(4)    not null,
	document_number        varchar(14)   not null,
	legal_name             varchar(160),
	responsible_name       varchar(120),
	responsible_cpf        varchar(11),
	phone                  varchar(30),
	address                varchar(200),
	status                 varchar(10)   not null default 'PENDING',
	status_reason          varchar(500),
	service_fee_rate       numeric(5,2)  not null default 10.00,  -- percentual (P38)
	dashboard_preferences  jsonb         not null default '{}',
	verified_at            timestamptz,
	created_at             timestamptz   not null default now(),
	updated_at             timestamptz   not null default now(),
	version                bigint        not null default 0,
	constraint uq_organizer_owner unique (owner_user_id),
	constraint uq_organizer_document unique (document_number),
	constraint ck_organizer_document_type check (document_type in ('CPF','CNPJ')),
	constraint ck_organizer_document_number check (
		(document_type = 'CPF' and document_number ~ '^[0-9]{11}$') or
		(document_type = 'CNPJ' and document_number ~ '^[0-9]{14}$')),
	constraint ck_organizer_responsible_cpf check (responsible_cpf ~ '^[0-9]{11}$'),
	constraint ck_organizer_status check (status in ('PENDING','VERIFIED','REJECTED')),
	constraint ck_organizer_rejected_reason check (status <> 'REJECTED' or status_reason is not null),
	constraint ck_organizer_service_fee_rate check (service_fee_rate between 0 and 30)
);

create index ix_organizer_status on organizer (status, created_at);
create index ix_organizer_name_search on organizer using gin (search_text(public_name) gin_trgm_ops);

alter table consent_record
	add constraint fk_consent_record_organizer foreign key (organizer_id) references organizer (id) on delete cascade;

-- Documentos de verificação: a lista nasce com o cadastro conforme o tipo (CPF/CNPJ); Alvará/AVCB entra
-- quando um evento com lotação acima de 5 mil é enviado à análise.
create table organizer_document (
	id                uuid          primary key,
	organizer_id      uuid          not null references organizer (id) on delete cascade,
	type              varchar(30)   not null,
	status            varchar(12)   not null default 'MISSING',
	rejection_reason  varchar(500),
	file_id           uuid          references stored_file (id) on delete set null,
	submitted_at      timestamptz,
	decided_by        uuid          references "user" (id) on delete set null,
	decided_at        timestamptz,
	created_at        timestamptz   not null default now(),
	updated_at        timestamptz   not null default now(),
	version           bigint        not null default 0,
	constraint uq_organizer_document_type unique (organizer_id, type),
	constraint ck_organizer_document_type check (type in (
		'IDENTITY_FRONT','IDENTITY_BACK','SELFIE_WITH_DOCUMENT','PROOF_OF_ADDRESS','BANK_ACCOUNT_PROOF',
		'COMPANY_REGISTRATION','RESPONSIBLE_IDENTITY_FRONT','RESPONSIBLE_IDENTITY_BACK','RESPONSIBLE_SELFIE',
		'COMPANY_PROOF_OF_ADDRESS','VENUE_PERMIT')),
	constraint ck_organizer_document_status check (status in ('MISSING','UNDER_REVIEW','APPROVED','REJECTED')),
	constraint ck_organizer_document_rejected check (status <> 'REJECTED' or rejection_reason is not null)
);

-- Fila do admin (documentos em análise) e contador do menu "Organizadores".
create index ix_organizer_document_review on organizer_document (submitted_at) where status = 'UNDER_REVIEW';
create index ix_organizer_document_file on organizer_document (file_id) where file_id is not null;

-- Equipe do organizador. Um e-mail pertence a uma só conta de organizador (como dono ou membro).
create table organizer_member (
	id            uuid          primary key,
	organizer_id  uuid          not null references organizer (id) on delete cascade,
	user_id       uuid          references "user" (id) on delete set null,
	name          varchar(120)  not null,
	email         varchar(200)  not null,
	role          varchar(15)   not null,
	status        varchar(10)   not null default 'INVITED',
	invited_by    uuid          references "user" (id) on delete set null,
	activated_at  timestamptz,
	created_at    timestamptz   not null default now(),
	updated_at    timestamptz   not null default now(),
	version       bigint        not null default 0,
	constraint ck_organizer_member_email check (email = lower(email)),
	constraint ck_organizer_member_role check (role in ('ADMINISTRATOR','EDITOR','FINANCE','CHECKIN_ONLY')),
	constraint ck_organizer_member_status check (status in ('INVITED','ACTIVE')),
	constraint ck_organizer_member_active check (status <> 'ACTIVE' or activated_at is not null)
);

create unique index ux_organizer_member_email on organizer_member (email);
create index ix_organizer_member_organizer on organizer_member (organizer_id, status);
-- Resolução do papel a cada pedido à API (RNF-17).
create unique index ux_organizer_member_user on organizer_member (user_id) where user_id is not null;

-- Conta de recebimento (uma por organizador). O titular precisa ser o do documento da produtora.
create table bank_account (
	organizer_id     uuid          primary key references organizer (id) on delete cascade,
	bank_code        varchar(3)    not null,
	branch_number    varchar(10)   not null,
	account_number   varchar(20)   not null,
	account_type     varchar(10)   not null,
	holder_name      varchar(160)  not null,
	holder_document  varchar(14)   not null,
	updated_by       uuid          references "user" (id) on delete set null,
	created_at       timestamptz   not null default now(),
	updated_at       timestamptz   not null default now(),
	version          bigint        not null default 0,
	constraint ck_bank_account_bank_code check (bank_code ~ '^[0-9]{3}$'),
	constraint ck_bank_account_account_number check (length(regexp_replace(account_number, '[^0-9]', '', 'g')) >= 5),
	constraint ck_bank_account_type check (account_type in ('CHECKING','SAVINGS','PAYMENT')),
	constraint ck_bank_account_holder_document check (holder_document ~ '^([0-9]{11}|[0-9]{14})$')
);
