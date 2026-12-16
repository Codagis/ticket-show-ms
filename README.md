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
docker compose up -d              # banco, Keycloak, Mailpit, arquivos (S3) e simulador do PSP (ver RNF-05)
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

## Padrões de código e revisão (RNF-02)

Regras em `docs/NORMAS_DE_DESENVOLVIMENTO.md`; decisões em `docs/adr`. `./mvnw verify` roda tudo o que o CI roda:

| Etapa | Falha quando |
|---|---|
| Checkstyle (`config/checkstyle/checkstyle.xml`) | indentação com espaços, `else`, ternário, comentário fora do Javadoc do tipo, tipo sem Javadoc `@author`/`@version`/`@since`, imports com `*` ou não usados |
| ErrorProne (compilador) | bugs comuns, como exceção criada e não lançada |
| Testes + ArchUnit | teste quebrado, uso do interno de outro módulo, `@Autowired` em campo, setter em entidade |
| JaCoCo | menos de 70% de linhas cobertas em `entity`, `vo` e `service` (relatório em `target/site/jacoco/index.html`) |

- **CI:** `.github/workflows/ci.yml` roda `./mvnw verify` em cada PR e em cada push na `master`/`main`. Para o
  merge ficar bloqueado, marque o job `verify` como obrigatório em *Settings → Branches* no GitHub.
- **PR:** o modelo `.github/pull_request_template.md` já traz o checklist das normas.
- **Commits:** Conventional Commits (`feat(order): adiciona reserva de lugares`); branch `<TIPO>_<4_PALAVRAS>`.
- **IntelliJ:** o ErrorProne precisa das flags de `.mvn/jvm.config` no build do Maven (já configuradas). Se o
  IntelliJ compilar com o próprio javac, delegue o build ao Maven (*Settings → Build Tools → Maven → Runner →
  Delegate IDE build/run actions to Maven*) ou ignore os avisos do ErrorProne no IDE.

## Migrations e dados de demonstração (RNF-03)

- **Esquema:** `src/main/resources/db/migration`, aplicado pelo Flyway ao subir a API (V1–V13 hoje). Nome
  `V<n>__<modulo>_<assunto>.sql`, versões em sequência; migration publicada nunca é editada. Se uma migration falhar,
  a API não sobe (e o deploy para).
- **Dados de demonstração (só perfil `dev`):** `src/main/resources/db/seed/R__demo_accounts.sql`, com as contas do
  protótipo:

| E-mail | Papel | Observação |
|---|---|---|
| `admin@demo.com` | `PLATFORM_SUPER_ADMIN` | Equipe da plataforma |
| `ana@demo.com` | `PARTICIPANT` | Participante com CPF e interesses |
| `org@demo.com` | `ORGANIZER` | Produtora Exemplo (verificada) |
| `editor@demo.com` | `PARTICIPANT` | Editora ativa da Produtora Exemplo |
| `noite@demo.com`, `correr@demo.com` | `ORGANIZER` | Coletivo Noite e Associação Correr (KYC pendente) |
| `aprender@demo.com`, `palco@demo.com` | `ORGANIZER` | Instituto Aprender e Bar do Palco (verificados) |

  É uma migration repetível: roda de novo quando o arquivo muda, sem duplicar nem sobrescrever o que foi alterado.
  O login é do Keycloak: as contas só entram quando o realm de dev tiver usuários com o mesmo id
  (`external_subject`, ex.: `01940000-0000-7000-8000-000000000001`), senha `demo1234` como no protótipo.
- **Testes:** `MigrationConventionTest` (nomes e sequência), `DatabaseSchemaTest` (todas as migrations aplicadas e as
  garantias do banco) e `DemoSeedTest` (um banco vazio sobe até a última versão com o seed; o seed é idempotente; só o
  perfil `dev` o carrega). No CI, o `./mvnw verify` roda todos.

## Contrato OpenAPI (RNF-04)

- **Onde:** `GET /v1/openapi.json` (o front gera os tipos a partir dele) e Swagger UI em `/v1/docs`. Abertos sem
  login **só** nos perfis `dev` e `staging`; em produção as rotas não existem (404).
- **Erros:** schema `ApiProblem` (RFC 9457 + `code`, `fields`, `traceId`) com o catálogo `ErrorCode` (REGRAS §5.2)
  publicado como `enum`. Toda rota recebe sozinha as respostas 400, 401, 403, 404, 409, 422, 429 e 500, cada uma com
  exemplo.
- **Regra para cada endpoint novo:** exemplo do corpo do pedido e de cada resposta de sucesso. O `OpenApiDocumentTest`
  falha o build se faltar.
- **CI:** o `./mvnw verify` grava `target/openapi.json`, publicado como artefato `openapi` em cada execução (base para
  o front comparar contratos com `openapi-diff`).
- **Rotas:** prefixo `/v1`, como nos cards.

## Ambiente local com Docker Compose (RNF-05)

`docker compose up -d` sobe a infraestrutura; `docker compose --profile app up -d --build` sobe também a API em
contêiner (alternativa a rodar no IntelliJ). Portas só em `127.0.0.1`, desviadas das da Via Media e configuráveis
no `.env`:

| Serviço | Contêiner | Endereço | Para quê |
|---|---|---|---|
| PostgreSQL 17 | `ticket-show-db` | `localhost:5433` | Banco da API (`ticket-show-db`) |
| Keycloak 26.6 | `ticket-show-keycloak` | http://localhost:8181 | Login (console com `KEYCLOAK_ADMIN_*` do `.env`); realm do Ticket Show no RNF-16 |
| Mailpit | `ticket-show-mailpit` | http://localhost:8026 (SMTP `localhost:1026`) | Caixa de e-mails de teste (a antiga página `/emails` do protótipo) |
| SeaweedFS (S3) | `ticket-show-storage` | http://localhost:8333 | Arquivos (capas, plantas, documentos) com API S3, sem credenciais no local |
| WireMock | `ticket-show-psp` | http://localhost:8089 | Simulador do gateway no formato do Mercado Pago |
| API | `ticket-show-api` | http://localhost:8081 | Só com `--profile app`; no IntelliJ use `server.port: 8081` |

### Simulador do PSP (`infra/wiremock/mappings`)

| Cenário | Pedido | Resposta |
|---|---|---|
| Cartão aprovado | `POST /v1/payments` com `payer.first_name = "APRO"` | 201 `approved` (id 1001) + webhook |
| Cartão recusado | `POST /v1/payments` com `payer.first_name = "OTHE"` | 201 `rejected` / `cc_rejected_other_reason` (id 1002) |
| Pix | `POST /v1/payments` com `payment_method_id = "pix"` | 201 `pending` com QR e expiração em 30 min (id 1003); webhook de pago após 5 s |
| Consulta | `GET /v1/payments/{1001,1002,1003}` | Estado final (o Pix 1003 aparece `approved`) |
| Outro corpo | `POST /v1/payments` | 400 no formato de erro do Mercado Pago |

O webhook (`{"action": "payment.updated", "type": "payment", "data": {"id": "..."}}`) vai para a
`notification_url` do pagamento; para a API no computador, use `http://host.docker.internal:8081/...`. Para testar
sem a API, `notification_url = http://localhost:8080/simulador/webhook-recebido` e confira em
`GET http://localhost:8089/__admin/requests`. Se o gateway escolhido (P37) for o Asaas, trocam-se só os mapeamentos.
