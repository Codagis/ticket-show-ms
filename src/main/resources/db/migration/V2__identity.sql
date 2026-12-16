-- -----------------------------------------------------------------------------------------------------
-- identity: contas de pessoas (perfil local ligado ao Keycloak), papéis, consentimentos LGPD, cartão
-- salvo, aparelhos para push e pedidos do titular (exportação e exclusão). REGRAS §3, §5.7, §6.1.
-- Login, senha, 2FA e bloqueio por tentativas são do Keycloak: aqui não há senha.
-- -----------------------------------------------------------------------------------------------------
create table "user" (
	id                   uuid          primary key,
	external_subject     varchar(64)   not null,  -- "sub" do token do Keycloak
	name                 varchar(120)  not null,
	email                varchar(200)  not null,
	cpf                  varchar(11),
	phone                varchar(30),
	interest_genres      text[]        not null default '{}',
	marketing_consent    boolean       not null default false,
	terms_version        varchar(20),
	terms_accepted_at    timestamptz,
	auth_provider        varchar(10)   not null default 'PASSWORD',
	status               varchar(10)   not null default 'ACTIVE',
	closed_at            timestamptz,
	created_at           timestamptz   not null default now(),
	updated_at           timestamptz   not null default now(),
	version              bigint        not null default 0,
	constraint uq_user_external_subject unique (external_subject),
	constraint ck_user_email check (email = lower(email) and email ~ '^[^@\s]+@[^@\s]+\.[^@\s]+$'),
	constraint ck_user_cpf check (cpf ~ '^[0-9]{11}$'),
	constraint ck_user_interest_genres check (interest_genres <@ array[
		'MUSIC','THEATER','COMEDY','SPORTS','COURSES_AND_TALKS','KIDS','PARTIES','GASTRONOMY']::text[]),
	constraint ck_user_auth_provider check (auth_provider in ('PASSWORD','GOOGLE','APPLE')),
	constraint ck_user_status check (status in ('ACTIVE','CLOSED')),
	constraint ck_user_closed check ((status = 'CLOSED') = (closed_at is not null)),
	constraint ck_user_terms check ((terms_version is null) = (terms_accepted_at is null))
);

-- E-mail único entre contas ativas (a conta encerrada é anonimizada e libera o e-mail).
create unique index ux_user_email on "user" (email) where status = 'ACTIVE';
create index ix_user_cpf on "user" (cpf) where cpf is not null;

alter table stored_file
	add constraint fk_stored_file_uploaded_by foreign key (uploaded_by) references "user" (id) on delete set null;

-- Papéis vêm do banco (fonte de verdade), não do token. Subpapéis da equipe da plataforma: P18.
create table user_role (
	user_id     uuid         not null references "user" (id) on delete cascade,
	role        varchar(25)  not null,
	granted_by  uuid         references "user" (id) on delete set null,
	granted_at  timestamptz  not null default now(),
	constraint pk_user_role primary key (user_id, role),
	constraint ck_user_role_role check (role in (
		'PARTICIPANT','ORGANIZER',
		'PLATFORM_SUPER_ADMIN','PLATFORM_OPERATIONS','PLATFORM_FINANCE','PLATFORM_COMMERCIAL'))
);

create index ix_user_role_role on user_role (role);

-- Registro versionado de cada consentimento dado ou revogado (RNF-28, §5.7). Quem compra sem conta é
-- identificado só pelo e-mail. ORGANIZER_OFFERS vale para um organizador (P25).
create table consent_record (
	id              uuid          primary key,
	user_id         uuid          references "user" (id) on delete set null,
	email           varchar(200)  not null,
	type            varchar(20)   not null,
	organizer_id    uuid,         -- FK para organizer em V3
	granted         boolean       not null,
	text_version    varchar(20)   not null,
	source          varchar(20)   not null,
	ip_address      inet,
	recorded_at     timestamptz   not null default now(),
	constraint ck_consent_record_email check (email = lower(email)),
	constraint ck_consent_record_type check (type in ('TERMS','MARKETING','ORGANIZER_OFFERS','WAITLIST_WHATSAPP')),
	constraint ck_consent_record_source check (source in ('SIGNUP','PROFILE','CHECKOUT','WAITLIST','EMAIL_LINK','ADMIN')),
	constraint ck_consent_record_organizer check ((type = 'ORGANIZER_OFFERS') = (organizer_id is not null))
);

-- Situação atual: o último registro por (e-mail, tipo, organizador).
create index ix_consent_record_lookup on consent_record (email, type, organizer_id, recorded_at desc);
create index ix_consent_record_user on consent_record (user_id) where user_id is not null;

-- Cartão salvo: só o token do PSP, últimos 4 dígitos e validade; nunca o número (§6.1).
create table saved_card (
	id            uuid          primary key,
	user_id       uuid          not null references "user" (id) on delete cascade,
	psp_provider  varchar(20)   not null,
	psp_token     varchar(255)  not null,
	brand         varchar(20),
	last_four     varchar(4)    not null,
	holder_name   varchar(120)  not null,
	expiry_month  smallint      not null,
	expiry_year   smallint      not null,
	created_at    timestamptz   not null default now(),
	constraint uq_saved_card_user unique (user_id),
	constraint ck_saved_card_last_four check (last_four ~ '^[0-9]{4}$'),
	constraint ck_saved_card_expiry check (expiry_month between 1 and 12 and expiry_year between 2000 and 2100)
);

-- Aparelhos para notificação push dos apps (RNF-22, P34).
create table push_device (
	id            uuid          primary key,
	user_id       uuid          not null references "user" (id) on delete cascade,
	token         varchar(512)  not null,
	app           varchar(15)   not null,
	platform      varchar(10)   not null,
	last_seen_at  timestamptz   not null default now(),
	created_at    timestamptz   not null default now(),
	constraint uq_push_device_token unique (token),
	constraint ck_push_device_app check (app in ('CUSTOMER','ORGANIZER')),
	constraint ck_push_device_platform check (platform in ('ANDROID','IOS','WEB'))
);

create index ix_push_device_user on push_device (user_id);

-- Pedidos do titular dos dados (LGPD): exportação (1 por dia) e exclusão da conta (T-01.03).
create table data_subject_request (
	id            uuid          primary key,
	user_id       uuid          not null references "user" (id) on delete cascade,
	type          varchar(10)   not null,
	status        varchar(12)   not null default 'REQUESTED',
	file_id       uuid          references stored_file (id) on delete set null,
	link_expires_at timestamptz,
	failure_reason varchar(500),
	requested_at  timestamptz   not null default now(),
	completed_at  timestamptz,
	constraint ck_data_subject_request_type check (type in ('EXPORT','DELETION')),
	constraint ck_data_subject_request_status check (status in ('REQUESTED','PROCESSING','COMPLETED','FAILED'))
);

create index ix_data_subject_request_user on data_subject_request (user_id, type, requested_at desc);
create index ix_data_subject_request_pending on data_subject_request (requested_at) where status in ('REQUESTED','PROCESSING');
