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
  O login é do Keycloak: o realm de dev (RNF-16) traz as mesmas contas com o mesmo id (`external_subject`, ex.:
  `01940000-0000-7000-8000-000000000001`), senha `demo1234` como no protótipo.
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

## Keycloak (RNF-16)

O realm `ticket-show` é versionado em `infra/keycloak/import/ticket-show-realm.json` e importado pelo Keycloak ao
subir (`--import-realm`, só se o realm ainda não existir no banco do Keycloak). O mesmo arquivo serve a dev,
staging e produção: o que muda por ambiente vem de variáveis (`${VAR:padrão}` no JSON).

| Item | Valor |
|---|---|
| Clientes públicos (Authorization Code + PKCE S256, sem implicit nem senha direta) | `ticket-show-cliente` (`TS_URL_CLIENTE`, padrão http://localhost:3000), `ticket-show-organizador` (`TS_URL_ORGANIZADOR`, 3001), `ticket-show-admin` (`TS_URL_ADMIN`, 3002), `ticket-show-app-cliente` e `ticket-show-app-organizador` (`TS_APP_*_REDIRECT`, esquema `br.com.ticketshow.*:/callback`) |
| Cliente confidencial | `ticket-show-ms`: só service account, com `manage-users`/`view-users`/`query-users` (Admin API); segredo em `KC_TICKET_SHOW_MS_SECRET` (no compose, `KEYCLOAK_TICKET_SHOW_MS_SECRET` do `.env`) |
| Audiência | todo token dos clientes públicos leva `aud: ticket-show-ms` |
| Papéis de realm | `participante` (padrão de toda conta nova), `organizador`, `admin`; `segundo-fator` (interno) é herdado por organizador e admin |
| Sessão | token de acesso 5 min; sessão ociosa 30 min (vida do refresh); sessão máxima 10 h, e 8 h no cliente `ticket-show-admin` |
| 2FA (P17, padrão a) | fluxo `navegador ticket-show`: quem tem `segundo-fator` configura o TOTP no primeiro login e depois sempre informa o código |
| Senha | mínimo 8, diferente do e-mail; recuperação por link de 1 h |
| Bloqueio | 5 falhas → 15 min bloqueado |
| Cadastro | aberto, e-mail como usuário, confirmação de e-mail; e-mails pelo Mailpit em dev (`KC_SMTP_*`) |
| Tema | `infra/keycloak/themes/ticket-show` (sobre o `keycloak.v2`), CSS copiado de `ticket-show-web/packages/ui/src/keycloak.css` |

- **Contas de demonstração** só em dev: `infra/keycloak/demo/ticket-show-users-0.json` (montado pelo compose), as 8
  contas do seed com os mesmos ids e senha `demo1234`. Em produção monta-se só o realm.
- **Banco próprio:** o Keycloak usa o PostgreSQL `ticket-show-keycloak-db` (volume `ticket-show-keycloak-db-data`),
  separado do banco da API.
- **Mudar o realm:** editar o JSON e subir num Keycloak novo. Como o import ignora realm existente, num ambiente
  que já tem o realm a mudança vai pelo console ou pela Admin API e depois volta ao JSON (exportar com
  `kc.sh export --realm ticket-show --users skip`).
- **Pendente:** login social Google/Apple (P16 sem resposta: precisa das credenciais de cada provedor), aceite dos
  termos e CPF no cadastro e o listener de eventos para a API (T-01.01).
- **Teste:** `KeycloakRealmTest` confere no build os clientes PKCE, o cliente confidencial, os tempos, a senha, o
  bloqueio, o 2FA e que as contas de demonstração batem com o seed da API.

## Autorização (RNF-17)

Toda a API, exceto a documentação (`/v1/openapi.json`, `/v1/docs`), exige login. Há duas cadeias de segurança
(`security/config/SecurityConfig`):

| Rotas | Quem entra | Como |
|---|---|---|
| `/v1/checkin/**` | staff de portaria | `Authorization: Bearer <token do aparelho>`; o banco guarda só o SHA-256 (`checkin_staff_token.token_hash`). Token do Keycloak não vale aqui |
| todo o resto | usuários do Keycloak | `Authorization: Bearer <access token>` do realm `ticket-show` |

- **Token do Keycloak:** RS256 pelas chaves do realm (`KEYCLOAK_JWK_SET_URI`), `iss` = `KEYCLOAK_ISSUER`,
  `aud` com `ticket-show-ms`, `azp` entre os 5 clientes do realm, `typ` `Bearer`, `sub` presente e dentro da validade
  (`ticket-show.security.*` no `application.yml`). No compose a API busca as chaves em `keycloak:8080` e aceita o
  issuer `localhost:8181`, que é o que os navegadores veem.
- **Papéis vêm do banco**, não do token: a cada requisição a conta é carregada por `"user".external_subject = sub`
  e ganha `ROLE_<user_role.role>` (`ROLE_PARTICIPANT`, `ROLE_ORGANIZER`, `ROLE_PLATFORM_*`). Conta `CLOSED` → 401.
  Quem ainda não tem conta no banco (primeiro login) entra sem papéis; o perfil nasce no `GET /v1/me` (T-01.01).
- **Áreas do painel do organizador** (REGRAS §3.1): rota `/v1/org/**` leva
  `@PreAuthorize("@acesso.area('<área>')")`, com a área entre `dashboard`, `eventos`, `locais`, `participantes`,
  `cupons`, `checkin`, `financeiro`, `configuracoes` (`organizer/enums/OrganizerArea`). O bean `acesso`
  (`security/service/OrganizerAccessService`) acha o organizador do usuário (dono em `organizer.owner_user_id` ou
  membro `ACTIVE` em `organizer_member`) e confere o papel (`organizer/enums/TeamRole`):

  | Papel | Áreas |
  |---|---|
  | Proprietário, Administrador | todas |
  | Editor | dashboard, eventos, locais, participantes, cupons, checkin |
  | Financeiro | dashboard, financeiro |
  | Somente check-in | checkin |

  Fora de uma equipe → 403 `AUTH_SEM_PERMISSAO`; papel sem a área → 403 `EQUIPE_PAPEL_SEM_ACESSO`.
- **Cache de 30 s** (`access-cache-ttl`) do vínculo usuário → organizador. Quem mudar a equipe (aceitar convite,
  trocar papel, remover membro, trocar dono) publica `organizer/dto/OrganizerMembershipChanged(userId)` e o cache
  daquele usuário cai na hora.
- **Filtro por organizador** (REGRAS §5.3): o service pega `acesso.context().organizerId()` e o repository filtra
  com `:organizerId`. Registro de outro organizador → `ResourceNotFoundException` → 404 `RECURSO_NAO_ENCONTRADO`
  (o mesmo de quando não existe). O `OrganizerScopeTest` lê as migrations, acha as tabelas com `organizer_id` e
  falha o build se um SQL de `*RepositoryImpl` usar uma delas sem `:organizerId`. Para ler vários organizadores de
  propósito (login, vitrine pública, painel da plataforma), anotar o repository com
  `@CrossOrganizerQuery("motivo")`.
- **Rotas do organizador sem regra quebram o build:** o `OrganizerRoutesGuardTest` percorre todas as rotas
  `/v1/org/**` e exige `@acesso.area` com uma área válida.
- **Staff:** token inexistente, revogado ou vencido → 401; staff `PAUSED` → 403 `STAFF_PAUSADO`; convite ou aparelho
  ainda sem aprovação → 403 `STAFF_AGUARDANDO`. O controller recebe `@AuthenticationPrincipal StaffPrincipal` (staff,
  organizador, evento ou `ALL_EVENTS`, papel e portão), com `ROLE_STAFF` e `ROLE_STAFF_GATE`/`ROLE_STAFF_SUPERVISOR`.
- **Erros** 401/403/404 em `application/problem+json` (`ApiProblem`), com `traceId` igual ao `X-Request-Id` recebido
  (8 a 64 letras, números ou `-`) ou um novo.
- **Testes:** `support/SecurityTestSupport` assina tokens RS256 com uma chave do teste e valida com as mesmas regras de
  produção (`bearer(sub)`, `bearer(sub, claims -> ...)`), e cria contas, organizadores, membros, eventos e tokens de
  staff. Exemplo completo em `security/AuthorizationRulesTest`.

## Contrato de erros (RNF-19)

Toda resposta de erro é `application/problem+json` com o schema `ApiProblem` (RFC 9457, REGRAS §5.2):

```json
{
  "type": "about:blank",
  "title": "Lugar ocupado",
  "status": 409,
  "detail": "O lugar C105 acabou de ser ocupado. Escolha outro.",
  "instance": "/v1/pedidos",
  "code": "PEDIDO_LUGAR_OCUPADO",
  "fields": null,
  "traceId": "4bf92f3577b34da6"
}
```

- **`code`** vem do enum `commons/enums/ErrorCode`, publicado no OpenAPI (o front gera o tipo a partir dele).
  O front decide pelo `code`, nunca pelo texto. O `detail` é a mensagem em pt-BR para mostrar ao usuário.
- **`traceId`**: o `X-Request-Id` que o front mandou (8 a 64 letras, números ou `-`) ou um novo. O
  `RequestIdFilter` o devolve no cabeçalho `X-Request-Id` de **toda** resposta e o põe no MDC: toda linha de log
  da requisição sai com `[<traceId>]`. Para achar o log de um erro, basta procurar pelo `traceId`.
- **Como lançar erros** (`commons/exception`):

  | Situação | Exceção | Resposta |
  |---|---|---|
  | Pré-condição de domínio | `DomainGuard.require/notNull/notBlank/maxLength` | 422 `REGRA_NEGOCIO` (ou o código passado) |
  | Regra de negócio com código próprio | `new DomainRuleViolationException(ErrorCode.CUPOM_EXPIRADO, "...")` | status do código (422) |
  | Conflito de estado ou de concorrência | `new ResourceConflictException("...")` ou com código (`PEDIDO_LUGAR_OCUPADO`) | 409 `ESTADO_INVALIDO` ou o código |
  | Não existe ou é de outro dono | `new ResourceNotFoundException("Evento")` | 404 `RECURSO_NAO_ENCONTRADO` |

- **Tratados sozinhos** pelo `ApiExceptionHandler`:
  - `@Valid` no corpo, `@Validated` nos parâmetros, parâmetro, cabeçalho ou parte ausentes, tipo errado
    (inclusive dentro do JSON) → 400 `VALIDACAO` com **todos** os erros em `fields` (`nome`, `itens[1].lugar`,
    `Idempotency-Key`). As mensagens do Bean Validation saem sempre em pt-BR (`spring.web.locale`).
  - JSON malformado, método ou `Content-Type` não aceitos → `REQUISICAO_INVALIDA` com o status real (400, 405
    com `Allow`, 415).
  - Rota inexistente → 404 `RECURSO_NAO_ENCONTRADO`.
  - Negação do `@PreAuthorize` → 403 com o código da regra (`EQUIPE_PAPEL_SEM_ACESSO`) ou `AUTH_SEM_PERMISSAO`.
  - Qualquer outra exceção → 500 `ERRO_INTERNO` com mensagem genérica; a exceção, com stack trace, vai só para o
    log.
- **Erro fora dos controllers** (num filtro, no servidor): o `/error` padrão do Spring foi trocado pelo
  `ApiErrorController`, que também responde `ApiProblem` e registra o 5xx no log com o `traceId`.
- **Teste:** `commons/config/ApiErrorContractTest` cobre cada caso e confere que o `traceId` do corpo é o do
  cabeçalho e aparece no log.

## Jobs agendados (RNF-26)

Os processos automáticos (expirar reservas, lembretes, repasses, limpezas) são métodos `@Scheduled` com o lock
do ShedLock na tabela `shedlock`: com várias instâncias da API, cada job roda **uma vez por ciclo**. O registro
de cada execução fica em `scheduled_job_run`, que alimenta o painel do admin.

```java
@Component
@RequiredArgsConstructor
class ReservationExpiryJob {

	private final ScheduledJobService jobs;

	@Scheduled(cron = "0 * * * * *")
	@SchedulerLock(name = "expirar-reservas", lockAtMostFor = "PT5M")
	public void run() {
		jobs.runInBatches("expirar-reservas", 500, holdService::expiredAfter, holdService::release);
	}

}
```

- **Lock** (`admin/config/SchedulingConfig`): `@SchedulerLock(name = ...)` com o mesmo nome do job (até 64
  caracteres). `lockAtMostFor` é o tempo máximo de um ciclo (padrão 30 min, para o caso de a instância morrer no
  meio); `lockAtLeastFor` evita que outra instância repita o ciclo quando o relógio dela está um pouco adiantado.
  Os horários são gravados em UTC com o relógio da instância: as instâncias precisam de NTP.
- **Registro** (`admin/service/ScheduledJobService`, usável por qualquer módulo):
  - `run(nome, () -> quantidadeProcessada)`: uma execução simples;
  - `runInBatches(nome, tamanho, fonte, tratamento)`: lotes com cursor. A fonte recebe o último item
    processado (vazio no primeiro lote) e devolve os próximos, por exemplo
    `WHERE id > :ultimoId ORDER BY id LIMIT :limite`. Termina quando um lote vem menor que o tamanho.
  - Cada execução fica `RUNNING`, depois `SUCCEEDED` com a quantidade ou `FAILED` com o erro (até 2000
    caracteres). Um erro não derruba o agendador: o job roda de novo no próximo ciclo. Não há transação em
    volta do job: cada lote ou item decide a sua.
- **Painel:** `GET /v1/admin/jobs` (equipe da plataforma, P18 padrão) devolve a última execução de cada job com
  duração, itens processados, erro e último sucesso. Collection em `docs/postman/admin-jobs.postman_collection.json`
  e dados de exemplo em `docs/postman/admin-jobs-dev.sql`.
- **Desligar o agendamento** numa instância (por exemplo, uma réplica só de leitura): `TICKET_SHOW_JOBS_ENABLED=false`
  (`ticket-show.jobs.enabled`). O lock continua valendo nas outras.
- **Pendente:** outbox de eventos com retry para consumidores assíncronos. As métricas dos jobs (`ticketshow.jobs.runs`) estão na secção «Observabilidade (RNF-32)».

## Observabilidade (RNF-32)

- **Toda linha de log da requisição** leva o `traceId` (o mesmo do `X-Request-Id` e do `traceId` do `ApiProblem`
  mostrado ao usuário) e quem fez: `userId` (usuário logado, `security/config/LogContextInterceptor`) ou `staffId`
  (portaria). Nunca nome, e-mail, CPF nem token.
  - Local (texto): `... [rastreio-compra-42] [0194...-uuid-do-usuario] b.c.t.c.config.ApiExceptionHandler : Erro inesperado ...`
  - Staging e produção: JSON em uma linha (formato Logstash, nativo do Spring Boot, sem dependência nova), com
    `traceId`, `userId`/`staffId` como campos, pronto para Loki ou serviço gerenciado. Busca: `{traceId="rastreio-compra-42"}`.
- **Achar um erro de compra:** o usuário informa o código do erro na tela (`traceId`); procura-se esse valor nos logs
  e aparecem todas as linhas daquela requisição, inclusive o stack trace do `ApiExceptionHandler`.
- **Health:** `GET /actuator/health` (e `/liveness`, `/readiness`) é público e devolve só `{"status":"UP"}`, sem
  componentes: é o health check do deploy (RNF-30) e a base da status page.
- **Métricas Prometheus:** `GET /actuator/prometheus` só com `Authorization: Bearer <METRICS_SCRAPE_TOKEN>` (o token
  do coletor, comparado em tempo constante; token do Keycloak não vale). Sem a variável, as métricas ficam fechadas
  (401). Os demais endpoints do actuator não são expostos e a cadeia nega qualquer outra rota de `/actuator/**`.
  Em produção o Caddy (RNF-30) não deve publicar `/actuator/prometheus`; o Prometheus lê pela rede interna.
  - `http_server_requests_seconds_bucket{uri,status,...}`: latência por rota (p95 com `histogram_quantile(0.95, ...)`)
    e taxa de 5xx.
  - `ticketshow_api_errors_total{code,status}`: todo erro devolvido (ApiProblem), por código do catálogo, inclusive
    401/403 da segurança e o `/error` de filtros.
  - `ticketshow_jobs_runs_seconds_count{job,status}` (e `_sum`, `_max`): execuções dos jobs por resultado.
  - `disk_free_bytes`/`disk_total_bytes`, JVM, pool do banco (Hikari): padrão do Spring Boot. Todas com
    `application="ticket-show-ms"`.
- **Alertas sugeridos** (regras do Prometheus/Grafana, a configurar com o RNF-30):
  - 5xx > 1%: `sum(rate(http_server_requests_seconds_count{status=~"5.."}[5m])) / sum(rate(http_server_requests_seconds_count[5m])) > 0.01`
  - job falhando: `increase(ticketshow_jobs_runs_seconds_count{status="FAILED"}[15m]) > 0`
  - disco > 80%: `1 - disk_free_bytes / disk_total_bytes > 0.8`
- **Jobs:** cada execução e falha também fica em `scheduled_job_run` (RNF-26) e no `GET /v1/admin/jobs`.
- **Pendente:** vendas por minuto, filas de e-mail e webhooks (quando os módulos `order`, `notification` e `payment`
  existirem); traces OpenTelemetry, Sentry, coletor/Grafana/Loki, alertas de webhook parado e certificado vencendo
  e a status page, que dependem do RNF-30; id do pedido no MDC com o módulo `order`.

## Ambientes e configuração (RNF-29)

| Perfil | Ambiente (`ticket-show.environment.name`) | Configuração | Seed demo | OpenAPI | Sandbox |
|---|---|---|---|---|---|
| `dev` (padrão) | `LOCAL` | variáveis com padrão local + `application-dev.yml` | sim | sim | sim |
| `staging` | `STAGING` | só variáveis de ambiente | não | sim | sim |
| `prod` | `PRODUCTION` | só variáveis de ambiente | não | não | **nunca** |

- **Variáveis obrigatórias em staging e prod** (sem elas a API não sobe): `SPRING_PROFILES_ACTIVE`, `DB_URL`,
  `DB_USERNAME`, `DB_PASSWORD`, `KEYCLOAK_ISSUER`, `KEYCLOAK_JWK_SET_URI`. Os dois perfis confiam em `X-Forwarded-*`
  (`server.forward-headers-strategy=framework`): a API precisa ficar atrás do balanceador, nunca exposta direto.
- **Ligado por engano junto com `dev`**, o `prod` vence: é o último documento do `application.yml`.
- **Rotas de sandbox** (`/v1/sandbox/**`, ex.: simular pagamento): o controller leva `@SandboxOnly`
  (`commons/annotation`) e só existe com `ticket-show.environment.sandbox-enabled=true`. Ligar a flag em produção
  impede a subida (`DeploymentProperties`).
- **Segredos:** nunca no Git (NORMAS §15). Local: `.env` e `application-dev.yml`. Staging/produção: variáveis
  injetadas pela hospedagem (cofre a definir, ADR-0006).
- **CI:** o job `secrets` roda o gitleaks no histórico inteiro; achado falha o build. Segredo vazado precisa ser
  trocado, apagar o commit não basta.
- **Pendente:** cofre de segredos, PSP sandbox e e-mail para Mailpit/lista permitida em staging (cards de pagamento e
  RNF-22), CORS de `*.staging.ingressos.com`.

## Auditoria (RNF-27)

Duas trilhas, as duas só de inserção (gatilhos recusam `UPDATE`, `DELETE` e `TRUNCATE`):

- **`audit_change_log`** (automática, NORMAS §13): toda alteração de linha, gravada pelos gatilhos do banco. O
  `audit/config/AuditingTransactionManager` passa ao banco, no início de cada transação, quem agiu
  (`app.actor_id`, `app.actor_name`) e o traceId da requisição (`app.request_id`). Sem login, fica vazio (sistema).
- **`audit_event`** (de negócio, REGRAS §5.6): o service da ação sensível chama o `AuditService`:

```java
auditService.record(AuditEntry.of(AuditAction.REFUND_APPROVED, AuditTargetType.REFUND, refund.getId())
		.organizer(order.getOrganizerId())
		.change(Map.of("status", "REQUESTED"), Map.of("status", "APPROVED", "amountCents", 12000)));
```

- **`record`** grava na transação de quem chama e **exige uma** (`Propagation.MANDATORY`): se a ação falhar, o
  registro some com ela; chamada fora de transação dá `IllegalTransactionStateException`.
- **`recordAccess`** é para leitura de dado sensível (documento KYC, comprovante de meia, exportação com CPF
  completo): grava numa transação própria, por isso funciona em services `readOnly`. Sem antes/depois.
- **Quem, onde e quando** a auditoria descobre sozinha (`audit/vo/AuditActor`): usuário logado = id da conta,
  nome do token (`name`, senão `preferred_username`, senão o `sub`) e o papel de plataforma mais alto
  (`PLATFORM_SUPER_ADMIN` > `PLATFORM_OPERATIONS` > `PLATFORM_FINANCE` > `PLATFORM_COMMERCIAL` > `ORGANIZER` >
  `PARTICIPANT`); staff de portaria = id do staff, papel `STAFF_GATE`/`STAFF_SUPERVISOR` e o organizador dele. IP
  = `remoteAddr` da requisição; `request_id` = traceId (o mesmo do `X-Request-Id` e dos logs).
- **Catálogo:** `AuditAction` (moderação, verificação e documentos do organizador, mapa, reembolso aprovado/recusado,
  chargeback, bloqueio de comprador, troca de titular, conta bancária, saque, papel na equipe e na plataforma, staff
  de portaria, exportação de dados pessoais, documento visualizado) e `AuditTargetType` (o nome da tabela do alvo).
  O banco só aceita esses valores (`ck_audit_event_action`, `ck_audit_event_target_type`, V14): ação nova entra no
  enum **e** numa migration nova.
- `before`/`after` são qualquer objeto, gravado como JSON: **não** passe senha, token, número de cartão nem o
  documento em si; o CPF completo só como indicação do que foi exportado (ex.: `{"campos": ["cpf"]}`).
- **Pendente:** cada card de ação sensível (moderação, reembolso, conta bancária, equipe, exportação…) chama o
  `AuditService`; a tela de consulta da auditoria; a limpeza após 5 anos (os gatilhos hoje recusam `DELETE`;
  o primeiro registro só chega aos 5 anos em 2031); IP real atrás de proxy (`server.forward-headers-strategy`, RNF-29).

## Ambiente local com Docker Compose (RNF-05)

`docker compose up -d` sobe a infraestrutura; `docker compose --profile app up -d --build` sobe também a API em
contêiner (alternativa a rodar no IntelliJ). Portas só em `127.0.0.1`, desviadas das da Via Media e configuráveis
no `.env`:

| Serviço | Contêiner | Endereço | Para quê |
|---|---|---|---|
| PostgreSQL 17 | `ticket-show-db` | `localhost:5433` | Banco da API (`ticket-show-db`) |
| Keycloak 26.6 | `ticket-show-keycloak` | http://localhost:8181 | Login, realm `ticket-show` (RNF-16); console com `KEYCLOAK_ADMIN_*` do `.env` |
| PostgreSQL 17 | `ticket-show-keycloak-db` | só na rede do compose | Banco próprio do Keycloak |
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
