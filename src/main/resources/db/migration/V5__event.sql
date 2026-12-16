-- -----------------------------------------------------------------------------------------------------
-- event: eventos e sessões, configurações de venda, tipos de ingresso e lotes, moderação, lista de
-- espera, comunicados e a projeção de leitura da vitrine. REGRAS §6.6 a §6.11 e §6.16.
-- Sessão = evento filho (series_id aponta para o principal).
-- -----------------------------------------------------------------------------------------------------
create table event (
	id                    uuid          primary key,
	organizer_id          uuid          not null references organizer (id) on delete cascade,
	series_id             uuid          references event (id) on delete cascade,
	venue_id              uuid          references venue (id) on delete set null,
	title                 varchar(140)  not null,
	subtitle              varchar(160),
	slug                  varchar(160)  not null,
	category              varchar(20),
	genre                 varchar(120),
	audience              varchar(120)  not null default 'Todos os públicos',
	age_rating            varchar(6)    not null default 'FREE',
	keywords              varchar(300),
	summary               varchar(160),
	description           varchar(4000),
	background_color      varchar(7),
	cover_file_id         uuid          references stored_file (id) on delete set null,
	starts_at             timestamptz,
	ends_at               timestamptz,
	gates_open_at         timestamptz,
	time_zone             varchar(40)   not null default 'America/Sao_Paulo',
	online                boolean       not null default false,
	online_link           varchar(500),
	venue_name            varchar(120),
	venue_address         varchar(200),
	venue_city            varchar(80),
	session_name          varchar(60),
	session_description   varchar(300),
	page_sections         jsonb         not null default '[]',
	map_adjustments       jsonb         not null default '{}',
	-- Configurações de venda (§6.10)
	refund_policy         varchar(10)   not null default 'DAYS',
	refund_days           smallint      not null default 7,
	show_remaining        boolean       not null default true,
	group_tickets_by      varchar(7)    not null default 'SESSION',
	allow_transfer        boolean       not null default true,
	service_fee_payer     varchar(9)    not null default 'BUYER',
	visibility            varchar(7)    not null default 'PUBLIC',
	payment_methods       text[]        not null default array['PIX','CREDIT_CARD','BOLETO'],
	ask_birth_date        boolean       not null default false,
	custom_question       varchar(120),
	half_price_document   varchar(12)   not null default 'AT_ENTRANCE',
	sales_goal            integer,
	-- Ciclo de vida
	status                varchar(17)   not null default 'DRAFT',
	checkin_code          varchar(7)    not null,
	approve_new_devices   boolean       not null default true,
	view_count            bigint        not null default 0,
	submitted_at          timestamptz,
	published_at          timestamptz,
	ended_at              timestamptz,
	cancelled_at          timestamptz,
	cancellation_reason   varchar(500),
	created_at            timestamptz   not null default now(),
	updated_at            timestamptz   not null default now(),
	version               bigint        not null default 0,
	constraint ck_event_not_own_series check (series_id <> id),
	constraint ck_event_category check (category in (
		'MUSIC','THEATER','COMEDY','SPORTS','COURSES_AND_TALKS','KIDS','PARTIES','GASTRONOMY')),
	constraint ck_event_age_rating check (age_rating in ('FREE','AGE_10','AGE_12','AGE_14','AGE_16','AGE_18')),
	constraint ck_event_background_color check (background_color ~ '^#[0-9A-Fa-f]{6}$'),
	constraint ck_event_period check (ends_at is null or starts_at is null or ends_at >= starts_at),
	constraint ck_event_online check (not online or (venue_id is null and venue_name is null)),
	constraint ck_event_page_sections check (jsonb_typeof(page_sections) = 'array' and jsonb_array_length(page_sections) <= 30),
	constraint ck_event_refund_policy check (refund_policy in ('DAYS','HOURS_48','NONE')),
	constraint ck_event_refund_days check (refund_days between 1 and 30),
	constraint ck_event_group_tickets_by check (group_tickets_by in ('SESSION','TICKET')),
	constraint ck_event_service_fee_payer check (service_fee_payer in ('BUYER','ORGANIZER')),
	constraint ck_event_visibility check (visibility in ('PUBLIC','PRIVATE')),
	constraint ck_event_payment_methods check (
		cardinality(payment_methods) >= 1 and payment_methods <@ array['PIX','CREDIT_CARD','BOLETO']::text[]),
	constraint ck_event_half_price_document check (half_price_document in ('NOT_REQUIRED','AT_ENTRANCE','AT_PURCHASE')),
	constraint ck_event_sales_goal check (sales_goal between 1 and 1000000),
	constraint ck_event_status check (status in (
		'DRAFT','IN_REVIEW','CHANGES_REQUESTED','PUBLISHED','ENDED','REJECTED','CANCELLED')),
	constraint ck_event_checkin_code check (checkin_code ~ '^[A-Z]{2}-[A-Z0-9]{4}$'),
	constraint ck_event_cancelled check ((status = 'CANCELLED') = (cancelled_at is not null))
);

create unique index ux_event_checkin_code on event (checkin_code);
-- "Meus eventos": filtros por status do organizador, só eventos principais.
create index ix_event_organizer_status on event (organizer_id, status, starts_at) where series_id is null;
create index ix_event_series on event (series_id, starts_at) where series_id is not null;
create index ix_event_venue on event (venue_id) where venue_id is not null;
-- PA-03 (encerrar eventos publicados).
create index ix_event_published_period on event (ends_at, starts_at) where status = 'PUBLISHED';
create index ix_event_title_search on event using gin (search_text(title) gin_trgm_ops);

-- Tipos de ingresso: tipos com o mesmo nome e setor formam a sequência de lotes, pela posição.
-- sold_quantity conta pagos, reembolso pedido, chargeback e pendentes não expirados; é atualizado na
-- mesma transação da venda com SELECT ... FOR UPDATE (RNF-23).
create table ticket_type (
	id                  uuid          primary key,
	event_id            uuid          not null references event (id) on delete cascade,
	name                varchar(80)   not null,
	description         varchar(200),
	sector_key          varchar(60),
	batch_name          varchar(40)   not null default '1º lote',
	price_cents         bigint        not null,
	quantity            integer       not null,
	sold_quantity       integer       not null default 0,
	half_price_allowed  boolean       not null default true,
	max_per_order       smallint      not null default 6,
	sales_end_at        timestamptz,
	turnover_mode       varchar(12)   not null default 'ON_SELL_OUT',
	position            integer       not null,
	created_at          timestamptz   not null default now(),
	updated_at          timestamptz   not null default now(),
	version             bigint        not null default 0,
	constraint ck_ticket_type_price check (price_cents >= 0),
	constraint ck_ticket_type_quantity check (quantity > 0 and sold_quantity between 0 and quantity),
	constraint ck_ticket_type_max_per_order check (max_per_order between 1 and 20),
	constraint ck_ticket_type_turnover_mode check (turnover_mode in ('ON_SELL_OUT','ON_DATE','FIRST'))
);

create index ix_ticket_type_event on ticket_type (event_id, position);
create unique index ux_ticket_type_batch on ticket_type (event_id, name, coalesce(sector_key, ''), batch_name);

-- Moderação: um evento tem no máximo um item aberto; nova mudança sensível acumula nele (§6.11).
create table event_moderation (
	id                  uuid          primary key,
	event_id            uuid          not null references event (id) on delete cascade,
	type                varchar(12)   not null,
	status              varchar(7)    not null default 'OPEN',
	changes             jsonb         not null default '[]',
	automatic_checks    jsonb         not null default '[]',
	risk_score          smallint,
	decision            varchar(15),
	requested_items     text[]        not null default '{}',
	rejection_reason    varchar(120),
	message             varchar(2000),
	deadline_days       smallint,
	organizer_response  varchar(1000),
	organizer_responded_at timestamptz,
	opening_note        varchar(500),  -- motivo da reabertura de uma decisão
	decided_by          uuid          references "user" (id) on delete set null,
	decided_at          timestamptz,
	opened_at           timestamptz   not null default now(),
	updated_at          timestamptz   not null default now(),
	version             bigint        not null default 0,
	constraint ck_event_moderation_type check (type in ('NEW','EDIT','RESUBMISSION')),
	constraint ck_event_moderation_status check (status in ('OPEN','DECIDED')),
	constraint ck_event_moderation_decision check (decision in ('APPROVE','REQUEST_CHANGES','REJECT')),
	constraint ck_event_moderation_decided check ((status = 'DECIDED') = (decision is not null and decided_at is not null)),
	constraint ck_event_moderation_changes_requested check (
		decision is distinct from 'REQUEST_CHANGES' or (cardinality(requested_items) between 1 and 12 and deadline_days is not null)),
	constraint ck_event_moderation_rejected check (decision is distinct from 'REJECT' or rejection_reason is not null),
	constraint ck_event_moderation_deadline check (deadline_days between 1 and 30),
	constraint ck_event_moderation_risk check (risk_score between 0 and 100)
);

create unique index ux_event_moderation_open on event_moderation (event_id) where status = 'OPEN';
create index ix_event_moderation_queue on event_moderation (status, type, opened_at);
create index ix_event_moderation_event on event_moderation (event_id, opened_at desc);

-- Lista de espera (§6.16, PA-07). Uma inscrição ativa por e-mail e evento.
create table waitlist_entry (
	id                  uuid          primary key,
	event_id            uuid          not null references event (id) on delete cascade,
	user_id             uuid          references "user" (id) on delete set null,
	name                varchar(120),
	email               varchar(200)  not null,
	phone               varchar(30),
	whatsapp_opt_in     boolean       not null default false,
	quantity            smallint      not null,
	status              varchar(9)    not null default 'WAITING',
	access_token_hash   varchar(64),  -- link exclusivo enviado no aviso de vaga
	notified_at         timestamptz,
	offer_expires_at    timestamptz,
	purchased_order_id  uuid,         -- FK para customer_order em V7
	left_at             timestamptz,
	created_at          timestamptz   not null default now(),
	updated_at          timestamptz   not null default now(),
	version             bigint        not null default 0,
	constraint ck_waitlist_entry_email check (email = lower(email)),
	constraint ck_waitlist_entry_quantity check (quantity between 1 and 6),
	constraint ck_waitlist_entry_status check (status in ('WAITING','NOTIFIED','PURCHASED','EXPIRED','LEFT')),
	constraint ck_waitlist_entry_notified check (status <> 'NOTIFIED' or (notified_at is not null and offer_expires_at is not null))
);

create unique index ux_waitlist_entry_active on waitlist_entry (event_id, email) where status in ('WAITING','NOTIFIED');
-- Posição na fila = ordem de entrada entre os que aguardam.
create index ix_waitlist_entry_queue on waitlist_entry (event_id, created_at) where status = 'WAITING';
create index ix_waitlist_entry_offer_expiry on waitlist_entry (offer_expires_at) where status = 'NOTIFIED';
create index ix_waitlist_entry_email on waitlist_entry (email);
create index ix_waitlist_entry_user on waitlist_entry (user_id) where user_id is not null;

-- Comunicados aos participantes e "avisar interessados" (limites: P39 e P40).
create table event_broadcast (
	id               uuid           primary key,
	event_id         uuid           not null references event (id) on delete cascade,
	kind             varchar(12)    not null,
	subject          varchar(140),
	message          varchar(3000),
	recipient_count  integer        not null default 0,
	author_id        uuid           references "user" (id) on delete set null,
	created_at       timestamptz    not null default now(),
	constraint ck_event_broadcast_kind check (kind in ('PARTICIPANTS','INTERESTED')),
	constraint ck_event_broadcast_content check (kind <> 'PARTICIPANTS' or (subject is not null and message is not null)),
	constraint ck_event_broadcast_recipients check (recipient_count >= 0)
);

create index ix_event_broadcast_event on event_broadcast (event_id, kind, created_at desc);

-- Projeção de leitura da vitrine e da busca (T-02.01, T-02.02): um registro por evento principal
-- visível, atualizado por eventos de domínio, para não contar vendas a cada consulta.
create table event_showcase (
	event_id          uuid          primary key references event (id) on delete cascade,
	title             varchar(140)  not null,
	subtitle          varchar(160),
	slug              varchar(160)  not null,
	category          varchar(20),
	genre             varchar(120),
	keywords          varchar(300),
	summary           varchar(160),
	cover_url         varchar(2048),
	background_color  varchar(7),
	starts_at         timestamptz   not null,
	ends_at           timestamptz,
	online            boolean       not null,
	venue_name        varchar(120),
	city              varchar(80),
	organizer_name    varchar(120)  not null,
	min_price_cents   bigint,
	capacity          integer       not null default 0,
	sold              integer       not null default 0,
	session_count     integer       not null default 1,
	sold_out          boolean       not null default false,
	trending          boolean       not null default false,
	visible_until     timestamptz   not null,  -- fim + 6 h
	search_vector     tsvector generated always as (
		setweight(to_tsvector('portuguese'::regconfig, immutable_unaccent(coalesce(title, ''))), 'A') ||
		setweight(to_tsvector('portuguese'::regconfig, immutable_unaccent(coalesce(genre, '') || ' ' || coalesce(keywords, '') || ' ' || coalesce(category, ''))), 'B') ||
		setweight(to_tsvector('portuguese'::regconfig, immutable_unaccent(coalesce(subtitle, '') || ' ' || coalesce(venue_name, '') || ' ' || coalesce(city, '') || ' ' || organizer_name || ' ' || coalesce(summary, ''))), 'C')
	) stored,
	refreshed_at      timestamptz   not null default now(),
	constraint ck_event_showcase_min_price check (min_price_cents >= 0),
	constraint ck_event_showcase_counts check (capacity >= 0 and sold >= 0 and session_count >= 1)
);

create index ix_event_showcase_search on event_showcase using gin (search_vector);
create index ix_event_showcase_starts on event_showcase (starts_at, visible_until);
create index ix_event_showcase_city on event_showcase (search_text(city), starts_at);
create index ix_event_showcase_category on event_showcase (category, starts_at);
create index ix_event_showcase_price on event_showcase (min_price_cents);
create index ix_event_showcase_trending on event_showcase (sold desc) where trending;
