-- -----------------------------------------------------------------------------------------------------
-- order / ticket: reservas de lugar, pedidos, ingressos, histórico do ingresso, idempotência e
-- compradores bloqueados. REGRAS §5.4, §5.5, §6.12 a §6.14.
-- "order" é palavra reservada no SQL: a tabela chama-se customer_order.
-- -----------------------------------------------------------------------------------------------------

-- Reserva de lugares por 10 min (PA-01). Lugar reservado conta como ocupado para os outros tokens.
create table seat_hold (
	id          uuid          primary key,
	hold_token  varchar(64)   not null,
	event_id    uuid          not null references event (id) on delete cascade,
	seat_key    varchar(80)   not null,  -- "setor:rótulo", ex.: plateia:C10
	expires_at  timestamptz   not null,
	created_at  timestamptz   not null default now(),
	constraint uq_seat_hold_seat unique (event_id, seat_key)
);

create index ix_seat_hold_token on seat_hold (hold_token);
create index ix_seat_hold_expires on seat_hold (expires_at);

create table customer_order (
	id                      uuid          primary key,
	code                    varchar(7)    not null,
	access_key_hash         varchar(64)   not null,  -- SHA-256 da chave secreta enviada por e-mail (P24)
	user_id                 uuid          references "user" (id) on delete set null,
	event_id                uuid          not null references event (id),
	organizer_id            uuid          not null references organizer (id),
	buyer_name              varchar(120)  not null,
	buyer_email             varchar(200)  not null,
	buyer_cpf               varchar(11)   not null,
	buyer_phone             varchar(30),
	status                  varchar(16)   not null default 'PENDING',
	payment_method          varchar(11)   not null,
	installments            smallint      not null default 1,
	card_last_four          varchar(4),
	channel                 varchar(8)    not null default 'SITE',
	subtotal_cents          bigint        not null,
	discount_cents          bigint        not null default 0,
	service_fee_cents       bigint        not null default 0,
	absorbed_fee_cents      bigint        not null default 0,  -- taxa absorvida pelo organizador (P10)
	total_cents             bigint        not null,
	service_fee_rate        numeric(5,2)  not null,
	service_fee_payer       varchar(9)    not null,
	coupon_id               uuid          references coupon (id) on delete set null,
	coupon_code             varchar(30),
	refund_policy           varchar(10)   not null,  -- política aceita na compra (vale mesmo se o evento mudar)
	refund_days             smallint,
	refund_policy_text      varchar(500)  not null,
	offers_consent          boolean       not null default false,
	risk_score              smallint,
	psp_provider            varchar(20),
	psp_payment_id          varchar(100),
	pix_qr_code             text,
	pix_copy_paste          text,
	boleto_digitable_line   varchar(60),
	boleto_pdf_url          varchar(2048),
	refunded_cents          bigint        not null default 0,
	refund_requested_at     timestamptz,
	refund_request_reason   varchar(500),
	refund_rejection_reason varchar(500),
	refund_rejection_message varchar(2000),  -- mensagem da equipe mostrada ao comprador
	reminder_sent_at        timestamptz,  -- PA-06: lembrete ao comprador quando o e-mail dele não é o de um titular
	expires_at              timestamptz,
	paid_at                 timestamptz,
	cancelled_at            timestamptz,
	created_at              timestamptz   not null default now(),
	updated_at              timestamptz   not null default now(),
	version                 bigint        not null default 0,
	constraint uq_customer_order_code unique (code),
	constraint ck_customer_order_code check (code ~ '^[A-Z0-9]{4}-[0-9]{2}$'),
	constraint ck_customer_order_access_key check (access_key_hash ~ '^[0-9a-f]{64}$'),
	constraint ck_customer_order_buyer_email check (buyer_email = lower(buyer_email)),
	constraint ck_customer_order_buyer_cpf check (buyer_cpf ~ '^[0-9]{11}$'),
	constraint ck_customer_order_status check (status in (
		'PENDING','PAID','EXPIRED','CANCELLED','REFUND_REQUESTED','REFUNDED','CHARGEBACK')),
	constraint ck_customer_order_payment_method check (payment_method in ('PIX','CREDIT_CARD','BOLETO','FREE')),
	constraint ck_customer_order_installments check (
		installments between 1 and 12 and (payment_method = 'CREDIT_CARD' or installments = 1)),
	constraint ck_customer_order_card_last_four check (card_last_four ~ '^[0-9]{4}$'),
	constraint ck_customer_order_channel check (channel in ('SITE','APP','COURTESY','ADMIN')),
	constraint ck_customer_order_amounts check (
		subtotal_cents >= 0 and discount_cents between 0 and subtotal_cents and service_fee_cents >= 0
		and absorbed_fee_cents >= 0 and total_cents = subtotal_cents - discount_cents + service_fee_cents),
	constraint ck_customer_order_free check ((payment_method = 'FREE') = (total_cents = 0)),
	constraint ck_customer_order_service_fee_payer check (service_fee_payer in ('BUYER','ORGANIZER')),
	constraint ck_customer_order_refund_policy check (
		(refund_policy = 'DAYS' and refund_days between 1 and 30) or
		(refund_policy in ('HOURS_48','NONE') and refund_days is null)),
	constraint ck_customer_order_refunded check (refunded_cents between 0 and total_cents),
	constraint ck_customer_order_risk check (risk_score between 0 and 100),
	constraint ck_customer_order_pending check (status <> 'PENDING' or expires_at is not null),
	constraint ck_customer_order_paid check (status not in ('PAID','REFUND_REQUESTED','REFUNDED','CHARGEBACK') or paid_at is not null)
);

create index ix_customer_order_user on customer_order (user_id, created_at desc) where user_id is not null;
-- Pedidos feitos sem conta são ligados à conta criada com o mesmo e-mail (T-01.01).
create index ix_customer_order_buyer_email on customer_order (buyer_email, created_at desc);
create index ix_customer_order_buyer_cpf on customer_order (buyer_cpf);
create index ix_customer_order_event on customer_order (event_id, status);
create index ix_customer_order_organizer on customer_order (organizer_id, status, paid_at);
create index ix_customer_order_created on customer_order (created_at desc);
-- PA-02: expirar Pix e boleto vencidos.
create index ix_customer_order_pending_expiry on customer_order (expires_at) where status = 'PENDING';
-- Fila de reembolsos pedidos (admin e contador do organizador).
create index ix_customer_order_refund_requested on customer_order (refund_requested_at) where status = 'REFUND_REQUESTED';
create unique index ux_customer_order_psp_payment on customer_order (psp_provider, psp_payment_id) where psp_payment_id is not null;
create index ix_customer_order_coupon on customer_order (coupon_id) where coupon_id is not null;

alter table waitlist_entry
	add constraint fk_waitlist_entry_purchased_order foreign key (purchased_order_id) references customer_order (id) on delete set null;

create table ticket (
	id                          uuid          primary key,
	order_id                    uuid          not null references customer_order (id) on delete cascade,
	event_id                    uuid          not null references event (id),
	ticket_type_id              uuid          not null references ticket_type (id),
	code                        varchar(20)   not null,
	qr_version                  integer       not null default 1,  -- sobe na transferência/cancelamento (RNF-24)
	modality                    varchar(8)    not null,
	price_cents                 bigint        not null,
	seat_key                    varchar(80),
	holder_name                 varchar(120)  not null,
	holder_email                varchar(200),
	holder_cpf                  varchar(11),
	holder_phone                varchar(30),
	answers                     jsonb         not null default '{}',  -- data de nascimento, pergunta do evento
	half_price_document_file_id uuid          references stored_file (id) on delete set null,
	half_price_document_discarded_at timestamptz,
	tshirt_size                 varchar(4),
	internal_note               varchar(500),
	status                      varchar(9)    not null default 'VALID',
	checked_in_at               timestamptz,
	checked_in_by_staff_id      uuid,         -- FK para checkin_staff em V9
	checked_in_by_user_id       uuid          references "user" (id) on delete set null,
	checkin_gate                varchar(60),
	transferred_from_name       varchar(120),
	reminder_sent_at            timestamptz,  -- PA-06
	created_at                  timestamptz   not null default now(),
	updated_at                  timestamptz   not null default now(),
	version                     bigint        not null default 0,
	constraint uq_ticket_code unique (code),
	constraint ck_ticket_modality check (modality in ('FULL','HALF','COURTESY')),
	constraint ck_ticket_price check (price_cents >= 0),
	constraint ck_ticket_holder_email check (holder_email = lower(holder_email)),
	constraint ck_ticket_holder_cpf check (holder_cpf ~ '^[0-9]{11}$'),
	constraint ck_ticket_status check (status in ('VALID','CANCELLED')),
	constraint ck_ticket_checkin check ((checked_in_at is null) = (checkin_gate is null)),
	constraint ck_ticket_qr_version check (qr_version >= 1)
);

-- Nunca o mesmo lugar duas vezes num evento (RNF-23).
create unique index ux_ticket_event_seat on ticket (event_id, seat_key) where status = 'VALID' and seat_key is not null;
create index ix_ticket_order on ticket (order_id);
create index ix_ticket_type on ticket (ticket_type_id);
create index ix_ticket_event_status on ticket (event_id, status, checked_in_at);
-- "Meus ingressos" também lista ingressos cujo titular tem o e-mail da conta.
create index ix_ticket_holder_email on ticket (holder_email) where holder_email is not null;
-- Busca de participantes e do check-in por nome sem acento.
create index ix_ticket_holder_name_search on ticket using gin (search_text(holder_name) gin_trgm_ops);
create index ix_ticket_holder_cpf on ticket (event_id, holder_cpf) where holder_cpf is not null;
-- PA-06 (lembrete 24 h antes) e PA-10 (documento da meia).
create index ix_ticket_reminder_pending on ticket (event_id) where reminder_sent_at is null and status = 'VALID';
create index ix_ticket_half_price_document on ticket (event_id) where half_price_document_file_id is not null;

create table ticket_history (
	id           uuid          primary key,
	ticket_id    uuid          not null references ticket (id) on delete cascade,
	description  varchar(500)  not null,
	author_id    uuid          references "user" (id) on delete set null,
	author_name  varchar(120)  not null,
	created_at   timestamptz   not null default now()
);

create index ix_ticket_history_ticket on ticket_history (ticket_id, created_at);

-- Idempotency-Key em pedidos, reembolsos, saques e chargebacks: guardada 24 h (§5.5).
create table idempotency_record (
	idempotency_key  varchar(64)   not null,
	operation        varchar(60)   not null,
	request_hash     varchar(64)   not null,
	response_status  smallint,
	response_body    jsonb,
	created_at       timestamptz   not null default now(),
	expires_at       timestamptz   not null,
	constraint pk_idempotency_record primary key (idempotency_key, operation),
	constraint ck_idempotency_record_hash check (request_hash ~ '^[0-9a-f]{64}$')
);

create index ix_idempotency_record_expires on idempotency_record (expires_at);

-- Compradores bloqueados por e-mail e/ou CPF (mensagem genérica na compra).
create table blocked_buyer (
	id          uuid          primary key,
	email       varchar(200),
	cpf         varchar(11),
	reason      varchar(500)  not null,
	blocked_by  uuid          references "user" (id) on delete set null,
	created_at  timestamptz   not null default now(),
	constraint ck_blocked_buyer_identity check (email is not null or cpf is not null),
	constraint ck_blocked_buyer_email check (email = lower(email)),
	constraint ck_blocked_buyer_cpf check (cpf ~ '^[0-9]{11}$'),
	constraint ck_blocked_buyer_reason check (length(reason) >= 5)
);

create unique index ux_blocked_buyer_email on blocked_buyer (email) where email is not null;
create unique index ux_blocked_buyer_cpf on blocked_buyer (cpf) where cpf is not null;
