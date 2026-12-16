-- -----------------------------------------------------------------------------------------------------
-- finance: livro-razão do organizador, liberação do repasse por evento, saques e estatísticas diárias
-- (dashboard do organizador e visão geral do admin). REGRAS §5.4, §6.19, §8.2, §8.4, §8.5; PA-08.
-- -----------------------------------------------------------------------------------------------------

-- Livro-razão só de inserção: cada fato financeiro é um lançamento com sinal (crédito > 0, débito < 0).
-- source_reference identifica o fato de origem (pedido, reembolso, chargeback, saque) e impede lançar
-- o mesmo fato duas vezes.
create table ledger_entry (
	id                uuid          primary key,
	organizer_id      uuid          not null references organizer (id),
	event_id          uuid          references event (id),
	order_id          uuid          references customer_order (id),
	payout_id         uuid,         -- FK para payout logo abaixo
	type              varchar(19)   not null,
	amount_cents      bigint        not null,
	source_reference  varchar(80)   not null,
	created_at        timestamptz   not null default now(),
	constraint uq_ledger_entry_source unique (type, source_reference),
	constraint ck_ledger_entry_type check (type in (
		'SALE','DISCOUNT','REFUND','CHARGEBACK','CHARGEBACK_REVERSAL','ABSORBED_FEE','PAYOUT','PAYOUT_REVERSAL')),
	constraint ck_ledger_entry_amount check (amount_cents <> 0),
	constraint ck_ledger_entry_sign check (
		(type in ('SALE','CHARGEBACK_REVERSAL','PAYOUT_REVERSAL') and amount_cents > 0) or
		(type in ('DISCOUNT','REFUND','CHARGEBACK','ABSORBED_FEE','PAYOUT') and amount_cents < 0)),
	constraint ck_ledger_entry_event check (type in ('PAYOUT','PAYOUT_REVERSAL') or event_id is not null),
	constraint ck_ledger_entry_payout check ((type in ('PAYOUT','PAYOUT_REVERSAL')) = (payout_id is not null))
);

create index ix_ledger_entry_organizer on ledger_entry (organizer_id, created_at);
create index ix_ledger_entry_event on ledger_entry (event_id, type) where event_id is not null;
create index ix_ledger_entry_order on ledger_entry (order_id) where order_id is not null;

create function ledger_entry_append_only() returns trigger
	language plpgsql as
$$
begin
	raise exception 'ledger_entry é só de inserção (% recusado)', tg_op using errcode = 'integrity_constraint_violation';
end;
$$;

create trigger trg_ledger_entry_append_only
	before update or delete on ledger_entry
	for each row execute function ledger_entry_append_only();

create trigger trg_ledger_entry_no_truncate
	before truncate on ledger_entry
	for each statement execute function ledger_entry_append_only();

-- Liberação do repasse de cada evento: fim + 2 dias (P14), só para organizador verificado.
create table event_settlement (
	event_id      uuid          primary key references event (id),
	organizer_id  uuid          not null references organizer (id),
	ended_at      timestamptz   not null,
	release_at    timestamptz   not null,
	released_at   timestamptz,
	created_at    timestamptz   not null default now(),
	constraint ck_event_settlement_release check (release_at >= ended_at)
);

create index ix_event_settlement_organizer on event_settlement (organizer_id, release_at);
-- PA-08 (1): liberar saldos com prazo vencido.
create index ix_event_settlement_pending on event_settlement (release_at) where released_at is null;

-- Saques. A conta usada é a do momento do pedido (snapshot).
create table payout (
	id                     uuid          primary key,
	organizer_id           uuid          not null references organizer (id),
	amount_cents           bigint        not null,
	status                 varchar(10)   not null default 'PROCESSING',
	bank_account_snapshot  jsonb         not null,
	psp_transfer_id        varchar(100),
	rejection_reason       varchar(500),
	requested_by           uuid          references "user" (id) on delete set null,
	created_at             timestamptz   not null default now(),
	paid_at                timestamptz,
	rejected_at            timestamptz,
	updated_at             timestamptz   not null default now(),
	version                bigint        not null default 0,
	constraint ck_payout_amount check (amount_cents >= 1000),
	constraint ck_payout_status check (status in ('PROCESSING','PAID','REJECTED')),
	constraint ck_payout_paid check ((status = 'PAID') = (paid_at is not null)),
	constraint ck_payout_rejected check ((status = 'REJECTED') = (rejected_at is not null and rejection_reason is not null))
);

create index ix_payout_organizer on payout (organizer_id, created_at desc);
-- PA-08 (2): enviar e acompanhar os saques em processamento.
create index ix_payout_processing on payout (created_at) where status = 'PROCESSING';
create unique index ux_payout_psp_transfer on payout (psp_transfer_id) where psp_transfer_id is not null;

alter table ledger_entry
	add constraint fk_ledger_entry_payout foreign key (payout_id) references payout (id);

-- Vendas por evento e dia (dashboard: gráfico, ritmo, metas). Alimentada por PedidoPago/PedidoReembolsado.
create table event_daily_stat (
	event_id      uuid          not null references event (id) on delete cascade,
	day           date          not null,
	tickets       integer       not null default 0,
	revenue_cents bigint        not null default 0,
	updated_at    timestamptz   not null default now(),
	constraint pk_event_daily_stat primary key (event_id, day)
);

create index ix_event_daily_stat_day on event_daily_stat (day);

-- Números da plataforma por dia (visão geral do admin).
create table platform_daily_stat (
	day                 date          primary key,
	gross_cents         bigint        not null default 0,
	service_fee_cents   bigint        not null default 0,
	refunded_fee_cents  bigint        not null default 0,
	paid_orders         integer       not null default 0,
	updated_at          timestamptz   not null default now()
);
