# Ticket Show: modelo de dados

Banco **PostgreSQL 17** (`ticket-show-db`), esquema criado só pelo **Flyway** em `src/main/resources/db/migration`.
As regras de negócio vêm do `REGRAS_DO_SISTEMA.md` (citado como §) e dos cards em `HISTORIAS_DE_USUARIO.md`.
As convenções seguem `NORMAS_DE_DESENVOLVIMENTO.md`, secção 12.

## Como subir

```bash
cp .env.example .env                      # troque POSTGRES_PASSWORD
docker compose up -d                       # contêiner ticket-show-db na porta 5433
cp src/main/resources/application-dev.yml.example src/main/resources/application-dev.yml   # mesma senha
./mvnw spring-boot:run                     # o Flyway cria as tabelas ao subir a API (perfil dev: + contas de demonstração de db/seed)
```

Testes: `./mvnw test` sobe um PostgreSQL 17 embutido (sem Docker) e aplica as migrations reais
(`DatabaseSchemaTest`).

## Convenções

| Assunto | Regra |
|---|---|
| Nomes | Inglês, `snake_case`, singular. Pessoas em `"user"`; pedido em `customer_order` (`order` é palavra reservada). |
| Chaves | UUID v7 gerado pela aplicação. `bigint` sequencial só em logs de alto volume (`checkin_scan`, `audit_*`). |
| Dinheiro | Centavos em `bigint`, colunas `*_cents` (§5.4). Percentuais (taxa de serviço) em `numeric(5,2)`. |
| Datas | `timestamptz` em UTC; cada evento tem `time_zone` (padrão `America/Sao_Paulo`). |
| Enums | `varchar` + `CHECK` com os valores em inglês e maiúsculas. |
| Concorrência | Coluna `version` (lock otimista, `If-Match`) nas tabelas editáveis. |
| Nomes de restrições | `ix_` índice, `ux_` índice único, `uq_` unique, `ck_` check, `fk_` chave estrangeira. |
| Busca sem acento | Funções `immutable_unaccent()` e `search_text()` (sem acento e minúsculas) com índices GIN `pg_trgm`; a vitrine usa `tsvector` com pesos A/B/C. |
| Auditoria | Gatilhos gravam toda alteração em `audit_change_log` (ligados sozinhos pelo `afterMigrate`). Ações de negócio e leituras sensíveis vão para `audit_event`. Os dois são só de inserção. |

## Tabelas por módulo (53)

| Migration | Tabelas | Nome nos cards |
|---|---|---|
| V1 storage | `stored_file` | `arquivo` |
| V2 identity | `"user"`, `user_role`, `consent_record`, `saved_card`, `push_device`, `data_subject_request` | `usuario`, `cartao_salvo`, `dispositivo`, `pedido_titular_dados` |
| V3 organizer | `organizer`, `organizer_document`, `organizer_member`, `bank_account` | `organizador`, `documento_kyc`, `membro_equipe`, `conta_bancaria` |
| V4 venue | `venue`, `venue_map_request` | `local` (mapa e rascunho em `jsonb`), plantas |
| V5 event | `event`, `ticket_type`, `event_moderation`, `waitlist_entry`, `event_broadcast`, `event_showcase` | `evento`, tipo de ingresso/lote, `moderacao`, `lista_espera`, `comunicado`, `evento_vitrine` |
| V6 coupon | `coupon` | `cupom` |
| V7 order | `seat_hold`, `customer_order`, `ticket`, `ticket_history`, `idempotency_record`, `blocked_buyer` | `reserva`, `pedido`, `ingresso`, `ingresso_historico`, `idempotencia`, `comprador_bloqueado` |
| V8 payment | `psp_webhook_event`, `refund`, `chargeback`, `chargeback_evidence_file`, `platform_setting`, `reconciliation_run`, `reconciliation_discrepancy` | webhooks, `reembolso`, `chargeback`, `configuracao_plataforma`, conciliação |
| V9 checkin | `checkin_staff`, `checkin_staff_token`, `event_signing_key`, `checkin_scan` | `staff`, `staff_token`, chave do QR, `leitura_checkin` |
| V10 finance | `ledger_entry`, `event_settlement`, `payout`, `event_daily_stat`, `platform_daily_stat` | `lancamento`, liberação do repasse, `saque`, `estatistica_evento_dia` |
| V11 operations | `lead`, `internal_note`, `email_template`, `email_template_revision`, `email_outbox`, `email_suppression`, `export_job`, `scheduled_job_run`, `audit_event`, `shedlock` | `lead`, `nota_interna`, `email_modelo`, `email_envio`, exportações grandes, painel de jobs, `auditoria` |
| V12 audit | `audit_change_log` | — |
| V13 | valores iniciais de `platform_setting` (sandbox, Pix 30 min, boleto 3 dias, taxa 10%) | — |
| V14 audit_event_catalog | `ck_audit_event_action` e `ck_audit_event_target_type` em `audit_event` (catálogo de `AuditAction`/`AuditTargetType`, RNF-27) | — |

## Garantias que o próprio banco dá

- **Lugar único** por evento: `ux_ticket_event_seat` (ingressos válidos) e `uq_seat_hold_seat` (reservas). RNF-23.
- **Estoque:** `ticket_type.sold_quantity` nunca passa de `quantity` (`ck_ticket_type_quantity`).
- **Total do pedido** = subtotal − desconto + taxa; total 0 só com forma `FREE`; reembolsado ≤ total.
- **Cupom:** uso nunca passa do limite; restrição por tipo, lote ou setor exige evento.
- **Um item de moderação aberto** por evento; **uma inscrição ativa** na lista de espera por e-mail e evento.
- **Livro-razão** (`ledger_entry`) só de inserção, com sinal por tipo e sem lançar o mesmo fato duas vezes.
- **Idempotência:** webhooks únicos por id do PSP; leituras de check-in únicas por aparelho; reembolso único por
  pedido no cancelamento em lote.

## Índices para os processos automáticos

| Processo | Índice |
|---|---|
| PA-01 reservas vencidas | `ix_seat_hold_expires` |
| PA-02 Pix/boleto vencidos | `ix_customer_order_pending_expiry` (parcial `PENDING`) |
| PA-03 encerrar eventos | `ix_event_published_period` (parcial `PUBLISHED`) |
| PA-04 webhooks pendentes | `ix_psp_webhook_event_pending` |
| PA-05 outbox de e-mails | `ix_email_outbox_due` (parcial `PENDING`) |
| PA-06 lembrete 24 h | `ix_ticket_reminder_pending` |
| PA-07 lista de espera | `ix_waitlist_entry_offer_expiry` |
| PA-08 repasse e saques | `ix_event_settlement_pending`, `ix_payout_processing` |
| PA-09 acesso do staff | `ix_checkin_staff_token_expiry` |
| PA-10 retenção (LGPD) | `ix_stored_file_expires`, `ix_lead_retention`, BRIN em `checkin_scan`, `email_outbox` |
| PA-12 reembolso em lote | `ix_refund_pending`, `ux_refund_event_cancellation` |

## Fora do modelo de propósito

- **Carrinho abandonado** (`orders.step`, `reminded` e `organizers.auto_remind` do protótipo): fora do escopo pela P3.
- **Sessões e recuperação de senha** (`sessions`, `password_resets`): ficam no Keycloak.
- **Contagem de visualização única por visitante a cada 30 min:** fica em cache; o banco guarda só o total
  (`event.view_count`).
- **Mensagens do botão "Contato" da página do evento:** vão direto por e-mail (outbox), sem tabela própria.
