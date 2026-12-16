-- -----------------------------------------------------------------------------------------------------
-- payment: webhooks do PSP, reembolsos, chargebacks, configuração da plataforma (gateway) e
-- conciliação diária. RNF-21, PA-04, PA-11, T-09.05, T-09.07. O PSP (Mercado Pago ou Asaas, P37) fica
-- atrás da interface GatewayPagamento; aqui só se guarda o identificador externo.
-- -----------------------------------------------------------------------------------------------------

-- Notificações recebidas do PSP. Idempotentes pelo id do evento no PSP (reprocessar não duplica efeito).
create table psp_webhook_event (
	id                 uuid          primary key,
	psp_provider       varchar(20)   not null,
	external_event_id  varchar(100)  not null,
	event_type         varchar(60)   not null,
	order_id           uuid          references customer_order (id) on delete set null,
	payload            jsonb         not null,
	status             varchar(10)   not null default 'RECEIVED',
	attempts           smallint      not null default 0,
	last_error         varchar(1000),
	received_at        timestamptz   not null default now(),
	processed_at       timestamptz,
	constraint uq_psp_webhook_event_external unique (psp_provider, external_event_id),
	constraint ck_psp_webhook_event_status check (status in ('RECEIVED','PROCESSED','FAILED','IGNORED')),
	constraint ck_psp_webhook_event_attempts check (attempts >= 0)
);

create index ix_psp_webhook_event_pending on psp_webhook_event (received_at) where status in ('RECEIVED','FAILED');
create index ix_psp_webhook_event_order on psp_webhook_event (order_id, received_at) where order_id is not null;
-- Alerta "webhook sem eventos há 1 h" e linha do tempo do pagamento.
create index ix_psp_webhook_event_received on psp_webhook_event using brin (received_at);

-- Reembolsos (pedido do participante aprovado pela equipe, evento cancelado em lote - PA-12).
create table refund (
	id                  uuid          primary key,
	order_id            uuid          not null references customer_order (id) on delete cascade,
	kind                varchar(7)    not null,
	amount_cents        bigint        not null,
	fee_refunded_cents  bigint        not null default 0,
	ticket_ids          uuid[]        not null default '{}',
	reason              varchar(500)  not null,
	origin              varchar(17)   not null,
	status              varchar(10)   not null default 'REQUESTED',
	psp_refund_id       varchar(100),
	failure_reason      varchar(1000),
	created_by          uuid          references "user" (id) on delete set null,
	created_at          timestamptz   not null default now(),
	completed_at        timestamptz,
	updated_at          timestamptz   not null default now(),
	version             bigint        not null default 0,
	constraint ck_refund_kind check (kind in ('FULL','PARTIAL')),
	constraint ck_refund_amount check (amount_cents > 0 and fee_refunded_cents between 0 and amount_cents),
	constraint ck_refund_origin check (origin in ('ADMIN','EVENT_CANCELLATION','PAYMENT_CONFLICT')),
	constraint ck_refund_status check (status in ('REQUESTED','PROCESSING','COMPLETED','FAILED')),
	constraint ck_refund_completed check ((status = 'COMPLETED') = (completed_at is not null))
);

create index ix_refund_order on refund (order_id, created_at);
-- Reembolsos com falha ficam para tratamento manual em T-09.05; PA-12 retoma os pendentes.
create index ix_refund_pending on refund (created_at) where status in ('REQUESTED','PROCESSING','FAILED');
create unique index ux_refund_psp on refund (psp_refund_id) where psp_refund_id is not null;
-- Um só reembolso por pedido no cancelamento em lote do evento (PA-12 pode rodar de novo sem duplicar).
create unique index ux_refund_event_cancellation on refund (order_id) where origin = 'EVENT_CANCELLATION';

-- Chargebacks (P5): abertos pelo webhook; a equipe envia provas até o prazo.
create table chargeback (
	id                  uuid          primary key,
	order_id            uuid          not null references customer_order (id) on delete cascade,
	psp_chargeback_id   varchar(100)  not null,
	amount_cents        bigint        not null,
	psp_reason          varchar(255),
	evidence_due_at     timestamptz   not null,
	status              varchar(18)   not null default 'OPEN',
	evidence_text       varchar(4000),
	evidence_sent_at    timestamptz,
	evidence_sent_by    uuid          references "user" (id) on delete set null,
	resolved_at         timestamptz,
	created_at          timestamptz   not null default now(),
	updated_at          timestamptz   not null default now(),
	version             bigint        not null default 0,
	constraint uq_chargeback_psp unique (psp_chargeback_id),
	constraint ck_chargeback_amount check (amount_cents > 0),
	constraint ck_chargeback_status check (status in ('OPEN','EVIDENCE_SUBMITTED','WON','LOST')),
	constraint ck_chargeback_resolved check ((status in ('WON','LOST')) = (resolved_at is not null))
);

create index ix_chargeback_order on chargeback (order_id);
create index ix_chargeback_open on chargeback (evidence_due_at) where status in ('OPEN','EVIDENCE_SUBMITTED');

create table chargeback_evidence_file (
	chargeback_id  uuid  not null references chargeback (id) on delete cascade,
	file_id        uuid  not null references stored_file (id),
	constraint pk_chargeback_evidence_file primary key (chargeback_id, file_id)
);

-- Configurações da plataforma (gateway, formas de pagamento, parcelas, prazos, taxa padrão,
-- antifraude). Chaves secretas nunca ficam no banco (RNF-29).
create table platform_setting (
	key         varchar(60)   primary key,
	value       jsonb         not null,
	updated_by  uuid          references "user" (id) on delete set null,
	updated_at  timestamptz   not null default now(),
	version     bigint        not null default 0,
	constraint ck_platform_setting_key check (key ~ '^[a-z][a-z0-9_.]*$')
);

-- Conciliação diária com o extrato do PSP (PA-11).
create table reconciliation_run (
	id                 uuid          primary key,
	reference_date     date          not null,
	status             varchar(9)    not null default 'RUNNING',
	discrepancy_count  integer       not null default 0,
	auto_fixed_count   integer       not null default 0,
	failure_reason     varchar(1000),
	started_at         timestamptz   not null default now(),
	finished_at        timestamptz,
	constraint uq_reconciliation_run_date unique (reference_date),
	constraint ck_reconciliation_run_status check (status in ('RUNNING','COMPLETED','FAILED')),
	constraint ck_reconciliation_run_counts check (discrepancy_count >= 0 and auto_fixed_count between 0 and discrepancy_count)
);

create table reconciliation_discrepancy (
	id              uuid          primary key,
	run_id          uuid          not null references reconciliation_run (id) on delete cascade,
	kind            varchar(25)   not null,
	order_id        uuid          references customer_order (id) on delete set null,
	external_id     varchar(100),
	expected_cents  bigint,
	actual_cents    bigint,
	details         jsonb         not null default '{}',
	auto_fixed      boolean       not null default false,
	resolved_by     uuid          references "user" (id) on delete set null,
	resolved_at     timestamptz,
	created_at      timestamptz   not null default now(),
	constraint ck_reconciliation_discrepancy_kind check (kind in (
		'PAID_AT_PSP_PENDING_HERE','AMOUNT_MISMATCH','REFUND_WITHOUT_RECORD','CHARGEBACK_WITHOUT_RECORD',
		'PAYOUT_MISMATCH','UNKNOWN_AT_PSP'))
);

create index ix_reconciliation_discrepancy_run on reconciliation_discrepancy (run_id);
create index ix_reconciliation_discrepancy_open on reconciliation_discrepancy (created_at) where resolved_at is null and not auto_fixed;
