-- -----------------------------------------------------------------------------------------------------
-- venue: locais do organizador, plantas enviadas e mapa de lugares montado pela equipe. REGRAS §6.5.
-- O mapa é um documento JSON (schema mapa.v1 do pacote mapa-lugares). O rascunho da equipe nunca é
-- mostrado ao organizador nem ao comprador.
-- -----------------------------------------------------------------------------------------------------
create table venue (
	id                         uuid          primary key,
	organizer_id               uuid          not null references organizer (id) on delete cascade,
	name                       varchar(120)  not null,
	address                    varchar(200),
	city                       varchar(80),
	map_status                 varchar(15)   not null default 'AWAITING_BUILD',
	map_request_open           boolean       not null default true,
	published_map              jsonb,
	published_map_at           timestamptz,
	draft_map                  jsonb,
	draft_saved_at             timestamptz,
	draft_saved_by             uuid          references "user" (id) on delete set null,
	sellable_capacity          integer       not null default 0,
	sector_count               integer       not null default 0,
	current_floor_plan_file_id uuid          references stored_file (id) on delete set null,
	background_file_id         uuid          references stored_file (id) on delete set null,
	created_at                 timestamptz   not null default now(),
	updated_at                 timestamptz   not null default now(),
	deleted_at                 timestamptz,
	version                    bigint        not null default 0,
	constraint ck_venue_map_status check (map_status in ('AWAITING_BUILD','IN_REVIEW','READY','NO_MAP')),
	constraint ck_venue_published_map check ((map_status in ('IN_REVIEW','READY')) = (published_map is not null)),
	constraint ck_venue_capacity check (sellable_capacity between 0 and 60000 and sector_count >= 0)
);

create index ix_venue_organizer on venue (organizer_id, name) where deleted_at is null;
-- Fila "Mapas de locais" do admin (abas Aguardando / Em revisão).
create index ix_venue_map_queue on venue (map_status, updated_at) where map_request_open and deleted_at is null;
create index ix_venue_name_search on venue using gin (search_text(name) gin_trgm_ops) where deleted_at is null;

-- Cada envio do organizador para a equipe de mapas: nova planta e/ou observação. Fica aberto até a
-- equipe aprovar o mapa. Plantas substituídas são apagadas do storage após 30 dias (PA-10).
create table venue_map_request (
	id                  uuid          primary key,
	venue_id            uuid          not null references venue (id) on delete cascade,
	floor_plan_file_id  uuid          references stored_file (id) on delete set null,
	notes               varchar(1000),
	requested_by        uuid          references "user" (id) on delete set null,
	requested_at        timestamptz   not null default now(),
	resolved_by         uuid          references "user" (id) on delete set null,
	resolved_at         timestamptz,
	superseded_at       timestamptz,
	constraint ck_venue_map_request_content check (floor_plan_file_id is not null or notes is not null)
);

create index ix_venue_map_request_venue on venue_map_request (venue_id, requested_at desc);
create index ix_venue_map_request_superseded on venue_map_request (superseded_at) where superseded_at is not null and floor_plan_file_id is not null;
