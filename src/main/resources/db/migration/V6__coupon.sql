-- -----------------------------------------------------------------------------------------------------
-- coupon: cupons de desconto do organizador. REGRAS §6.15.
-- O uso só conta em pedido pago, de forma atômica: UPDATE ... SET usage_count = usage_count + 1
-- WHERE usage_count < usage_limit.
-- -----------------------------------------------------------------------------------------------------
create table coupon (
	id              uuid          primary key,
	organizer_id    uuid          not null references organizer (id) on delete cascade,
	event_id        uuid          references event (id) on delete cascade,
	code            varchar(30)   not null,
	discount_type   varchar(7)    not null,
	discount_value  bigint        not null,  -- PERCENT: 1 a 100; FIXED: centavos (mínimo R$ 1,00)
	scope           varchar(11)   not null default 'ALL',
	scope_value     varchar(80),             -- nome do tipo, nome do lote ou id do setor
	usage_limit     integer,
	usage_count     integer       not null default 0,
	discount_given_cents bigint   not null default 0,
	active          boolean       not null default true,
	expires_at      timestamptz,
	created_by      uuid          references "user" (id) on delete set null,
	created_at      timestamptz   not null default now(),
	updated_at      timestamptz   not null default now(),
	version         bigint        not null default 0,
	constraint uq_coupon_code unique (organizer_id, code),
	constraint ck_coupon_code check (code ~ '^[A-Z0-9_-]{3,30}$'),
	constraint ck_coupon_discount_type check (discount_type in ('PERCENT','FIXED')),
	constraint ck_coupon_discount_value check (
		(discount_type = 'PERCENT' and discount_value between 1 and 100) or
		(discount_type = 'FIXED' and discount_value >= 100)),
	constraint ck_coupon_scope check (scope in ('ALL','FULL_PRICE','HALF_PRICE','TICKET_TYPE','BATCH','SECTOR')),
	-- Restrição por tipo, lote ou setor só existe com evento escolhido.
	constraint ck_coupon_scope_value check (
		(scope in ('ALL','FULL_PRICE','HALF_PRICE') and scope_value is null) or
		(scope in ('TICKET_TYPE','BATCH','SECTOR') and scope_value is not null and event_id is not null)),
	constraint ck_coupon_usage check (usage_count >= 0 and (usage_limit is null or (usage_limit > 0 and usage_count <= usage_limit))),
	constraint ck_coupon_discount_given check (discount_given_cents >= 0)
);

create index ix_coupon_event on coupon (event_id) where event_id is not null;
