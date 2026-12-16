-- -----------------------------------------------------------------------------------------------------
-- operations: leads, notas internas, modelos e envio de e-mails (outbox), auditoria de negócio e lock
-- dos jobs agendados. REGRAS §5.6, §6.20, §6.21; RNF-22, RNF-26, RNF-27; PA-05; T-09.06, T-09.08.
-- -----------------------------------------------------------------------------------------------------
create table lead (
	id               uuid          primary key,
	type             varchar(9)    not null,
	name             varchar(120),
	email            varchar(200)  not null,
	phone            varchar(30),
	company          varchar(120),
	interest         jsonb         not null default '{}',
	source           varchar(25)   not null,
	temperature      varchar(4)    not null default 'WARM',
	status           varchar(13)   not null default 'NEW',
	marketing_consent boolean      not null default false,
	assigned_to      uuid          references "user" (id) on delete set null,
	user_id          uuid          references "user" (id) on delete set null,
	last_contact_at  timestamptz,
	last_action      varchar(200),
	converted_at     timestamptz,
	discarded_at     timestamptz,
	created_at       timestamptz   not null default now(),
	updated_at       timestamptz   not null default now(),
	version          bigint        not null default 0,
	constraint ck_lead_type check (type in ('BUYER','ORGANIZER')),
	constraint ck_lead_email check (email = lower(email)),
	constraint ck_lead_source check (source in (
		'SIGNUP_WITHOUT_PURCHASE','WAITLIST','ORGANIZER_FORM','CAMPAIGN')),
	constraint ck_lead_temperature check (temperature in ('HOT','WARM','COLD')),
	constraint ck_lead_status check (status in (
		'NEW','CONTACTED','INTERESTED','PROPOSAL_SENT','CONVERTED','LOST','DISCARDED')),
	constraint ck_lead_converted check ((status = 'CONVERTED') = (converted_at is not null)),
	constraint ck_lead_discarded check ((status = 'DISCARDED') = (discarded_at is not null))
);

create unique index ux_lead_email on lead (type, email);
create index ix_lead_listing on lead (type, status, temperature, created_at desc);
create index ix_lead_name_search on lead using gin (search_text(coalesce(name, '') || ' ' || email) gin_trgm_ops);
-- PA-10: dados de leads sem consentimento (12 meses) e descartados (30 dias).
create index ix_lead_retention on lead (created_at) where not marketing_consent or status = 'DISCARDED';

-- Notas internas da equipe da plataforma (só a equipe vê).
create table internal_note (
	id           uuid           primary key,
	target_type  varchar(9)     not null,
	target_id    uuid           not null,
	text         varchar(2000)  not null,
	author_id    uuid           references "user" (id) on delete set null,
	author_name  varchar(120)   not null,
	created_at   timestamptz    not null default now(),
	constraint ck_internal_note_target_type check (target_type in ('ORGANIZER','ORDER','LEAD','EVENT'))
);

create index ix_internal_note_target on internal_note (target_type, target_id, created_at desc);

-- Modelos de e-mail com variáveis fixas por chave; a versão anterior fica guardada.
create table email_template (
	key         varchar(60)   primary key,
	name        varchar(120)  not null,
	subject     varchar(140)  not null,
	body        text          not null,
	variables   text[]        not null default '{}',
	sample_data jsonb         not null default '{}',  -- dados de exemplo da prévia e do envio de teste
	active      boolean       not null default true,
	mandatory   boolean       not null default false,
	revision    integer       not null default 1,
	updated_by  uuid          references "user" (id) on delete set null,
	updated_at  timestamptz   not null default now(),
	version     bigint        not null default 0,
	constraint ck_email_template_key check (key ~ '^[a-z][a-z0-9_]*$'),
	constraint ck_email_template_mandatory check (not mandatory or active)
);

create table email_template_revision (
	id            uuid          primary key,
	template_key  varchar(60)   not null references email_template (key) on delete cascade,
	revision      integer       not null,
	subject       varchar(140)  not null,
	body          text          not null,
	created_by    uuid          references "user" (id) on delete set null,
	created_at    timestamptz   not null default now(),
	constraint uq_email_template_revision unique (template_key, revision)
);

-- Outbox: e-mails gravados na mesma transação da ação; o PA-05 envia com até 6 tentativas.
create table email_outbox (
	id                   uuid          primary key,
	template_key         varchar(60)   references email_template (key) on delete set null,
	recipient            varchar(200)  not null,
	reply_to             varchar(200),
	subject              varchar(200)  not null,
	body_text            text          not null,
	body_html            text,
	attachments          jsonb         not null default '[]',
	related_type         varchar(20),
	related_id           uuid,
	status               varchar(8)    not null default 'PENDING',
	attempts             smallint      not null default 0,
	next_attempt_at      timestamptz   not null default now(),
	last_error           varchar(1000),
	provider_message_id  varchar(200),
	created_at           timestamptz   not null default now(),
	sent_at              timestamptz,
	constraint ck_email_outbox_recipient check (recipient = lower(recipient)),
	constraint ck_email_outbox_status check (status in ('PENDING','SENT','FAILED','BOUNCED')),
	constraint ck_email_outbox_attempts check (attempts between 0 and 6),
	constraint ck_email_outbox_sent check ((status = 'SENT') = (sent_at is not null))
);

create index ix_email_outbox_due on email_outbox (next_attempt_at) where status = 'PENDING';
create index ix_email_outbox_recipient on email_outbox (recipient, created_at desc);
create index ix_email_outbox_listing on email_outbox (status, created_at desc);
create index ix_email_outbox_related on email_outbox (related_type, related_id) where related_id is not null;
create index ix_email_outbox_created on email_outbox using brin (created_at);

-- Endereços com devolução definitiva ou reclamação: não recebem mais envios de marketing.
create table email_suppression (
	email       varchar(200)  primary key,
	reason      varchar(10)   not null,
	details     varchar(500),
	created_at  timestamptz   not null default now(),
	constraint ck_email_suppression_email check (email = lower(email)),
	constraint ck_email_suppression_reason check (reason in ('BOUNCE','COMPLAINT','UNSUBSCRIBE'))
);

-- Auditoria de negócio (RNF-27, §5.6): ações sensíveis com o significado de negócio, inclusive
-- leituras que os gatilhos não veem (visualização de documento KYC/meia, exportações). Só de inserção.
create table audit_event (
	id            bigint        generated always as identity primary key,
	occurred_at   timestamptz   not null default now(),
	actor_id      uuid,         -- sem FK: o histórico sobrevive à pessoa
	actor_name    varchar(150),
	actor_role    varchar(30),
	organizer_id  uuid,
	action        varchar(60)   not null,
	target_type   varchar(30)   not null,
	target_id     varchar(64),
	before_data   jsonb,
	after_data    jsonb,
	ip_address    inet,
	request_id    varchar(64)
);

create index ix_audit_event_target on audit_event (target_type, target_id, occurred_at desc);
create index ix_audit_event_actor on audit_event (actor_id, occurred_at desc) where actor_id is not null;
create index ix_audit_event_organizer on audit_event (organizer_id, occurred_at desc) where organizer_id is not null;
create index ix_audit_event_occurred on audit_event using brin (occurred_at);

create function audit_event_append_only() returns trigger
	language plpgsql as
$$
begin
	raise exception 'audit_event é só de inserção (% recusado)', tg_op using errcode = 'integrity_constraint_violation';
end;
$$;

create trigger trg_audit_event_append_only
	before update or delete on audit_event
	for each row execute function audit_event_append_only();

create trigger trg_audit_event_no_truncate
	before truncate on audit_event
	for each statement execute function audit_event_append_only();

-- Exportações grandes feitas em segundo plano (participantes acima de 5 mil, leads, financeiro): o
-- arquivo fica no storage privado e o link vai por e-mail.
create table export_job (
	id             uuid          primary key,
	organizer_id   uuid          references organizer (id) on delete cascade,  -- nulo = exportação do admin
	kind           varchar(12)   not null,
	filters        jsonb         not null default '{}',
	status         varchar(10)   not null default 'REQUESTED',
	file_id        uuid          references stored_file (id) on delete set null,
	row_count      integer,
	failure_reason varchar(1000),
	requested_by   uuid          references "user" (id) on delete set null,
	requested_at   timestamptz   not null default now(),
	completed_at   timestamptz,
	constraint ck_export_job_kind check (kind in ('PARTICIPANTS','LEADS','FINANCE','ORDERS')),
	constraint ck_export_job_status check (status in ('REQUESTED','PROCESSING','COMPLETED','FAILED')),
	constraint ck_export_job_completed check ((status = 'COMPLETED') = (file_id is not null and completed_at is not null))
);

create index ix_export_job_pending on export_job (requested_at) where status in ('REQUESTED','PROCESSING');
create index ix_export_job_organizer on export_job (organizer_id, requested_at desc) where organizer_id is not null;

-- Painel de jobs do admin (RNF-26): última execução, duração e erro de cada processo automático.
create table scheduled_job_run (
	id              bigint        generated always as identity primary key,
	job_name        varchar(64)   not null,
	status          varchar(9)    not null default 'RUNNING',
	processed_count integer       not null default 0,
	error_message   varchar(2000),
	started_at      timestamptz   not null default now(),
	finished_at     timestamptz,
	constraint ck_scheduled_job_run_status check (status in ('RUNNING','SUCCEEDED','FAILED')),
	constraint ck_scheduled_job_run_finished check ((status = 'RUNNING') = (finished_at is null))
);

create index ix_scheduled_job_run_job on scheduled_job_run (job_name, started_at desc);
create index ix_scheduled_job_run_started on scheduled_job_run using brin (started_at);

-- Lock dos jobs agendados (ShedLock, RNF-26): cada job roda uma vez por ciclo mesmo com várias instâncias.
create table shedlock (
	name        varchar(64)   primary key,
	lock_until  timestamptz   not null,
	locked_at   timestamptz   not null,
	locked_by   varchar(255)  not null
);
