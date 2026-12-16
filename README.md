# Ticket Show API

Back-end da Ticket Show, ticketeira brasileira: eventos, venda de ingressos com mapa de lugares, pagamento por Pix,
cartão e boleto, check-in por QR e repasse aos organizadores.

- Normas obrigatórias: `docs/NORMAS_DE_DESENVOLVIMENTO.md`
- Histórias (cópia dos cards do Trello): `docs/HISTORIAS_DE_USUARIO.md`
- Modelo de dados: `docs/MODELO_DE_DADOS.md`
- Regras de negócio: `REGRAS_DO_SISTEMA.md` (pasta acima do repositório)

## Como rodar

```bash
cp .env.example .env              # defina POSTGRES_PASSWORD
docker compose up -d              # PostgreSQL 17 no contêiner ticket-show-db, porta 5433 (só 127.0.0.1)
cp src/main/resources/application-dev.yml.example src/main/resources/application-dev.yml   # mesma senha
```

Depois rode `br.com.ticketshow.TicketShowMsApplication` no IntelliJ (perfil `dev`). O Flyway cria e atualiza as
tabelas ao subir a API.

Testes: `./mvnw test`. Usam um PostgreSQL 17 embutido, sem Docker.

## Estrutura do monólito modular (RNF-01)

Um só serviço Spring Boot. Cada módulo fica num pacote `br.com.ticketshow.<modulo>`, com os subpacotes das normas
(§2): `entity`, `vo`, `enums`, `dto`, `repository`, `service`, `controller`, `config`.

| Módulo | Responsabilidade | Tabelas |
|---|---|---|
| `identity` | Contas, papéis, consentimentos, cartões salvos, push, pedidos LGPD | `"user"`, `user_role`, `consent_record`, `saved_card`, `push_device`, `data_subject_request` |
| `organizer` | Organizadores, KYC, equipe, conta bancária | `organizer`, `organizer_document`, `organizer_member`, `bank_account` |
| `venue` | Locais e mapa de lugares | `venue`, `venue_map_request` |
| `event` | Eventos, sessões, lotes, moderação, lista de espera, comunicados, vitrine | `event`, `ticket_type`, `event_moderation`, `waitlist_entry`, `event_broadcast`, `event_showcase` |
| `coupon` | Cupons | `coupon` |
| `order` | Reserva de lugares, pedidos, compradores bloqueados, idempotência | `seat_hold`, `customer_order`, `blocked_buyer`, `idempotency_record` |
| `ticket` | Ingressos, titular, transferência, histórico | `ticket`, `ticket_history` |
| `payment` | Gateway: webhooks, reembolsos, chargebacks, conciliação | `psp_webhook_event`, `refund`, `chargeback`, `chargeback_evidence_file`, `reconciliation_*` |
| `checkin` | Portaria: equipe, aparelhos, chaves do QR, leituras | `checkin_staff`, `checkin_staff_token`, `event_signing_key`, `checkin_scan` |
| `finance` | Livro-razão, repasse, saques, estatísticas | `ledger_entry`, `event_settlement`, `payout`, `event_daily_stat`, `platform_daily_stat` |
| `admin` | Configurações, notas internas, exportações, painel de jobs | `platform_setting`, `internal_note`, `export_job`, `scheduled_job_run`, `shedlock` |
| `notification` | E-mails e push | `email_template`, `email_template_revision`, `email_outbox`, `email_suppression` |
| `lead` | CRM comercial | `lead` |
| `storage` | Arquivos na nuvem | `stored_file` |
| `audit` | Auditoria de negócio e de alterações | `audit_event`, `audit_change_log` |
| `security` | Autenticação JWT e regras de acesso | — |
| `commons` | Código compartilhado (exceções, validação, vo, web) | — |

### Regras (verificadas no build)

O `ModularArchitectureTest` (ArchUnit) roda com `./mvnw test`. Ele falha o build se:

1. um módulo usar o `repository`, `controller`, `config` ou `job` de outro módulo (o caminho é o `service`, os `dto`,
   os `enums` e os `vo` do outro módulo);
2. o `commons` depender de qualquer módulo;
3. aparecer uma classe fora dos módulos declarados.

O teste também roda as regras contra classes de exemplo erradas (`architecture/fixture/violation`) para provar que
cada regra apanha a violação.

**Módulo novo:** crie `br.com.ticketshow.<modulo>/package-info.java` (responsabilidade e tabelas) e inclua o nome em
`MODULES` no `ModularArchitectureTest`.
