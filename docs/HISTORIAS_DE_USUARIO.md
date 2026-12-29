# Ticket Show: histórias de usuário

Cópia de todos os cards da lista BACKLOG do quadro [Ticket Show no Trello](https://trello.com/b/ferofLFg/ticket-show), gerada em 16/12/2026 (119 cards).
O Trello continua a ser a fonte: se um card mudar lá, este arquivo precisa ser gerado de novo.

As perguntas ao dono (`❓ Pnn`) que se repetiam em vários cards estão reunidas uma vez só no [Apêndice](#apêndice-perguntas-ao-dono), com os cards que as citam.

## Índice

- [Como ler os cards e definição de pronto](#como-ler-os-cards-e-definição-de-pronto)
- [Fase 0 · Fundação](#fase-0--fundação) (18 cards)
  - [RNF-01 · Estrutura do monólito modular](#rnf-01--estrutura-do-monólito-modular)
  - [RNF-02 · Padrões de código e revisão](#rnf-02--padrões-de-código-e-revisão)
  - [RNF-03 · Migrations com Flyway](#rnf-03--migrations-com-flyway)
  - [RNF-04 · Contrato OpenAPI](#rnf-04--contrato-openapi)
  - [RNF-05 · Ambiente local com Docker Compose](#rnf-05--ambiente-local-com-docker-compose)
  - [RNF-06 · Monorepo do front](#rnf-06--monorepo-do-front)
  - [RNF-11 · Pacote `ui`](#rnf-11--pacote-ui)
  - [RNF-13 · Pacote `api`](#rnf-13--pacote-api)
  - [RNF-14 · Pacote `auth`](#rnf-14--pacote-auth)
  - [RNF-15 · Pacote `utils`](#rnf-15--pacote-utils)
  - [RNF-16 · Keycloak](#rnf-16--keycloak)
  - [RNF-17 · Autorização por papel, área e organizador](#rnf-17--autorização-por-papel-área-e-organizador)
  - [RNF-19 · Contrato de erros e cliente HTTP](#rnf-19--contrato-de-erros-e-cliente-http)
  - [RNF-26 · Jobs agendados com lock](#rnf-26--jobs-agendados-com-lock)
  - [RNF-27 · Auditoria](#rnf-27--auditoria)
  - [RNF-29 · Ambientes e configuração](#rnf-29--ambientes-e-configuração)
  - [RNF-32 · Observabilidade](#rnf-32--observabilidade)
  - [RNF-36 · Acessibilidade e responsividade](#rnf-36--acessibilidade-e-responsividade)
- [Fase 1 · Identidade e organizador](#fase-1--identidade-e-organizador) (14 cards)
  - [RNF-08 · App `organizador`](#rnf-08--app-organizador)
  - [RNF-09 · App `admin`](#rnf-09--app-admin)
  - [T-01.01 · Back-end · Entrar, cadastro e recuperação de senha](#t-0101--back-end--entrar-cadastro-e-recuperação-de-senha)
  - [T-01.01 · Front-end · Entrar, cadastro e recuperação de senha](#t-0101--front-end--entrar-cadastro-e-recuperação-de-senha)
  - [T-01.02 · Back-end · Cadastro de organizador](#t-0102--back-end--cadastro-de-organizador)
  - [T-01.02 · Front-end · Cadastro de organizador](#t-0102--front-end--cadastro-de-organizador)
  - [T-08.02 · Back-end · Dados da produtora](#t-0802--back-end--dados-da-produtora)
  - [T-08.02 · Front-end · Dados da produtora](#t-0802--front-end--dados-da-produtora)
  - [T-08.03 · Back-end · Verificação (KYC)](#t-0803--back-end--verificação-kyc)
  - [T-08.03 · Front-end · Verificação (KYC)](#t-0803--front-end--verificação-kyc)
  - [T-08.04 · Back-end · Equipe e permissões](#t-0804--back-end--equipe-e-permissões)
  - [T-08.04 · Front-end · Equipe e permissões](#t-0804--front-end--equipe-e-permissões)
  - [T-09.03 · Back-end · Organizadores](#t-0903--back-end--organizadores)
  - [T-09.03 · Front-end · Organizadores](#t-0903--front-end--organizadores)
- [Fase 2 · Locais e mapa](#fase-2--locais-e-mapa) (6 cards)
  - [RNF-12 · Pacote `mapa-lugares`](#rnf-12--pacote-mapa-lugares)
  - [RNF-25 · Armazenamento de arquivos](#rnf-25--armazenamento-de-arquivos)
  - [T-06.01 · Back-end · Locais e plantas](#t-0601--back-end--locais-e-plantas)
  - [T-06.01 · Front-end · Locais e plantas](#t-0601--front-end--locais-e-plantas)
  - [T-09.04 · Back-end · Mapas de locais](#t-0904--back-end--mapas-de-locais)
  - [T-09.04 · Front-end · Mapas de locais](#t-0904--front-end--mapas-de-locais)
- [Fase 3 · Eventos](#fase-3--eventos) (16 cards)
  - [T-05.02 · Back-end · Meus eventos](#t-0502--back-end--meus-eventos)
  - [T-05.02 · Front-end · Meus eventos](#t-0502--front-end--meus-eventos)
  - [T-05.03 · Back-end · Editor · Informações, data e sessões](#t-0503--back-end--editor--informações-data-e-sessões)
  - [T-05.03 · Front-end · Editor · Informações, data e sessões](#t-0503--front-end--editor--informações-data-e-sessões)
  - [T-05.04 · Back-end · Editor · Página do evento](#t-0504--back-end--editor--página-do-evento)
  - [T-05.04 · Front-end · Editor · Página do evento](#t-0504--front-end--editor--página-do-evento)
  - [T-05.05 · Back-end · Editor · Local e mapa de lugares](#t-0505--back-end--editor--local-e-mapa-de-lugares)
  - [T-05.05 · Front-end · Editor · Local e mapa de lugares](#t-0505--front-end--editor--local-e-mapa-de-lugares)
  - [T-05.06 · Back-end · Editor · Ingressos e lotes](#t-0506--back-end--editor--ingressos-e-lotes)
  - [T-05.06 · Front-end · Editor · Ingressos e lotes](#t-0506--front-end--editor--ingressos-e-lotes)
  - [T-05.07 · Back-end · Editor · Configurações](#t-0507--back-end--editor--configurações)
  - [T-05.07 · Front-end · Editor · Configurações](#t-0507--front-end--editor--configurações)
  - [T-05.08 · Back-end · Editor · Revisar e publicar](#t-0508--back-end--editor--revisar-e-publicar)
  - [T-05.08 · Front-end · Editor · Revisar e publicar](#t-0508--front-end--editor--revisar-e-publicar)
  - [T-09.02 · Back-end · Moderação de eventos](#t-0902--back-end--moderação-de-eventos)
  - [T-09.02 · Front-end · Moderação de eventos](#t-0902--front-end--moderação-de-eventos)
- [Fase 4 · Vitrine](#fase-4--vitrine) (8 cards)
  - [RNF-07 · App `cliente` (site público)](#rnf-07--app-cliente-site-público)
  - [RNF-20 · SEO](#rnf-20--seo)
  - [T-02.01 · Back-end · Página inicial (vitrine)](#t-0201--back-end--página-inicial-vitrine)
  - [T-02.01 · Front-end · Página inicial (vitrine)](#t-0201--front-end--página-inicial-vitrine)
  - [T-02.02 · Back-end · Explorar (busca e filtros)](#t-0202--back-end--explorar-busca-e-filtros)
  - [T-02.02 · Front-end · Explorar (busca e filtros)](#t-0202--front-end--explorar-busca-e-filtros)
  - [T-02.03 · Back-end · Página do evento](#t-0203--back-end--página-do-evento)
  - [T-02.03 · Front-end · Página do evento](#t-0203--front-end--página-do-evento)
- [Fase 5 · Compra](#fase-5--compra) (13 cards)
  - [RNF-21 · Pagamentos com PSP brasileiro](#rnf-21--pagamentos-com-psp-brasileiro)
  - [RNF-22 · E-mails e notificações](#rnf-22--e-mails-e-notificações)
  - [RNF-23 · Concorrência na venda](#rnf-23--concorrência-na-venda)
  - [RNF-24 · QR assinado e validação única](#rnf-24--qr-assinado-e-validação-única)
  - [PA-01 · Expirar reservas de lugar](#pa-01--expirar-reservas-de-lugar)
  - [PA-02 · Expirar pedidos Pix e boleto](#pa-02--expirar-pedidos-pix-e-boleto)
  - [PA-03 · Encerrar eventos](#pa-03--encerrar-eventos)
  - [PA-04 · Webhooks do PSP](#pa-04--webhooks-do-psp)
  - [PA-05 · Envio de e-mails (outbox)](#pa-05--envio-de-e-mails-outbox)
  - [T-03.01 · Back-end · Checkout](#t-0301--back-end--checkout)
  - [T-03.01 · Front-end · Checkout](#t-0301--front-end--checkout)
  - [T-03.02 · Back-end · Pedido](#t-0302--back-end--pedido)
  - [T-03.02 · Front-end · Pedido](#t-0302--front-end--pedido)
- [Fase 6 · Pós-compra e suporte](#fase-6--pós-compra-e-suporte) (7 cards)
  - [T-04.01 · Back-end · Meus ingressos](#t-0401--back-end--meus-ingressos)
  - [T-04.01 · Front-end · Meus ingressos](#t-0401--front-end--meus-ingressos)
  - [T-01.03 · Back-end · Perfil, privacidade e cartão salvo](#t-0103--back-end--perfil-privacidade-e-cartão-salvo)
  - [T-01.03 · Front-end · Perfil, privacidade e cartão salvo](#t-0103--front-end--perfil-privacidade-e-cartão-salvo)
  - [T-09.05 · Back-end · Pedidos, reembolsos e chargebacks](#t-0905--back-end--pedidos-reembolsos-e-chargebacks)
  - [T-09.05 · Front-end · Pedidos, reembolsos e chargebacks](#t-0905--front-end--pedidos-reembolsos-e-chargebacks)
  - [PA-12 · Reembolso em lote de evento cancelado](#pa-12--reembolso-em-lote-de-evento-cancelado)
- [Fase 7 · Check-in](#fase-7--check-in) (7 cards)
  - [RNF-10 · App `checkin` (PWA offline)](#rnf-10--app-checkin-pwa-offline)
  - [T-07.03 · Back-end · Check-in e equipe de portaria](#t-0703--back-end--check-in-e-equipe-de-portaria)
  - [T-07.03 · Front-end · Check-in e equipe de portaria](#t-0703--front-end--check-in-e-equipe-de-portaria)
  - [T-10.01 · Back-end · Entrar na portaria](#t-1001--back-end--entrar-na-portaria)
  - [T-10.01 · Front-end · Entrar na portaria](#t-1001--front-end--entrar-na-portaria)
  - [T-10.02 · Back-end · Validar entrada](#t-1002--back-end--validar-entrada)
  - [T-10.02 · Front-end · Validar entrada](#t-1002--front-end--validar-entrada)
- [Fase 8 · Gestão do organizador](#fase-8--gestão-do-organizador) (9 cards)
  - [T-07.01 · Back-end · Participantes](#t-0701--back-end--participantes)
  - [T-07.01 · Front-end · Participantes](#t-0701--front-end--participantes)
  - [T-07.02 · Back-end · Cupons](#t-0702--back-end--cupons)
  - [T-07.02 · Front-end · Cupons](#t-0702--front-end--cupons)
  - [T-05.01 · Back-end · Dashboard](#t-0501--back-end--dashboard)
  - [T-05.01 · Front-end · Dashboard](#t-0501--front-end--dashboard)
  - [T-08.01 · Back-end · Financeiro](#t-0801--back-end--financeiro)
  - [T-08.01 · Front-end · Financeiro](#t-0801--front-end--financeiro)
  - [PA-08 · Liberar saldo e processar saques](#pa-08--liberar-saldo-e-processar-saques)
- [Fase 9 · Operação](#fase-9--operação) (13 cards)
  - [T-09.01 · Back-end · Visão geral da plataforma](#t-0901--back-end--visão-geral-da-plataforma)
  - [T-09.01 · Front-end · Visão geral da plataforma](#t-0901--front-end--visão-geral-da-plataforma)
  - [T-09.06 · Back-end · Leads](#t-0906--back-end--leads)
  - [T-09.06 · Front-end · Leads](#t-0906--front-end--leads)
  - [T-09.07 · Back-end · Pagamentos e gateway](#t-0907--back-end--pagamentos-e-gateway)
  - [T-09.07 · Front-end · Pagamentos e gateway](#t-0907--front-end--pagamentos-e-gateway)
  - [T-09.08 · Back-end · E-mails transacionais](#t-0908--back-end--e-mails-transacionais)
  - [T-09.08 · Front-end · E-mails transacionais](#t-0908--front-end--e-mails-transacionais)
  - [PA-06 · Lembrete 24 h antes do evento](#pa-06--lembrete-24-h-antes-do-evento)
  - [PA-07 · Lista de espera: passar a vez](#pa-07--lista-de-espera-passar-a-vez)
  - [PA-09 · Expirar acesso do staff](#pa-09--expirar-acesso-do-staff)
  - [PA-10 · Retenção e limpeza (LGPD)](#pa-10--retenção-e-limpeza-lgpd)
  - [PA-11 · Conciliação diária com o PSP](#pa-11--conciliação-diária-com-o-psp)
- [Fase 10 · Produção e apps](#fase-10--produção-e-apps) (7 cards)
  - [RNF-18 · Cabeçalhos, CORS, rate limit e anti-bot](#rnf-18--cabeçalhos-cors-rate-limit-e-anti-bot)
  - [RNF-28 · LGPD e retenção](#rnf-28--lgpd-e-retenção)
  - [RNF-30 · Deploy na VPS e proxy](#rnf-30--deploy-na-vps-e-proxy)
  - [RNF-31 · CI/CD](#rnf-31--cicd)
  - [RNF-33 · Backups](#rnf-33--backups)
  - [RNF-34 · API para o app do organizador](#rnf-34--api-para-o-app-do-organizador)
  - [RNF-35 · API para o app do cliente](#rnf-35--api-para-o-app-do-cliente)
- [Apêndice: perguntas ao dono](#apêndice-perguntas-ao-dono) (40)

## Como ler os cards e definição de pronto

[Card no Trello](https://trello.com/c/ZlI8Fyna) · Etiquetas: —

#### Como ler cada tela

- `T-AA.NN · Back-end · Nome`: história, origem (`US-xx.xx`), quem usa, dependências, **contrato da API** (método,
  rota, quem pode, pedido, resposta, erros), regras, permissões, dados/migrations, eventos disparados, como implementar e
  critérios de aceitação. É a fonte do contrato.
- `T-AA.NN · Front-end · Nome`: rota, componentes e campos (com as mesmas validações da API), pacotes, estados, textos,
  comportamento em celular e computador, como implementar e critérios.
- `PA-NN`: processos automáticos (sem tela). `RNF-NN`: requisitos não funcionais e base dos projetos.
- Todas as rotas da API têm prefixo `https://api.ingressos.com/v1`. Corpo e respostas em JSON (camelCase).
  Valores em **centavos**; datas em ISO 8601 UTC. Erros no formato de §5.2 das regras (`codigo`, `mensagem`, `campos`, `traceId`).
- "Quem pode": `público` (sem login), `participante`, `org:<área>` (organizador ou membro com acesso à área, §3.1 das
  regras), `admin` (equipe da plataforma ❓ P18), `staff` (token do check-in), `psp` (webhook assinado).

#### Áreas

- **Área:** T-01
  - **Tema:** Acesso e conta
  - **App do monorepo:** Keycloak (tema) + `cliente` + `organizador`
  - **Módulos do back-end:** `identidade`, `organizador`
- **Área:** T-02
  - **Tema:** Vitrine
  - **App do monorepo:** `cliente`
  - **Módulos do back-end:** `evento`, `lead`
- **Área:** T-03
  - **Tema:** Compra
  - **App do monorepo:** `cliente`
  - **Módulos do back-end:** `pedido`, `pagamento`, `cupom`, `ingresso`
- **Área:** T-04
  - **Tema:** Área do participante
  - **App do monorepo:** `cliente`
  - **Módulos do back-end:** `ingresso`, `pedido`
- **Área:** T-05
  - **Tema:** Eventos do organizador
  - **App do monorepo:** `organizador`
  - **Módulos do back-end:** `evento`, `financeiro` (estatísticas)
- **Área:** T-06
  - **Tema:** Locais do organizador
  - **App do monorepo:** `organizador`
  - **Módulos do back-end:** `local`
- **Área:** T-07
  - **Tema:** Público e vendas do organizador
  - **App do monorepo:** `organizador`
  - **Módulos do back-end:** `ingresso`, `cupom`, `checkin`, `notificacao`
- **Área:** T-08
  - **Tema:** Conta do organizador
  - **App do monorepo:** `organizador`
  - **Módulos do back-end:** `organizador`, `financeiro`
- **Área:** T-09
  - **Tema:** Administração da plataforma
  - **App do monorepo:** `admin`
  - **Módulos do back-end:** `admin` + módulos de cada assunto
- **Área:** T-10
  - **Tema:** Check-in na portaria
  - **App do monorepo:** `checkin` ❓ P19
  - **Módulos do back-end:** `checkin`

#### Definição de pronto (vale para todos os cards)

**Back-end (`ticketeira-ms`)**
- Endpoints do contrato implementados e publicados no OpenAPI (RNF-04), com exemplos.
- Permissões: papel + área + dono (`organizador_id` do token); recurso de outro organizador → 404 (RNF-17).
- Validações iguais às do contrato; erros com código estável (RNF-19).
- Migration Flyway versionada (RNF-03); índices para as consultas da tela.
- Testes: unidade das regras + integração (Testcontainers com PostgreSQL) dos endpoints, incluindo acesso negado e erros.
- Ações sensíveis na auditoria (RNF-27); e-mails pela outbox (RNF-22); logs com `traceId` e id do pedido (RNF-32).

**Front-end (`ticketeira-web`)**
- Tela ligada à API real pelo `packages/api` (tipos gerados); sem dados fixos.
- Estados: **carregando** (esqueleto), **vazio** (mensagem + ação), **erro** (mensagem da API + "Tentar de novo"),
  **sem permissão** (403 → "Seu papel não dá acesso a esta área").
- Mesmas validações da API no formulário (mensagens iguais); erros de campo vindos da API aparecem no campo.
- Componentes do `packages/ui`; responsiva (celular 360 px e computador ≥ 1280 px); acessível (RNF-36).
- Testes de componente (Vitest + Testing Library) e um fluxo E2E (Playwright) do caminho feliz.

## Fase 0 · Fundação

### RNF-01 · Estrutura do monólito modular

[Card no Trello](https://trello.com/c/sE0C27NY) · Etiquetas: Requisito não funcional, Fase 0 · Fundação, Pergunta, Decidir primeiro

- **Repo:** `ticketeira-ms`.
- **O quê:** um só serviço Spring Boot com módulos isolados: `identidade`, `organizador`, `evento`, `local`, `pedido`,
  `pagamento`, `ingresso`, `checkin`, `financeiro`, `cupom`, `admin`, `notificacao`, `lead`, mais `compartilhado`.
- **Como implementar:** Java 25 + Spring Boot 3.x + Spring Modulith ❓ P2; pacote por módulo (`br.com.ticketeira.<modulo>`)
  com `api` (interfaces públicas e eventos), `dominio`, `aplicacao`, `infra`, `web`; comunicação entre módulos só por
  interfaces públicas ou eventos de domínio (`ApplicationEventPublisher` + tabela de eventos publicados do Modulith);
  cada módulo dono das suas tabelas (prefixo ou schema); teste `ApplicationModules.verify()` no build.
- **Critérios:** o build falha se um módulo usa classe interna de outro; cada módulo tem testes próprios.
- **Depende de:** —.
- **Estado do back-end:** ✅ 16/12/2026. Pacote base `br.com.ticketshow`, 17 módulos em inglês (os do card mais
  `storage`, `audit`, `security`; `compartilhado` = `commons`), cada um com `package-info.java` (responsabilidade e
  tabelas). Estrutura interna e regras pelas NORMAS §2 (não `api/dominio/aplicacao/infra/web`). Verificação com
  **ArchUnit** em vez de Spring Modulith (P2 respondida assim): `ModularArchitectureTest` falha o build se um módulo
  usar `repository`/`controller`/`config`/`job` de outro, se o `commons` depender de um módulo ou se surgir pacote
  fora dos módulos declarados. Ciclos entre módulos e eventos de domínio ficam para quando houver código que os use.
  «Cada módulo tem testes próprios» passa a valer a cada card que criar código no módulo.

### RNF-02 · Padrões de código e revisão

[Card no Trello](https://trello.com/c/9Y4dsrTf) · Etiquetas: Requisito não funcional, Fase 0 · Fundação, Pergunta

- **Repo:** todos.
- **O quê:** normas comuns ❓ P1 (o documento de referência de segurança não foi encontrado; até ele chegar, valem estas).
- **Como implementar:** Java: formatação Spotless (Google Java Format), Checkstyle, ErrorProne, testes JUnit 5 + AssertJ +
  Testcontainers, cobertura mínima 70% nas regras; TS: ESLint + Prettier + `tsc --noEmit` estrito; commits no padrão
  Conventional Commits; PR com revisão obrigatória e CI verde; nomes do domínio em português, código técnico em inglês
  permitido; ADRs em `docs/adr`.
- **Critérios:** CI bloqueia merge com lint ou teste falhando.
- **Depende de:** RNF-31.
- **Estado do back-end:** 🟡 16/12/2026. `./mvnw verify` barra: Checkstyle com as regras das NORMAS (no lugar de
  Spotless/Google Java Format, que usa 2 espaços), ErrorProne, ArchUnit (`@Autowired` em campo, setter em entidade,
  módulos) e JaCoCo ≥ 70% em `entity`/`vo`/`service`. CI mínimo em `.github/workflows/ci.yml`, modelo de PR em
  `.github/pull_request_template.md`, ADRs 0001–0005 em `docs/adr`. P1 respondida: as NORMAS são o padrão.
  Fora, de propósito: Testcontainers (as NORMAS usam PostgreSQL embutido), nomes em português (ADR-0005), lint de
  TypeScript (o front ainda não existe). **Falta** para o critério: o repositório ir para o GitHub e o job
  `verify` virar obrigatório na proteção da branch (o pipeline completo é o RNF-31).

### RNF-03 · Migrations com Flyway

[Card no Trello](https://trello.com/c/YVQLpAGv) · Etiquetas: Requisito não funcional, Fase 0 · Fundação

- **Repo:** `ticketeira-ms`.
- **O quê:** esquema do banco versionado.
- **Como implementar:** `db/migration/V<n>__<modulo>_<assunto>.sql`; nunca editar migration publicada; dados de demonstração
  em `db/seed` só no perfil `dev` (as contas do protótipo: admin, ana, org, editor e organizadores de exemplo); PostgreSQL 17;
  `uuid` para ids expostos de usuário/pedido e `bigint` para internos; `timestamptz` sempre.
- **Critérios:** banco vazio sobe até a última versão no CI; migration falha → deploy para.
- **Depende de:** RNF-01.
- **Estado do back-end:** ✅ 16/12/2026. Flyway com V1–V13 (esquema completo). Seed de demonstração em
  `db/seed/R__demo_accounts.sql` (repetível, ids fixos, `on conflict do nothing`), só no perfil `dev`: admin, ana,
  org, editor e os 5 organizadores do protótipo, com contas bancárias e a equipe da Produtora. Testes:
  `MigrationConventionTest` (nome `V<n>__<modulo>_<assunto>`, versões sem buraco nem repetição), `DemoSeedTest`
  (banco vazio → última versão com seed, idempotência, só dev) e contagem de migrations calculada pelos arquivos.
  Ids: UUID v7 em todas as chaves e `bigint` só em logs, como mandam as NORMAS (o card pedia `bigint` para ids
  internos). V1–V13 mantêm o nome antigo (já aplicadas). As contas de demo só fazem login quando o realm do
  Keycloak tiver os mesmos ids (card de autenticação).

### RNF-04 · Contrato OpenAPI

[Card no Trello](https://trello.com/c/qXrlZsoF) · Etiquetas: Requisito não funcional, Fase 0 · Fundação

- **Repo:** `ticketeira-ms` (gera), `ticketeira-web` (consome).
- **O quê:** documentação e fonte dos tipos do front.
- **Como implementar:** springdoc-openapi; `/v1/openapi.json` publicado em dev/staging (fechado em produção); exemplos em
  cada endpoint; os códigos de erro do §5.2 das regras como `enum`; o CI do ms publica o arquivo como artefato e o CI do
  web compara (quebra de contrato falha o build — `openapi-diff`).
- **Critérios:** toda rota dos cards aparece no OpenAPI com exemplo de pedido, resposta e erros.
- **Depende de:** RNF-01.
- **Estado do back-end:** ✅ 16/12/2026. springdoc em `/v1/openapi.json` e Swagger UI em `/v1/docs`, abertos sem
  login só em `dev`/`staging` (404 em produção). Schema de erro `ApiProblem` (RFC 9457 + `code`, `fields`,
  `traceId`) com o catálogo `ErrorCode` do §5.2 como `enum`; respostas 400/401/403/404/409/422/429/500 com exemplo
  em toda rota; `OpenApiDocumentTest` falha o build se uma rota não tiver exemplo de pedido e de resposta. O CI
  publica `target/openapi.json` como artefato. Decisões: prefixo `/v1` (NORMAS ajustadas), regra de negócio = 422,
  erro em RFC 9457 com os códigos do REGRAS (chaves em inglês, não `codigo/mensagem/campos`). O critério «toda
  rota dos cards» passa a valer a cada card (ainda não há rotas). Fica para o front: comparar com `openapi-diff`
  no CI dele. A geração do erro em tempo de execução (`@RestControllerAdvice`, `traceId`) é o RNF-19.

### RNF-05 · Ambiente local com Docker Compose

[Card no Trello](https://trello.com/c/t7T0FGOt) · Etiquetas: Requisito não funcional, Fase 0 · Fundação

- **Repo:** `ticketeira-ms` (`infra/docker-compose.yml`).
- **O quê:** subir tudo com um comando.
- **Como implementar:** serviços PostgreSQL (5432), Keycloak (8081) com realm importado, Mailpit (8025, substitui a caixa
  de e-mails de teste do protótipo `/emails`), MinIO (9000) para arquivos, simulador do PSP (WireMock com os cenários:
  aprovado, recusado, Pix pago, webhook); API em 8080; apps web em 3000 (cliente), 3001 (organizador), 3002 (admin),
  3003 (checkin); `README` com contas de demonstração.
- **Critérios:** `docker compose up` + `pnpm dev` deixam a compra completa funcionando em máquina nova em menos de 15 min.
- **Depende de:** RNF-03, RNF-16.
- **Estado do back-end:** 🟡 16/12/2026. `compose.yaml` (na raiz, não em `infra/`): PostgreSQL 17 (5433), Keycloak
  26.6 com importação de realm ligada (8181), Mailpit (8026/1026), SeaweedFS com API S3 (8333; o MinIO deixou de
  publicar imagens) e WireMock simulando o Mercado Pago (8089: cartão aprovado/recusado, Pix pago, webhook para a
  `notification_url`); API em contêiner no perfil `app` (8081, `Dockerfile`). Portas desviadas da Via Media e
  configuráveis no `.env`. O realm do Keycloak chegou no RNF-16. Falta: a construção da imagem da API (não verificada:
  precisa das imagens `eclipse-temurin:25`), os apps web (3000–3003, o front ainda não existe) e, por isso, o
  critério da compra completa em máquina nova.

### RNF-06 · Monorepo do front

[Card no Trello](https://trello.com/c/SnCRdwNW) · Etiquetas: Requisito não funcional, Fase 0 · Fundação

- **Repo:** `ticketeira-web`.
- **O quê:** pnpm workspaces + Turborepo.
- **Como implementar:** `apps/cliente`, `apps/organizador`, `apps/admin`, `apps/checkin`; `packages/ui`, `mapa-lugares`,
  `api`, `auth`, `utils`, `config` (eslint, tsconfig, tailwind); TypeScript estrito; Vitest; Playwright em `e2e/`;
  cache remoto do Turbo no CI; versões de dependências alinhadas (syncpack).
- **Critérios:** `pnpm turbo build --filter=...[origin/main]` só constrói o que mudou.
- **Depende de:** —.
- **Estado (front):** ✅ 16/12/2026. Repositório `/home/kau-ferreira/Codagis/ticket-show-web` (não `ticketeira-web`):
  pnpm 12 + Turborepo 2; `apps/cliente` (Next.js 16, 3000), `organizador` e `admin` (Vite 8 + React Router, 3001 e
  3002), `checkin` (Vite, 3003); `packages/ui`, `mapa-lugares`, `api`, `auth`, `utils`, `config` (ESLint estrito,
  tsconfig estrito, tokens Tailwind do protótipo); Vitest; Playwright em `e2e/`; syncpack; CI com filtro por
  mudança e cache remoto do Turbo (`TURBO_TOKEN`/`TURBO_TEAM`). Apps e pacotes são esqueletos: o conteúdo é dos
  RNF-07 a RNF-15. TypeScript 6.0 (o 7 ainda não é suportado pelo typescript-eslint).

### RNF-11 · Pacote `ui`

[Card no Trello](https://trello.com/c/1GrRWGH1) · Etiquetas: Requisito não funcional, Fase 0 · Fundação

- **Repo:** `ticketeira-web/packages/ui`.
- **O quê:** design system comum.
- **Como implementar:** React + Tailwind (tokens de cor, tipografia e espaçamento do protótipo); componentes: Button,
  Input, Select, Seg, Switch, Modal, Drawer, Toast, Tag, Tabs, Pager, SearchBox (lupa, busca só no clique/Enter), KPI,
  EmptyState, Skeleton, EventCard, EventSections, VenueForm, PlanViewer, gráficos simples; Storybook; testes de
  acessibilidade (axe) em cada componente; exporta CSS para o tema do Keycloak.
- **Critérios:** todos os componentes navegáveis por teclado; contraste AA.
- **Depende de:** RNF-06.
- **Estado (front):** 🟡 17/12/2026, em `ticket-show-web/packages/ui`. Cada componente é uma pasta com `index.tsx`
  (HTML), `container.ts` (lógica) e `style.css` (CSS), regra conferida por `pnpm estrutura`. Feito: os 22 componentes pedidos (Button, Input
  e Textarea, Select, Seg, Switch, Modal, Drawer, Toast, Tag, Tabs, Pager, SearchBox, Kpi, EmptyState, Skeleton,
  EventCard, EventSections, VenueForm, PlanViewer e os gráficos Bars e ProgressBar), Tailwind 4 com os tokens do
  protótipo, Storybook 11 com o addon de acessibilidade, axe em todas as stories (Vitest + jsdom), testes de teclado
  (Modal/Drawer prendem e devolvem o foco, Tabs com setas/Home/End), teste de contraste AA dos tokens e
  `@ticketshow/ui/keycloak.css`. Ajustes ao protótipo para cumprir o AA: verde de sucesso `#1E7F4F`→`#1D7A4C`, azul
  do Pager escuro `#4F6BFF`→`#4A66FA` e borda dos campos `#CFCFD8`→`#8A8A96`. Falta: o contraste é verificado só
  nos tokens (o axe no jsdom não mede cor; no navegador, ver a aba Accessibility do Storybook) e o `keycloak.css` já é
  carregado pelo tema do RNF-16 (contraste da tela de login não medido). Os componentes só desenham: VenueForm e PlanViewer recebem dados e
  callbacks, a ligação à API é do RNF-13.

### RNF-13 · Pacote `api`

[Card no Trello](https://trello.com/c/W1WBNL4a) · Etiquetas: Requisito não funcional, Fase 0 · Fundação

- **Repo:** `ticketeira-web/packages/api`.
- **O quê:** cliente HTTP tipado gerado do OpenAPI.
- **Como implementar:** `openapi-typescript` + `openapi-fetch`; hooks TanStack Query por recurso; injeta token (`auth`),
  `Idempotency-Key` nas rotas de dinheiro, `X-Request-Id`; converte erros no tipo `ErroApi` (RNF-19); retry só em GET e 502/503/504.
- **Critérios:** mudar um campo no OpenAPI quebra a compilação de quem o usa.
- **Depende de:** RNF-04, RNF-06.
- **Estado (front):** 🟡 17/12/2026, em `ticket-show-web/packages/api`. Feito: tipos gerados do OpenAPI com
  `openapi-typescript` (contrato e tipos versionados, `test` falha se estiverem fora de sincronia), cliente
  `openapi-fetch` com token (via `obterToken`, a ligar no RNF-14), `X-Request-Id`, `Idempotency-Key` nas rotas de
  dinheiro do REGRAS §5.2, repetição só de GET em 502/503/504, `ErroApi` com `porCampo` e `criarQueryClient` (TanStack
  Query). Critério provado: mudar campo ou código do contrato quebra a compilação. Falta: os hooks por recurso, porque o
  OpenAPI ainda não tem nenhuma rota (entram com cada card de endpoint, em `src/recursos/`).

### RNF-14 · Pacote `auth`

[Card no Trello](https://trello.com/c/CMAoREnN) · Etiquetas: Requisito não funcional, Fase 0 · Fundação

- **Repo:** `ticketeira-web/packages/auth`.
- **O quê:** login com Keycloak (OIDC, Authorization Code + PKCE).
- **Como implementar:** `oidc-client-ts`; tokens em memória nas SPAs com refresh silencioso; no `cliente`, troca de código
  no servidor e cookie httpOnly; `useSession`, `RequireRole`, `RequireArea`; logout global; redirecionamento seguro com
  lista de domínios.
- **Critérios:** recarregar a página mantém a sessão; token nunca vai para `localStorage`.
- **Depende de:** RNF-16.
- **Estado (front):** 🟡 19/12/2026, em `ticket-show-web/packages/auth`. `oidc-client-ts` 3.5.0 nas SPAs
  (`organizador`, `admin`): tokens em memória (`InMemoryWebStorage`), renovação automática, recarregar recupera a
  sessão por login silencioso (`prompt=none`). No `cliente`: troca do código no servidor (rotas `/auth/entrar`,
  `/auth/callback`, `/auth/sessao`, `POST /auth/sair`) e sessão em cookie httpOnly cifrado (AES-GCM, em pedaços).
  `AuthProvider`, `useSession`, `RequireRole`, `RequireArea`; logout global pelo `end_session`; `returnTo` validado
  contra a lista de domínios. Os 3 apps já usam o pacote (organizador exige `organizador`, admin exige `admin`).
  Verificado: 46 testes (Keycloak simulado) e, contra um Keycloak 26.6 real com o realm do RNF-16, o fluxo do
  `cliente` (login, recarregar com o servidor reiniciado, logout global, TOTP do organizador, `returnTo` externo
  descartado) e o login silencioso que as SPAs usam. Falta: o recarregar das SPAs num navegador de verdade
  (Playwright sem navegadores instalados), as áreas reais (`carregarAreas` espera o `GET /me` do T-01.01) e o
  app `checkin` (login do staff, fora do card).

### RNF-15 · Pacote `utils`

[Card no Trello](https://trello.com/c/biAgSAdb) · Etiquetas: Requisito não funcional, Fase 0 · Fundação

- **Repo:** `ticketeira-web/packages/utils`.
- **O quê:** funções comuns sem React.
- **Como implementar:** dinheiro (centavos ↔ "R$ 1.234,56"), datas com fuso do evento (`date-fns-tz`), CPF/CNPJ/telefone
  (validar e mascarar), slug, normalizar texto sem acento, schemas Zod compartilhados (titular, comprador, cupom).
- **Critérios:** 100% de cobertura de testes.
- **Depende de:** RNF-06.
- **Estado (front):** ✅ 19/12/2026, em `ticket-show-web/packages/utils` (`date-fns` 4.4.0, `date-fns-tz` 3.2.0,
  `zod` 4.6.7). Dinheiro (centavos ↔ «R$ 1.234,56»), datas no fuso do evento (exibição e campo `datetime-local`),
  CPF/CNPJ/telefone (validar, máscara ao digitar, CPF oculto), `normalizarTexto`, `gerarSlug` e schemas Zod de
  comprador, titular e cupom com os limites das colunas e os valores do banco. 116 testes, cobertura de 100%
  (linhas, ramos, funções) exigida pelo `pnpm test`. Observações: o CNPJ alfanumérico (Receita, desde julho de
  2026) não é aceito, como no banco (`^[0-9]{14}$`); no seed da API, o CPF `37155241006` e os 4 CNPJs dos
  organizadores têm dígito verificador inválido.

### RNF-16 · Keycloak

[Card no Trello](https://trello.com/c/SKslzLrm) · Etiquetas: Requisito não funcional, Fase 0 · Fundação, Pergunta

- **Repo:** `ticketeira-ms/infra/keycloak`.
- **O quê:** provedor de identidade em `auth.ingressos.com`.
- **Como implementar:** realm `ticketeira`; clientes públicos com PKCE: `ticketeira-cliente`, `ticketeira-organizador`,
  `ticketeira-admin`, `ticketeira-app-cliente`, `ticketeira-app-organizador`; cliente confidencial `ticketeira-ms` (Admin
  API); papéis de realm `participante`, `organizador`, `admin`; tokens de acesso de 5 min, refresh 30 min (admin: 8 h de
  sessão máxima); 2FA TOTP obrigatório para `organizador` e `admin` ❓ P17; Google/Apple ❓ P16; política de senha; brute
  force; tema próprio; realm exportado e versionado; banco próprio no PostgreSQL.
- **Critérios:** realm sobe idêntico em dev, staging e produção a partir do arquivo versionado.
- **Depende de:** RNF-05.
- **Estado do back-end:** 🟡 17/12/2026. Realm `ticket-show` (não `ticketeira`) versionado em
  `infra/keycloak/import/ticket-show-realm.json`, importado pelo compose com banco PostgreSQL próprio
  (`ticket-show-keycloak-db`): clientes públicos PKCE `ticket-show-{cliente,organizador,admin,app-cliente,app-organizador}`,
  confidencial `ticket-show-ms` (service account para a Admin API, segredo por variável), papéis `participante`
  (padrão), `organizador`, `admin`; token 5 min, refresh 30 min, admin 8 h; senha 8+ e diferente do e-mail;
  5 falhas → 15 min; TOTP obrigatório para organizador e admin (P17, padrão a); tema `ticket-show` com o CSS do
  `packages/ui`; contas de demonstração (só dev) com os ids do seed. Verificado num Keycloak 26.6 de teste: login
  com PKCE, refresh, 2FA (configurar, código errado recusado, certo aceito), bloqueio, política de senha, segredo e
  reinício sem reimportar. Falta: Google/Apple (P16 sem resposta, precisa das credenciais), aceite dos termos e
  CPF no cadastro (T-01.01) e o ambiente de staging/produção, que ainda não existe.

### RNF-17 · Autorização por papel, área e organizador

[Card no Trello](https://trello.com/c/MUHBlrEI) · Etiquetas: Requisito não funcional, Fase 0 · Fundação

- **Repo:** `ticketeira-ms`.
- **O quê:** quem pode o quê (§3 das regras).
- **Como implementar:** Spring Security resource server; `@PreAuthorize("@acesso.area('financeiro')")` resolve organizador
  e papel do membro no banco (cache 30 s, invalidado na mudança); todo repositório de dados do organizador filtra por
  `organizador_id` do contexto (teste que garante que nenhuma consulta esquece o filtro); recurso de outro → 404; staff com
  token próprio (filtro separado em `/checkin/*`).
- **Critérios:** teste automatizado para cada rota `/org/*` com papel sem a área → 403 e organizador errado → 404.
- **Depende de:** RNF-16.
- **Estado do back-end:** ✅ 19/12/2026. Resource server JWT (RS256, `iss`, `aud` `ticket-show-ms`, `azp`, `typ`,
  `sub`), papéis e estado da conta lidos do banco por `external_subject` (conta encerrada → 401). Bean `acesso` com
  `@PreAuthorize("@acesso.area('...')")` pela matriz §3.1 (dono ou membro `ACTIVE`), cache de 30 s invalidado pelo
  evento `OrganizerMembershipChanged`; 403 `AUTH_SEM_PERMISSAO` / `EQUIPE_PAPEL_SEM_ACESSO`; 404
  `RECURSO_NAO_ENCONTRADO` para recurso de outro organizador. Cadeia própria em `/v1/checkin/**` com o token do
  aparelho (SHA-256), 403 `STAFF_PAUSADO` / `STAFF_AGUARDANDO`. Build barra rota `/v1/org/**` sem área
  (`OrganizerRoutesGuardTest`) e SQL de tabela com `organizer_id` sem `:organizerId` (`OrganizerScopeTest`,
  exceção com `@CrossOrganizerQuery`). Ainda não há rotas `/org/*`: o teste de 403/404 de cada uma entra com o card
  dela, usando o `SecurityTestSupport`. Fica para os cards da equipe e do staff: publicar o
  `OrganizerMembershipChanged`, manter o papel `organizador` do Keycloak em dia com o banco (é ele que liga o 2FA)
  e atualizar `checkin_staff_token.last_used_at`.

### RNF-19 · Contrato de erros e cliente HTTP

[Card no Trello](https://trello.com/c/LOerqJW3) · Etiquetas: Requisito não funcional, Fase 0 · Fundação

- **Repo:** `ticketeira-ms` e `ticketeira-web/packages/api`.
- **O quê:** erros previsíveis (§5.2 das regras).
- **Como implementar:** `@RestControllerAdvice` que gera `{ codigo, mensagem, status, campos, traceId }` (RFC 9457 como base);
  mensagens em pt-BR prontas para o usuário; catálogo de códigos num `enum` publicado no OpenAPI; 500 nunca expõe detalhes;
  no front, `ErroApi` com `porCampo(nome)` para formulários.
- **Critérios:** toda resposta de erro tem `traceId` que acha o log.
- **Depende de:** RNF-01, RNF-13.
- **Estado do back-end:** ✅ 20/12/2026. `ApiExceptionHandler` (estende o `ResponseEntityExceptionHandler`) e
  `ApiErrorController` (no lugar do `/error` do Spring): toda falha sai como `ApiProblem` RFC 9457 com `code`,
  `detail` em pt-BR, `fields` com todos os erros de validação e `traceId`. O `RequestIdFilter` devolve o
  `X-Request-Id` em toda resposta e grava o `traceId` em toda linha de log. 500 com mensagem genérica, detalhes só
  no log. Exceções das normas em `commons/exception`: `DomainGuard`, `DomainRuleViolationException` (422),
  `ResourceConflictException` (409), `ResourceNotFoundException` (404). Códigos novos no catálogo:
  `REGRA_NEGOCIO` (422, regra sem código próprio) e `REQUISICAO_INVALIDA` (JSON malformado, 405, 415). O corpo
  segue as NORMAS §11 e o schema já gerado no front (`code`/`detail`/`fields`), não os nomes em português do
  exemplo da §5.2 (`codigo`/`mensagem`/`campos`). Front: `ErroApi.porCampo` já existia (RNF-13); tipos
  regenerados com os dois códigos novos.

### RNF-26 · Jobs agendados com lock

[Card no Trello](https://trello.com/c/qz5e9tMk) · Etiquetas: Requisito não funcional, Fase 0 · Fundação

- **Repo:** `ticketeira-ms`.
- **O quê:** base dos PA.
- **Como implementar:** `@Scheduled` + ShedLock (tabela no PostgreSQL) para rodar uma vez mesmo com várias instâncias;
  tarefas longas em lotes com cursor; outbox de eventos (Spring Modulith event publication registry) para consumidores
  assíncronos com retry; painel simples de jobs no admin (última execução, erro) e métricas (RNF-32).
- **Critérios:** com 2 instâncias, cada job roda uma vez por ciclo.
- **Depende de:** RNF-01.
- **Estado do back-end:** 🟡 20/12/2026. `@Scheduled` + ShedLock 7.12 (`shedlock-spring` e
  `shedlock-provider-jdbc-template`) na tabela `shedlock` da V11, testado com duas instâncias concorrentes: o job
  roda uma vez por ciclo. `ScheduledJobService.run`/`runInBatches` (lotes com cursor) gravam cada execução em
  `scheduled_job_run`; `GET /v1/admin/jobs` (equipe da plataforma) mostra a última execução, duração, itens, erro
  e último sucesso. Horários do lock em UTC com o relógio da instância (o `usingDbTime` do ShedLock erra pelo fuso
  com a coluna `timestamptz`). Falta: outbox de eventos com retry (o card fala no registro do Spring Modulith, que
  as NORMAS não usam; o `email_outbox` da V11 já cobre os e-mails), métricas (RNF-32) e a tela do painel no admin.

### RNF-27 · Auditoria

[Card no Trello](https://trello.com/c/ZmLw15gy) · Etiquetas: Requisito não funcional, Fase 0 · Fundação

- **Repo:** `ticketeira-ms`.
- **O quê:** registro de quem fez o quê nas ações sensíveis (§5.6 das regras).
- **Como implementar:** tabela `auditoria (id, quando, quem, papel, organizador_id, acao, alvo_tipo, alvo_id, antes jsonb,
  depois jsonb, ip, traceId)` só de inserção (sem UPDATE/DELETE para o usuário da aplicação); anotação `@Auditar` nos
  serviços; inclui leitura de dados sensíveis (documentos, CPF completo em exportação); retenção 5 anos.
- **Critérios:** decisão de moderação, reembolso, troca de conta bancária, mudança de papel e exportação aparecem na auditoria.
- **Depende de:** RNF-01.
- **Estado do back-end:** 🟡 24/12/2026. Infraestrutura pronta: `AuditService.record` (na transação da ação,
  obrigatória) e `recordAccess` (leitura sensível, transação própria) gravam em `audit_event` quem agiu, papel,
  organizador, IP, traceId e antes → depois em JSON; catálogo `AuditAction`/`AuditTargetType` garantido pelo banco
  (V14); `AuditingTransactionManager` atribui o `audit_change_log` a quem agiu e à requisição. No lugar da anotação
  `@Auditar`, chamada explícita (o antes → depois só o service conhece). Falta: cada card de ação sensível chamar o
  `AuditService` (os critérios só fecham com eles), a tela de consulta e a limpeza após 5 anos.

### RNF-29 · Ambientes e configuração

[Card no Trello](https://trello.com/c/Vh7MF6je) · Etiquetas: Requisito não funcional, Fase 0 · Fundação

- **Repo:** todos.
- **O quê:** `local`, `staging` e `producao` separados.
- **Como implementar:** configuração por variáveis de ambiente (12-factor); segredos em arquivo `.env` cifrado com SOPS/age
  ou cofre (nunca no Git); staging com PSP sandbox, e-mail para Mailpit/lista permitida e dados fictícios; produção sem
  rotas de sandbox (`/sandbox/*` desligado por flag); domínios de staging `*.staging.ingressos.com`.
- **Critérios:** varredura de segredos (gitleaks) no CI sem achados.
- **Depende de:** —.
- **Estado do back-end:** 🟡 24/12/2026. Perfis `dev` (local), `staging` e `prod` (ADR-0006): staging e prod só com
  variáveis de ambiente (sem padrão local, a API não sobe sem elas) e atrás de proxy (`X-Forwarded-*`); `prod`
  vence o `dev` ligado junto (sem seed, OpenAPI nem sandbox); `ticket-show.environment` com `@SandboxOnly` para as
  rotas `/v1/sandbox/**` e recusa de sandbox em produção; job `secrets` (gitleaks) no CI. Falta: escolher o cofre
  de segredos de staging/produção (proposto: o da hospedagem), PSP sandbox e e-mail restrito em staging (cards de
  pagamento e RNF-22), CORS dos domínios `*.staging.ingressos.com` e confirmar o gitleaks sem achados no primeiro
  run do CI.

### RNF-32 · Observabilidade

[Card no Trello](https://trello.com/c/wmU29Qao) · Etiquetas: Requisito não funcional, Fase 0 · Fundação

- **Repo:** todos.
- **O quê:** saber o que está acontecendo e ser avisado.
- **Como implementar:** logs JSON com `traceId`, usuário (id), pedido; métricas Micrometer/Prometheus (vendas por minuto,
  erros por código, latência p95, filas de e-mail, jobs, webhooks); traces OpenTelemetry; Grafana + Loki (ou serviço
  gerenciado); Sentry no front e no back; alertas: 5xx > 1%, webhook sem eventos, job falhando, disco > 80%, certificado
  vencendo; status page simples.
- **Critérios:** um erro na compra é achado pelo `traceId` mostrado ao usuário em menos de 1 min.
- **Depende de:** RNF-30.
- **Estado do back-end:** 🟡 26/12/2026. Logs: toda linha da requisição com `traceId` e `userId`/`staffId`
  (`LogContextInterceptor`); JSON (Logstash, nativo do Boot) em staging e produção. Métricas (Actuator + Micrometer
  Prometheus): `GET /actuator/health` público só com o status; `GET /actuator/prometheus` só com o token do coletor
  (`METRICS_SCRAPE_TOKEN`); latência p95 por rota (histograma do `http.server.requests`), erros por código
  (`ticketshow.api.errors`), execuções dos jobs (`ticketshow.jobs.runs`), disco; alertas de 5xx, job e disco
  descritos no README. Falta: vendas por minuto, filas de e-mail e webhooks (módulos `order`, `notification` e
  `payment` ainda sem código); OpenTelemetry, Sentry, Grafana/Loki, alertas de webhook e certificado e status page
  (RNF-30); id do pedido no MDC com o módulo `order`.

### RNF-36 · Acessibilidade e responsividade

[Card no Trello](https://trello.com/c/5abQZviq) · Etiquetas: Requisito não funcional, Fase 0 · Fundação

- **Repo:** `ticketeira-web`.
- **O quê:** todos conseguem comprar e trabalhar.
- **Como implementar:** WCAG 2.2 AA; navegação por teclado; foco visível; `aria-live` para contadores e resultados;
  textos alternativos; contraste; `prefers-reduced-motion`; mapa de lugares com alternativa em lista ("Escolher por lista");
  layouts para 360 px, 768 px e ≥ 1280 px; testes axe automáticos no Playwright.
- **Critérios:** compra completa só com teclado e com leitor de tela (NVDA) sem bloqueio.
- **Depende de:** RNF-11.
- **Estado do front-end:** 🟡 26/12/2026. Feito no `ticket-show-web` (branch `FEAT_ACESSIBILIDADE_RESPONSIVIDADE_TESTES_AXE`):
  base global com foco visível (token `accent`) e `prefers-reduced-motion`; `SkipLink` e `LiveRegion` no `ui` (com
  stories, axe e testes de teclado); `testarAcessibilidade()` no Playwright (axe WCAG 2.2 AA, 360/768/1280 px, sem
  rolagem horizontal, foco no primeiro Tab, movimento reduzido) ligado nos quatro apps; regras nas NORMAS §5, §6 e
  §9. Falta: «Escolher por lista» no mapa (RNF-12, pacote ainda vazio); `SkipLink` e `main#conteudo` nos layouts
  (RNF-07 a RNF-10); critério «compra completa só com teclado e NVDA», que só pode ser verificado quando o checkout
  existir (teste manual com NVDA + e2e da compra).

## Fase 1 · Identidade e organizador

### RNF-08 · App `organizador`

[Card no Trello](https://trello.com/c/E2KIuqUU) · Etiquetas: Requisito não funcional, Fase 1 · Identidade e organizador

- **Repo:** `ticketeira-web/apps/organizador`.
- **O quê:** SPA Vite + React em `produtor.ingressos.com`.
- **Como implementar:** React Router; TanStack Query; guarda de rota por área (resposta de `GET /org/contexto`); layout com
  menu (Visão geral, Eventos, Participantes, Cupons, Locais, Check-in, Financeiro, Configurações); build estático servido
  pelo proxy com fallback para `index.html`.
- **Critérios:** um "Somente check-in" só vê Check-in no menu e é redirecionado nas outras rotas.
- **Depende de:** RNF-06, RNF-11, RNF-13, RNF-14.
- **Estado do front-end:** 🟡 27/12/2026. Feito no `ticket-show-web` (branch `FEAT_APP_ORGANIZADOR_MENU_AREAS`):
  React Router com layout (`SkipLink`, `main#conteudo`, menu com as 8 áreas na ordem do card, nome do usuário e
  Sair); TanStack Query (`QueryClientProvider`, contexto em cache na chave `['org','contexto']`); guarda por área com
  o `RequireArea` do `auth` nas rotas `/`, `/eventos`, `/participantes`, `/cupons`, `/locais`, `/checkin`,
  `/financeiro`, `/configuracoes`: área fora do papel redireciona para a primeira área permitida (o «Somente
  check-in» cai em `/checkin`), rota desconhecida volta para `/`; áreas vindas de `GET /v1/org/contexto`
  (403 `AUTH_SEM_PERMISSAO` = sem áreas). Telas de cada área são provisórias («Em construção»). Falta:
  `GET /v1/org/contexto` no back-end (T-05.01 Back) e no contrato gerado do `@ticketshow/api` (o tipo está, por ora,
  em `apps/organizador/src/contexto.ts`); proxy de produção com fallback para `index.html` (documentado no README,
  sem proxy no repositório); e2e com login (o Playwright ainda não entra no Keycloak).

### RNF-09 · App `admin`

[Card no Trello](https://trello.com/c/OXrGlWIl) · Etiquetas: Requisito não funcional, Fase 1 · Identidade e organizador, Pergunta

- **Repo:** `ticketeira-web/apps/admin`.
- **O quê:** SPA Vite + React em `admin.ingressos.com`.
- **Como implementar:** mesma base do organizador; acesso só com papel `admin` e 2FA; restrição por IP/VPN opcional no
  proxy ❓ P18; sem indexação (`noindex`, `robots.txt` bloqueando).
- **Critérios:** usuário sem papel `admin` vê "Acesso restrito" e nenhuma chamada `/admin/*` é feita.
- **Depende de:** RNF-06, RNF-11, RNF-13, RNF-14.
- **Estado do front-end:** ✅ 29/12/2026. `apps/admin` na base do organizador (React Router + TanStack Query + cliente da
  API), com o layout extraído para o `PanelLayout` do `ui` (o organizador também passou a usá-lo). Só o papel
  `admin` entra; os outros veem «Acesso restrito» e nenhuma chamada à API sai (teste). 2FA garantido pelo
  Keycloak (`admin` herda `segundo-fator`, P17). Menu do protótipo, todos veem tudo (P18, padrão até a fase 9).
  `noindex` no `index.html` e `robots.txt` com `Disallow: /`. Fora do front: `X-Robots-Tag` e restrição por IP/VPN
  no proxy de produção.

### T-01.01 · Back-end · Entrar, cadastro e recuperação de senha

[Card no Trello](https://trello.com/c/FxBiykNh) · Etiquetas: Fase 1 · Identidade e organizador, Back-end, Prioridade P1, Pergunta

O front-end está no card `T-01.01 · Front-end · Entrar, cadastro e recuperação de senha`.

**Como** visitante ou usuário, **quero** criar conta, entrar e recuperar a senha **para** usar a plataforma com segurança.
**Origem:** US-01.01, US-01.02, US-01.03.

- **Quem usa:** Visitante, participante, organizador, admin
  - **Rota / app:** Keycloak (`auth.ingressos.com`) + todas as apps
  - **Prioridade:** P1
  - **Depende de:** RNF-05, RNF-14, RNF-16, RNF-22

**Contrato da API**

- **Método e rota:** `GET /me`
  - **Quem pode:** qualquer logado
  - **Resposta:** `{ id, nome, email, papeis[], cpf?, telefone?, generos[], marketing, organizador?: { id, nome, status, papel, areas[] } }`
  - **Erros:** 401 `AUTH_NAO_AUTENTICADO`
- **Método e rota:** `POST /internal/keycloak/eventos`
  - **Quem pode:** Keycloak (SPI, rede interna, segredo)
  - **Pedido:** `{ tipo: REGISTER|LOGIN|UPDATE_EMAIL, userId, email, nome, atributos }`
  - **Resposta:** 204
  - **Erros:** 401

Login, cadastro, recuperação, bloqueio por tentativas, 2FA e Google/Apple são do Keycloak (não há endpoint próprio).

**Regras de negócio**
- No primeiro `GET /me` de um usuário novo (ou no evento `REGISTER`), cria o perfil local (`identidade.usuario`) com
  `keycloak_id`, papel `participante`, e:
  - vincula pedidos sem conta com o mesmo e-mail (`pedido.usuario_id IS NULL AND lower(email_comprador) = email`);
  - cria lead "Cadastro sem compra" com o consentimento `marketing` (evento interno para o módulo `lead`);
  - envia "Sua conta foi criada" (outbox).
- Campos do cadastro no Keycloak: nome, sobrenome, e-mail, senha (política: 8+, não igual ao e-mail), aceite dos termos
  (atributo obrigatório com versão e data), CPF opcional (validador custom), marketing (atributo).
- Brute force: 5 falhas → bloqueio de 15 min. Recuperação: link 1 h, uso único, resposta igual exista ou não.
- 2FA (TOTP) obrigatório para papéis `organizador` e `admin` (required action) ❓ P17.
- Google/Apple só no cliente `ticketeira-cliente` ❓ P16; conta social com e-mail já existente é ligada após confirmação.

**Dados / migrations**
- `V1__identidade.sql`: `usuario (id uuid, keycloak_id unique, nome, email unique, cpf, telefone, generos jsonb, marketing bool, termos_versao, termos_aceitos_em, provedor, criado_em, encerrado_em)`.
- Realm `ticketeira` exportado em `infra/keycloak/realm-ticketeira.json` (clientes, papéis, fluxos, política de senha, tema).

**Eventos disparados:** `UsuarioCriado { usuarioId, email, marketing }` (consumido por `lead` e `pedido`).

**Como implementar**
1. Configurar o realm (RNF-16): clientes por app, papéis de realm, required action de TOTP para organizador/admin.
2. Tema `ticketeira` (login, cadastro, recuperação, e-mails do Keycloak) com a identidade do `packages/ui`.
3. Spring Security como resource server (JWT do Keycloak), conversor de papéis.
4. `GET /me` com criação preguiçosa do perfil (idempotente por `keycloak_id`), dentro de transação.
5. Listener de eventos do Keycloak (SPI de event listener ou consumo da Admin Events API) para `REGISTER`.
6. Testes: usuário novo cria perfil uma vez; pedidos anteriores vinculados; sem token → 401.

**Critérios de aceitação**
- **Dado** um token válido de usuário novo **Quando** chama `GET /me` duas vezes **Então** só um perfil é criado e as duas respostas são iguais.
- **Dado** pedidos feitos com `ana@demo.com` sem conta **Quando** Ana cria a conta **Então** `GET /me/ingressos` traz esses ingressos.
- **Dado** um token expirado **Quando** chama `GET /me` **Então** recebe 401 `AUTH_NAO_AUTENTICADO`.
- **Dado** um usuário `organizador` sem TOTP **Quando** faz login **Então** o Keycloak exige configurar o TOTP antes de emitir o token.

❓ P16 (login social), P17 (2FA).

### T-01.01 · Front-end · Entrar, cadastro e recuperação de senha

[Card no Trello](https://trello.com/c/EDtH3Usg) · Etiquetas: Fase 1 · Identidade e organizador, Prioridade P1, Front-end

Depende do card `T-01.01 · Back-end · Entrar, cadastro e recuperação de senha` (o contrato vem de lá).

- **Rotas:** `cliente` `/entrar` (redireciona para o Keycloak com `kc_action` conforme a aba), `/auth/callback`;
  idem em `organizador`, `admin`; páginas do Keycloak em `auth.ingressos.com` (tema).
- **Quem usa:** todos.
- **Telas do tema:** Entrar (e-mail, senha com mostrar/ocultar, "Manter conectado", "Esqueci minha senha", Google, Apple);
  Criar conta (nome completo, e-mail, senha com dica "Mínimo 8 caracteres", CPF opcional, "Li e aceito os termos de uso e
  a política de privacidade" obrigatório, "Quero receber novidades por e-mail"); "Já tenho conta"; Recuperar senha;
  Nova senha; Configurar TOTP; atalho "É organizador? Quero vender ingressos" (leva ao T-01.02).
- **Pacotes:** `auth` (login PKCE, callback, refresh, logout, `useSession`, `RequireRole`), `ui` (tema visual exportado
  como CSS para o Keycloak).
- **Estados:** redirecionando ("Entrando…"); erro do callback ("Não foi possível entrar. Tente de novo."); sessão expirada
  → volta ao login guardando a página atual (`returnTo`).
- **Destino após login:** participante → `/busca`; organizador → `produtor.ingressos.com/`; admin → `admin.ingressos.com/`;
  com `returnTo` válido (mesmo domínio), volta para ele.
- **Textos:** mensagens do Keycloak traduzidas (pt-BR): "E-mail ou senha incorretos.", "Informe nome e sobrenome.",
  "Já existe uma conta com este e-mail. Entre ou recupere a senha.", "Este link expirou. Peça um novo."
- **Celular/computador:** formulário em coluna única, botões de 44 px; no computador, painel lateral com a marca.

**Como implementar**
1. Tema Keycloak (FreeMarker + CSS do `ui`), mensagens `messages_pt_BR.properties`.
2. `packages/auth`: cliente OIDC (oidc-client-ts ou keycloak-js) com PKCE, guarda tokens em memória + refresh silencioso;
   no `cliente` (Next.js), sessão no servidor com cookie httpOnly (BFF leve) para SSR das páginas logadas.
3. `/entrar` lê `?tipo=organizador` e `?returnTo=`; valida `returnTo` contra lista de domínios.
4. Botão "Sair" chama logout do Keycloak (end_session) e limpa a sessão local.

**Critérios de aceitação**
- **Dado** um participante **Quando** entra pelo `/entrar` **Então** volta logado para `/busca`.
- **Dado** que estava no checkout e a sessão expirou **Quando** entro de novo **Então** volto ao checkout.
- **Dado** `returnTo=https://site-malicioso.com` **Quando** entro **Então** sou levado para a página inicial.
- **Dado** o celular **Quando** abro o login **Então** todos os campos cabem sem rolagem horizontal.

### T-01.02 · Back-end · Cadastro de organizador

[Card no Trello](https://trello.com/c/yk15Q33x) · Etiquetas: Fase 1 · Identidade e organizador, Prioridade P1, Back-end

O front-end está no card `T-01.02 · Front-end · Cadastro de organizador`.

**Como** produtor, **quero** criar minha conta de organizador **para** vender ingressos.
**Origem:** US-01.04.

- **Quem usa:** Usuário logado sem organizador
  - **Rota / app:** `organizador` `/cadastro`
  - **Prioridade:** P1
  - **Depende de:** T-01.01, RNF-17

**Contrato da API**

- **Método e rota:** `POST /organizadores`
  - **Quem pode:** logado sem organizador nem vínculo de equipe
  - **Pedido:** `{ nome (1–120), tipoDocumento: CPF|CNPJ, documento }`
  - **Resposta:** 201 `{ id, status: "PENDENTE", documentos: [{ id, tipo, nome, status }] }`
  - **Erros:** 400 `VALIDACAO` ("CPF inválido.", "CNPJ precisa ter 14 dígitos."); 409 `ORGANIZADOR_JA_EXISTE` (usuário já tem); 409 `DOCUMENTO_DUPLICADO`

**Regras de negócio**
- Valida CPF/CNPJ com dígitos verificadores; documento único entre organizadores.
- Cria `organizador` Pendente (dono = usuário), a lista de documentos (§6.3 das regras) e adiciona o papel de realm
  `organizador` no Keycloak (Admin API) — o próximo token já traz o papel.
- Com CPF, guarda também como `cpf` do usuário. E-mail "Bem-vindo! Falta enviar seus documentos".
- Usuário que é membro de equipe de outro organizador não pode criar organizador com o mesmo e-mail ❓ (regra do protótipo: um e-mail, uma conta de organizador).

**Dados / migrations:** `V2__organizador.sql`: `organizador (id, dono_usuario_id unique, nome, tipo_documento, documento unique, razao_social, responsavel, responsavel_cpf, telefone, endereco, status, motivo_status, preferencias jsonb, criado_em)`; `documento_kyc (id, organizador_id, tipo, nome, status, motivo, arquivo_id, enviado_em)`.

**Eventos disparados:** `OrganizadorCriado` (lead de organizador vira "Convertido" se existir).

**Como implementar**
1. Validadores `Cpf`/`Cnpj` em `utils` do back.
2. Serviço `CadastroOrganizador` transacional; chamada ao Keycloak Admin API depois do commit (com retry; se falhar, job reconcilia).
3. Seed da lista de documentos por tipo.
4. Testes: CPF inválido, duplicado, sucesso com papel atribuído.

**Critérios de aceitação**
- **Dado** CNPJ válido e novo **Quando** envio **Então** recebo 201 com 6 documentos "faltando" e o token renovado tem o papel `organizador`.
- **Dado** um usuário que já é organizador **Quando** envio de novo **Então** recebo 409 `ORGANIZADOR_JA_EXISTE`.
- **Dado** um CPF com dígito errado **Quando** envio **Então** recebo 400 com `campos.documento = "CPF inválido."`.

### T-01.02 · Front-end · Cadastro de organizador

[Card no Trello](https://trello.com/c/yxMjLT5O) · Etiquetas: Fase 1 · Identidade e organizador, Prioridade P1, Front-end

Depende do card `T-01.02 · Back-end · Cadastro de organizador` (o contrato vem de lá).

- **Rota:** `organizador` `/cadastro` (aberta para logado sem organizador; quem não tem conta passa antes pelo cadastro do Keycloak com `returnTo=/cadastro`).
- **Campos:** tipo de documento (seg CPF/CNPJ), documento com máscara, nome da produtora ("Nome da produtora ou como você assina os eventos").
- **Pacotes:** `ui`, `api`, `auth`, `utils` (máscaras e validação de CPF/CNPJ).
- **Estados:** enviando; erro de campo; sucesso → renova o token (`auth.refresh()`) e vai para `/configuracoes?aba=verificacao` com aviso "Conta criada. Agora envie seus documentos."
- **Celular/computador:** formulário único, 1 coluna.

**Como implementar:** formulário com validação local igual à API; após 201, `refresh` do token; redireciona.

**Critérios de aceitação**
- **Dado** CNPJ incompleto **Quando** saio do campo **Então** vejo "CNPJ precisa ter 14 dígitos." antes de enviar.
- **Dado** cadastro feito **Quando** a página muda **Então** o menu do painel aparece completo (papel Proprietário).

### T-08.02 · Back-end · Dados da produtora

[Card no Trello](https://trello.com/c/uaIjDXsz) · Etiquetas: Fase 1 · Identidade e organizador, Back-end, Prioridade P2

O front-end está no card `T-08.02 · Front-end · Dados da produtora`.

**Como** organizador, **quero** manter os dados da produtora e ver a situação do cadastro **para** manter tudo certo.
**Origem:** US-02.02, US-02.06.

- **Quem usa:** Proprietário, Administrador
  - **Rota / app:** `organizador` `/configuracoes?aba=perfil`
  - **Prioridade:** P2
  - **Depende de:** T-01.02

**Contrato da API**

- **Método e rota:** `GET /org/perfil`
  - **Quem pode:** `org:configuracoes`
  - **Resposta:** `{ id, nome, tipoDocumento, documento, razaoSocial, responsavel, responsavelCpf, telefone, endereco, status, motivoStatus, dono: { nome, email } }`
- **Método e rota:** `PUT /org/perfil`
  - **Quem pode:** `org:configuracoes`
  - **Pedido:** `{ nome* (≤120), razaoSocial (≤160), responsavel (≤120), responsavelCpf, telefone, endereco (≤200) }`
  - **Resposta:** 200
  - **Erros:** 400 "Informe o nome público da produtora."

**Regras:** documento e tipo não se alteram; CPF do responsável validado; conta bancária fica em T-08.01; mudanças na auditoria.

**Critérios de aceitação**
- **Dado** `documento` no corpo **Quando** salvo **Então** é ignorado.

### T-08.02 · Front-end · Dados da produtora

[Card no Trello](https://trello.com/c/778kwEiN) · Etiquetas: Fase 1 · Identidade e organizador, Front-end, Prioridade P2

Depende do card `T-08.02 · Back-end · Dados da produtora` (o contrato vem de lá).

- **Componentes:** abas de Configurações (Dados da produtora, Verificação (N), Equipe e permissões (N)); "Situação do
  cadastro" (selo + motivo); Nome público, razão social, documento (só leitura, "Para trocar o documento, fale com o
  suporte."), responsável, CPF do responsável, telefone, endereço; "Salvar".
- **Pacotes:** `ui`, `api`, `utils`.

**Critérios de aceitação**
- **Dado** nome vazio **Quando** salvo **Então** vejo "Informe o nome público da produtora." no campo.

### T-08.03 · Back-end · Verificação (KYC)

[Card no Trello](https://trello.com/c/QxODKXNw) · Etiquetas: Fase 1 · Identidade e organizador, Prioridade P1, Back-end

O front-end está no card `T-08.03 · Front-end · Verificação (KYC)`.

**Como** organizador, **quero** enviar meus documentos e acompanhar a análise **para** ser verificado.
**Origem:** US-02.01.

- **Quem usa:** Proprietário, Administrador
  - **Rota / app:** `organizador` `/configuracoes?aba=verificacao`
  - **Prioridade:** P1
  - **Depende de:** T-01.02, RNF-25

**Contrato da API**

- **Método e rota:** `GET /org/documentos`
  - **Quem pode:** `org:configuracoes`
  - **Resposta:** `[{ id, tipo, nome, status: FALTANDO|EM_ANALISE|APROVADO|RECUSADO, motivo, arquivoNome, enviadoEm }]`
- **Método e rota:** `PUT /org/documentos/{id}/arquivo`
  - **Quem pode:** `org:configuracoes`
  - **Pedido:** multipart `arquivo` (JPG/PNG/WebP/PDF ≤ 8 MB)
  - **Resposta:** 200 `{ status: "EM_ANALISE" }`
  - **Erros:** 404; 400 "Este documento já foi aprovado.", `ARQUIVO_*`
- **Método e rota:** `GET /org/documentos/{id}/arquivo`
  - **Quem pode:** `org:configuracoes`; admin
  - **Resposta:** 302 URL assinada (5 min)
  - **Erros:** 404

**Regras:** §6.3; reenvio de recusado volta organizador Recusado → Pendente; arquivos em bucket privado criptografado;
visualização auditada; antivírus.

**Eventos:** `DocumentoKycEnviado` (→ fila do admin, contador "Organizadores").

**Critérios de aceitação**
- **Dado** um PDF de 9 MB **Quando** envio **Então** recebo "O arquivo pode ter até 8 MB."
- **Dado** o documento de outro organizador **Quando** peço o arquivo **Então** recebo 404.

### T-08.03 · Front-end · Verificação (KYC)

[Card no Trello](https://trello.com/c/GQ5VZ8H7) · Etiquetas: Fase 1 · Identidade e organizador, Prioridade P1, Front-end

Depende do card `T-08.03 · Back-end · Verificação (KYC)` (o contrato vem de lá).

- **Componentes:** progresso (N de M aprovados); lista de documentos com status (tag), motivo da recusa, nome do arquivo,
  "Enviar"/"Enviar de novo" (desativado se aprovado); "Aceitamos foto (JPG, PNG) ou PDF de até 8 MB."; câmera do celular
  para selfie (`capture`).
- **Pacotes:** `ui`, `api`.

**Critérios de aceitação**
- **Dado** um documento recusado **Quando** abro **Então** vejo o motivo e "Enviar de novo".

### T-08.04 · Back-end · Equipe e permissões

[Card no Trello](https://trello.com/c/F5d92hNM) · Etiquetas: Fase 1 · Identidade e organizador, Back-end, Prioridade P2

O front-end está no card `T-08.04 · Front-end · Equipe e permissões`.

**Como** Proprietário ou Administrador, **quero** convidar pessoas com papéis **para** dividir o trabalho com segurança.
**Origem:** US-02.04, US-02.05.

- **Quem usa:** Proprietário, Administrador
  - **Rota / app:** `organizador` `/configuracoes?aba=equipe`
  - **Prioridade:** P2
  - **Depende de:** T-01.02, RNF-17

**Contrato da API**

- **Método e rota:** `GET /org/equipe`
  - **Quem pode:** `org:configuracoes`
  - **Resposta:** `{ dono: { nome, email }, membros: [{ id, nome, email, papel, status, criadoEm }] }`
- **Método e rota:** `POST /org/equipe`
  - **Quem pode:** `org:configuracoes`
  - **Pedido:** `{ nome*, email*, papel: ADMINISTRADOR|EDITOR|FINANCEIRO|SOMENTE_CHECKIN }`
  - **Resposta:** 201
  - **Erros:** 400; 409 "Essa pessoa já está na equipe." / "Este e-mail já é dono de uma conta de organizador."
- **Método e rota:** `PATCH /org/equipe/{id}`
  - **Quem pode:** `org:configuracoes`
  - **Pedido:** `{ papel }`
  - **Resposta:** 200
  - **Erros:** 404
- **Método e rota:** `DELETE /org/equipe/{id}`
  - **Quem pode:** `org:configuracoes`
  - **Resposta:** 204
  - **Erros:** 404

**Regras:** §3.1 das regras; o papel do membro é resolvido no back a cada pedido (não no token) para mudanças valerem já;
convite por e-mail com link para criar conta/entrar; ao entrar com o e-mail, `convidado` → `ativo`; um e-mail pertence a uma
só conta de organizador; Administrador não remove o Proprietário; auditoria.

**Dados / migrations:** `membro_equipe (id, organizador_id, nome, email, papel, status, usuario_id, criado_em)`, único `lower(email)`.

**Critérios de aceitação**
- **Dado** um Editor removido **Quando** faz o próximo pedido **Então** recebe 403.
- **Dado** um convidado **Quando** entra com o e-mail **Então** `GET /org/contexto` traz o papel e ele vira ativo.

### T-08.04 · Front-end · Equipe e permissões

[Card no Trello](https://trello.com/c/b8Dsyg2C) · Etiquetas: Fase 1 · Identidade e organizador, Front-end, Prioridade P2

Depende do card `T-08.04 · Back-end · Equipe e permissões` (o contrato vem de lá).

- **Componentes:** Proprietário (fixo); membros (nome, e-mail, papel com select, status Convidado/Ativo, Remover com
  confirmação); "Convidar pessoa" (nome, e-mail, papel, "Enviar convite"); quadro "O que cada papel pode fazer" (matriz §3.1).
- **Pacotes:** `ui`, `api`.

**Critérios de aceitação**
- **Dado** que convido alguém **Quando** termina **Então** ele aparece "Convidado" e vejo "Convite enviado."

### T-09.03 · Back-end · Organizadores

[Card no Trello](https://trello.com/c/r2zMQcQR) · Etiquetas: Fase 1 · Identidade e organizador, Prioridade P1, Back-end, Pergunta

O front-end está no card `T-09.03 · Front-end · Organizadores`.

**Como** equipe, **quero** analisar documentos e decidir a verificação dos organizadores **para** liberar repasses com segurança.
**Origem:** US-02.03, US-17.04.

- **Quem usa:** Admin (Operação, Financeiro)
  - **Rota / app:** `admin` `/organizadores`
  - **Prioridade:** P1
  - **Depende de:** T-08.03, RNF-25, RNF-27

**Contrato da API**

- **Método e rota:** `GET /admin/organizadores?status=&q=&pagina=`
  - **Quem pode:** admin
  - **Resposta:** `{ organizadores: [{ id, nome, documento, status, documentos: { aprovados, total, emAnalise }, eventos, vendido, criadoEm }], total }`
- **Método e rota:** `GET /admin/organizadores/{id}`
  - **Quem pode:** admin
  - **Resposta:** perfil, conta bancária (mascarada), documentos, eventos, totais financeiros, equipe, notas internas, histórico
  - **Erros:** 404
- **Método e rota:** `POST /admin/documentos/{id}/aprovacao`
  - **Quem pode:** admin
  - **Resposta:** 200
  - **Erros:** 400 (não está em análise)
- **Método e rota:** `POST /admin/documentos/{id}/recusa`
  - **Quem pode:** admin
  - **Pedido:** `{ motivo* }`
  - **Resposta:** 200
  - **Erros:** 400
- **Método e rota:** `GET /admin/documentos/{id}/arquivo`
  - **Quem pode:** admin
  - **Resposta:** 302 URL assinada (5 min)
  - **Erros:** 404
- **Método e rota:** `POST /admin/organizadores/{id}/status`
  - **Quem pode:** admin
  - **Pedido:** `{ status: VERIFICADO|RECUSADO|PENDENTE, motivo }`
  - **Resposta:** 200
  - **Erros:** 400 `KYC_PENDENTE` (verificar com documento não aprovado); 400 (recusar sem motivo)
- **Método e rota:** `POST /admin/organizadores/{id}/taxa`
  - **Quem pode:** admin (Financeiro)
  - **Pedido:** `{ taxaPct: 0–30 }` ❓ P38
  - **Resposta:** 200
  - **Erros:** 400
- **Método e rota:** `POST /admin/{tipo}/{id}/notas`
  - **Quem pode:** admin
  - **Pedido:** `{ texto* (≤2000) }` (tipo: organizadores, pedidos, leads)
  - **Resposta:** 201
  - **Erros:** 400

**Regras:** §6.2 e §6.3 das regras; verificar exige todos os documentos aprovados; recusar documento ou organizador
manda e-mail com o motivo; verificação libera os saldos retidos (eventos encerrados há 2+ dias passam a "liberado");
ver um arquivo grava auditoria (quem, quando, qual).

**Dados / migrations:** `nota_interna (id, alvo_tipo, alvo_id, texto, autor, criado_em)`; `organizador.taxa_pct`.

**Eventos:** `OrganizadorVerificado` (→ financeiro libera), `OrganizadorRecusado`, `DocumentoKycDecidido`.

**Critérios de aceitação**
- **Dado** 5 de 6 documentos aprovados **Quando** verifico **Então** recebo 400 `KYC_PENDENTE`.
- **Dado** a verificação **Quando** concluída **Então** o saldo retido de eventos encerrados há 3 dias vira disponível.

❓ P15, P18, P38.

### T-09.03 · Front-end · Organizadores

[Card no Trello](https://trello.com/c/P0GYQYhG) · Etiquetas: Fase 1 · Identidade e organizador, Prioridade P1, Front-end

Depende do card `T-09.03 · Back-end · Organizadores` (o contrato vem de lá).

- **Rota:** `admin` `/organizadores`, `/organizadores/[id]`.
- **Componentes:** filtros por status (Pendente com contagem, Verificado, Recusado); `SearchBox` (nome, CPF/CNPJ, e-mail);
  lista; ficha: dados, documentos (abrir arquivo num visualizador, "Aprovar", "Recusar" com motivo), "Verificar
  organizador" (desativado com dica enquanto falta documento), "Recusar organizador", taxa, eventos, totais, equipe,
  "Notas internas" (lista + adicionar).
- **Pacotes:** `ui` (`PlanViewer` reaproveitado para documentos), `api`.

**Critérios de aceitação**
- **Dado** o último documento aprovado **Quando** a ficha atualiza **Então** "Verificar organizador" fica ativo.

## Fase 2 · Locais e mapa

### RNF-12 · Pacote `mapa-lugares`

[Card no Trello](https://trello.com/c/BLGYL5Z4) · Etiquetas: Requisito não funcional, Fase 2 · Locais e mapa

- **Repo:** `ticketeira-web/packages/mapa-lugares`.
- **O quê:** modelo e componentes do mapa de lugares (andares, blocos, setores, lugares, marcas, chave `setor:rótulo`).
- **Como implementar:** núcleo em TS puro (normalizar, validar, gerar fileiras, aplicar ajustes, estatísticas) +
  componentes SVG/Canvas: `Visualizacao`, `Escolha` (checkout), `Ajuste` (por evento), `Editor` (admin); JSON Schema
  `mapa.v1.json` publicado e usado também pelo back (RNF-04); fixtures compartilhadas para testes de contrato; desempenho com
  virtualização acima de 5 mil lugares.
- **Critérios:** mapa de 20 mil lugares abre em < 1 s e rola a 60 fps num notebook comum; mesma fixture passa nas validações do front e do back.
- **Depende de:** RNF-06, RNF-11.

### RNF-25 · Armazenamento de arquivos

[Card no Trello](https://trello.com/c/bHk67UHL) · Etiquetas: Requisito não funcional, Fase 2 · Locais e mapa

- **Repo:** `ticketeira-ms`.
- **O quê:** capas, plantas, documentos KYC e de meia-entrada.
- **Como implementar:** S3 compatível (MinIO local; provedor S3 em produção); buckets: `publico` (capas e fundos, via CDN),
  `privado` (plantas, KYC, meia; criptografia no servidor; acesso só por URL assinada de 5 min); verificação do tipo real
  (magic bytes), limite por tipo (capa 5 MB, meia 2 MB, KYC 8 MB, planta 15 MB), antivírus (ClamAV) antes de liberar;
  imagens redimensionadas (capa em 3 tamanhos, WebP); nomes aleatórios.
- **Critérios:** um PDF com extensão `.jpg` é recusado; URL assinada expira em 5 min.
- **Depende de:** RNF-29.

### T-06.01 · Back-end · Locais e plantas

[Card no Trello](https://trello.com/c/OhjDfTGX) · Etiquetas: Back-end, Prioridade P2, Fase 2 · Locais e mapa

O front-end está no card `T-06.01 · Front-end · Locais e plantas`.

**Como** organizador, **quero** cadastrar locais enviando a planta, acompanhar a montagem e ver o mapa e a planta **para** usar os locais nos eventos.
**Origem:** US-03.01, US-03.02, US-03.05.

- **Quem usa:** Proprietário, Administrador, Editor
  - **Rota / app:** `organizador` `/locais`, `/locais/[id]/planta`
  - **Prioridade:** P2
  - **Depende de:** T-01.02, RNF-12, RNF-25, RNF-22

**Contrato da API**

- **Método e rota:** `GET /org/locais`
  - **Quem pode:** `org:locais`
  - **Resposta:** `[{ id, nome, endereco, cidade, status: AGUARDANDO|REVISAO|PRONTO|SEM_MAPA, lugares, setores, planta?: { nome, tipo, enviadaEm, observacao }, mapaEm, eventos: [{ id, titulo, inicio }] }]`
- **Método e rota:** `POST /org/locais`
  - **Quem pode:** `org:locais`
  - **Pedido:** multipart: `nome*` (≤120), `endereco`, `cidade`, `observacao` (≤1000), `arquivo*` (PDF/PNG/JPG/WebP ≤ 15 MB)
  - **Resposta:** 201 `{ id, status: "AGUARDANDO" }`
  - **Erros:** 400 `VALIDACAO` ("Dê um nome ao local.", "Envie a planta do local para a equipe montar o mapa."), `ARQUIVO_TIPO_INVALIDO`, `ARQUIVO_GRANDE_DEMAIS`
- **Método e rota:** `PATCH /org/locais/{id}`
  - **Quem pode:** `org:locais`
  - **Pedido:** `{ nome*, endereco, cidade }`
  - **Resposta:** 200
  - **Erros:** 404; 400
- **Método e rota:** `POST /org/locais/{id}/plantas`
  - **Quem pode:** `org:locais`
  - **Pedido:** multipart `arquivo*`, `observacao`
  - **Resposta:** 200 `{ status: "REVISAO" }`
  - **Erros:** 404; 400
- **Método e rota:** `POST /org/locais/{id}/observacoes`
  - **Quem pode:** `org:locais`
  - **Pedido:** `{ observacao* }`
  - **Resposta:** 200 `{ status: "REVISAO" }`
  - **Erros:** 404
- **Método e rota:** `GET /org/locais/{id}/planta`
  - **Quem pode:** `org:locais` (dono); admin
  - **Resposta:** 302 para URL assinada (5 min)
  - **Erros:** 404
- **Método e rota:** `GET /org/locais/{id}/mapa`
  - **Quem pode:** `org:locais`
  - **Resposta:** ver T-05.05
  - **Erros:** 404
- **Método e rota:** `DELETE /org/locais/{id}`
  - **Quem pode:** `org:locais`
  - **Resposta:** 204 (idempotente: já apagado → 204)
  - **Erros:** 400 `ESTADO_INVALIDO` ("Este local é usado por eventos e não pode ser apagado.")

**Regras:** §6.5; status do organizador: `AGUARDANDO` (sem mapa publicado e pedido aberto), `REVISAO` (mapa publicado e
pedido aberto), `PRONTO`, `SEM_MAPA`; o rascunho da equipe nunca aparece; nova planta substitui a anterior (arquivo
anterior apagado após 30 dias); e-mail à equipe "Planta para montar: X" (fila interna, não para todos os admins
individualmente: caixa da equipe de mapas); apagar remove plantas e fundos do storage.

**Dados / migrations:** `V4__local.sql`: `local (id, organizador_id, nome, endereco, cidade, mapa jsonb, mapa_rascunho jsonb, status_mapa, pedido_aberto bool, planta_arquivo_id, planta_nome, planta_tipo, planta_observacao, planta_em, mapa_em, criado_em)`; `arquivo (id, bucket, chave, nome, tipo, tamanho, sha256, dono_tipo, dono_id, criado_em)`.

**Eventos:** `PlantaEnviada` (→ fila da equipe, contador "Mapas de locais"), `LocalApagado`.

**Como implementar:** upload direto para o storage privado com verificação de tipo real (magic bytes) e antivírus (RNF-25); serviço do módulo `local`; contagem de lugares a partir do mapa normalizado.

**Critérios de aceitação**
- **Dado** um `.docx` **Quando** envio **Então** recebo 400 "Envie a planta em PDF, PNG, JPG ou WebP."
- **Dado** um local com rascunho salvo pela equipe **Quando** listo **Então** o status continua `AGUARDANDO` e sem mapa.
- **Dado** a planta de outro organizador **Quando** peço a URL **Então** recebo 404.

### T-06.01 · Front-end · Locais e plantas

[Card no Trello](https://trello.com/c/pkD1gFKo) · Etiquetas: Front-end, Prioridade P2, Fase 2 · Locais e mapa

Depende do card `T-06.01 · Back-end · Locais e plantas` (o contrato vem de lá).

- **Rotas:** `organizador` `/locais`, `/locais/[id]/planta`.
- **Componentes:** "Como funciona: você envia a planta, a equipe monta o mapa e avisa por e-mail"; "+ Novo local" abre o
  `VenueForm` (nome*, endereço, cidade – UF, área de arquivo "Arraste a planta ou clique" com tipos e limite, observações,
  "Enviar para a equipe"); cards dos locais com status (tag "Aguardando mapa", "Em revisão", "Mapa pronto"), lugares e
  setores, eventos que usam, planta ("Ver planta", data do envio, observações), "Ver mapa" (modal com `VenueOverview`),
  "Enviar nova planta", "Editar dados", "Apagar" (desativado se usado). Visualizador da planta: imagem com zoom/arrastar ou
  PDF embutido, "Baixar", "← Voltar".
- **Pacotes:** `ui` (`VenueForm`, `PlanViewer` compartilhados com o editor e o admin), `mapa-lugares`, `api`.
- **Estados:** vazio "Nenhum local ainda" + "+ Novo local"; "Nenhuma planta enviada."; "O mapa ainda não foi montado."; progresso do upload; erro de arquivo no campo.
- **Celular/computador:** cards em lista; visualizador com pinça no celular.

**Critérios de aceitação**
- **Dado** um arquivo de 20 MB **Quando** escolho **Então** vejo "Arquivo muito grande (máx. 15 MB)." antes de enviar.
- **Dado** o envio concluído **Quando** volta a lista **Então** o local aparece "Aguardando mapa" e vejo "Local cadastrado. A equipe vai montar o mapa e avisar por e-mail."

### T-09.04 · Back-end · Mapas de locais

[Card no Trello](https://trello.com/c/kNh9kA8p) · Etiquetas: Back-end, Prioridade P2, Fase 2 · Locais e mapa

O front-end está no card `T-09.04 · Front-end · Mapas de locais`.

**Como** equipe de mapas, **quero** montar o mapa de lugares a partir da planta e aprová-lo **para** que o organizador venda por lugar.
**Origem:** US-03.03, US-03.04, US-03.05.

- **Quem usa:** Admin (Operação / equipe de mapas)
  - **Rota / app:** `admin` `/mapas`, `/mapas/[id]`, `/mapas/[id]/planta`
  - **Prioridade:** P2
  - **Depende de:** T-06.01, RNF-12, RNF-25

**Contrato da API**

- **Método e rota:** `GET /admin/locais?status=aguardando|revisao|prontos|todos&q=`
  - **Quem pode:** admin
  - **Resposta:** `{ locais: [{ id, nome, cidade, organizador, status, plantaEm, temRascunho, lugares, eventos }], contagem }`
- **Método e rota:** `GET /admin/locais/{id}`
  - **Quem pode:** admin
  - **Resposta:** `{ local, planta: { nome, tipo, observacao, url }, mapa, rascunho, eventos }`
  - **Erros:** 404
- **Método e rota:** `PUT /admin/locais/{id}/rascunho`
  - **Quem pode:** admin
  - **Pedido:** `{ mapa: Mapa }` (schema do `mapa-lugares`)
  - **Resposta:** 200 `{ estatisticas, avisos[] }`
  - **Erros:** 400 `MAPA_INVALIDO` (detalhes por caminho)
- **Método e rota:** `PUT /admin/locais/{id}/fundo`
  - **Quem pode:** admin
  - **Pedido:** multipart imagem (≤ 15 MB) ou `{ usarPlanta: true }`
  - **Resposta:** 200 `{ fundoUrl }`
  - **Erros:** 400
- **Método e rota:** `POST /admin/locais/{id}/aprovacao`
  - **Quem pode:** admin
  - **Resposta:** 200 `{ status: "PRONTO" }`
  - **Erros:** 400 `MAPA_INVALIDO` (sem lugares, rótulos repetidos); 409 `MAPA_LUGAR_VENDIDO_REMOVIDO`

**Regras:** §6.5 das regras; o rascunho nunca é visto pelo organizador nem pela vitrine; aprovar copia rascunho → mapa
publicado, fecha o pedido, envia "Mapa pronto" ao organizador; ao aprovar revisão de mapa em uso, lugar vendido não pode
sumir (409 com a lista); chave do lugar `setor:rótulo` estável; limite de 60 mil lugares por mapa.

**Dados / migrations:** usa `local.mapa`, `local.mapa_rascunho`; JSON Schema do mapa versionado (`mapa.v1.json`) compartilhado com o `packages/mapa-lugares`.

**Eventos:** `MapaAprovado` (→ e-mail, eventos que usam o local recalculam disponibilidade).

**Como implementar:** validação por JSON Schema + regras (rótulos únicos por setor, setor com lugares, polígonos válidos); testes com os mapas do seed.

**Critérios de aceitação**
- **Dado** um rascunho salvo **Quando** o organizador consulta o local **Então** continua "Aguardando mapa".
- **Dado** a aprovação **Quando** concluída **Então** volto para a lista (front) e o organizador recebe o e-mail.
- **Dado** a revisão sem o lugar C10 já vendido **Quando** aprovo **Então** recebo 409 com `["plateia:C10"]`.

### T-09.04 · Front-end · Mapas de locais

[Card no Trello](https://trello.com/c/tRVBICJc) · Etiquetas: Front-end, Prioridade P2, Fase 2 · Locais e mapa

Depende do card `T-09.04 · Back-end · Mapas de locais` (o contrato vem de lá).

- **Rotas:** `admin` `/mapas` (lista), `/mapas/[id]` (editor), `/mapas/[id]/planta` (visualizador).
- **Componentes:** lista com abas (Aguardando, Em revisão, Prontos, Todos) e `SearchBox`; editor do `mapa-lugares` em modo
  edição: andares, blocos, setores (desenhar, nome, cor, capacidade), gerar fileiras e lugares (rótulos, numeração, curva),
  marcas (PcD, acompanhante, bloqueado, corredor), fundo com a planta (opacidade, escala, posição), desfazer/refazer,
  estatísticas, "Salvar rascunho", "Aprovar e publicar" (confirmação) → volta para `/mapas` com toast "Mapa aprovado.
  O organizador foi avisado."; painel com a planta, observações e "Abrir planta".
- **Pacotes:** `mapa-lugares`, `ui`, `api`.
- **Estados:** erro de validação listado por item (clicar leva ao setor); sem planta ("Nenhuma planta enviada."); alterações não salvas.
- **Celular/computador:** editor só no computador (≥ 1280 px); no celular, só lista e visualizador.

**Critérios de aceitação**
- **Dado** "Aprovar local" **Quando** confirmo **Então** volto à lista "Mapas de locais".
- **Dado** rótulos repetidos **Quando** aprovo **Então** vejo o erro e o setor fica destacado.

## Fase 3 · Eventos

### T-05.02 · Back-end · Meus eventos

[Card no Trello](https://trello.com/c/likquCj5) · Etiquetas: Back-end, Prioridade P1, Fase 3 · Eventos, Pergunta

O front-end está no card `T-05.02 · Front-end · Meus eventos`.

**Como** organizador, **quero** listar, criar, duplicar, pausar, retomar e apagar eventos **para** gerir meu catálogo.
**Origem:** US-04.01, US-04.10, US-04.11.

- **Quem usa:** Proprietário, Administrador, Editor
  - **Rota / app:** `organizador` `/eventos`
  - **Prioridade:** P1
  - **Depende de:** T-01.02

**Contrato da API**

- **Método e rota:** `GET /org/eventos?filtro=todos|venda|preparacao|encerrados&q=`
  - **Quem pode:** `org:eventos`
  - **Resposta:** `{ eventos: [{ id, titulo, status, inicio, fim, local, capaUrl, cor, sessoes: { total, primeira, ultima }, vendidos, lotacao, receita }], contagem: { todos, venda, preparacao, encerrados } }` (sessões agrupadas no principal)
- **Método e rota:** `POST /org/eventos`
  - **Quem pode:** `org:eventos`
  - **Pedido:** `{ titulo (1–140) }`
  - **Resposta:** 201 `{ id }`
  - **Erros:** 400
- **Método e rota:** `POST /org/eventos/{id}/duplicacao`
  - **Quem pode:** `org:eventos`
  - **Resposta:** 201 `{ id }`
  - **Erros:** 404
- **Método e rota:** `POST /org/eventos/{id}/pausa`
  - **Quem pode:** `org:eventos`
  - **Resposta:** 200
  - **Erros:** 400 `ESTADO_INVALIDO` (não publicado)
- **Método e rota:** `POST /org/eventos/{id}/retomada`
  - **Quem pode:** `org:eventos`
  - **Resposta:** 200
  - **Erros:** 400
- **Método e rota:** `DELETE /org/eventos/{id}`
  - **Quem pode:** `org:eventos`
  - **Resposta:** 204
  - **Erros:** 400 `ESTADO_INVALIDO` ("Só rascunhos podem ser apagados.")

**Regras:** filtros: venda = publicado; preparação = rascunho, análise, ajustes; encerrados = encerrado, cancelado, recusado;
criar = rascunho com seções e configurações padrão e código de check-in; duplicar = §6.6 das regras; pausar/retomar ❓ P29;
apagar só rascunho (apaga sessões e tipos); busca sem acento no título.

**Dados / migrations:** `V5__evento.sql`: `evento (id, organizador_id, serie_id, local_id, titulo, categoria, genero, publico, classificacao, palavras_chave, resumo, descricao, cor, capa_arquivo_id, inicio, termino, portoes, fuso, online, local_nome, endereco, cidade, secoes jsonb, configuracoes jsonb, status, visualizacoes, codigo_checkin, aprovar_aparelhos, nome_sessao, descricao_sessao, versao, criado_em, atualizado_em, publicado_em)`; índices `(organizador_id, status)`, `(serie_id)`.

**Eventos:** `EventoCriado`, `EventoPausado`, `EventoRetomado` (abre moderação `reenvio`), `EventoApagado`.

**Como implementar:** consultas com agregação de sessões por `coalesce(serie_id, id)`; ações com verificação de estado no `UPDATE`.

**Critérios de aceitação**
- **Dado** o Stand-up com 3 sessões **Quando** listo **Então** vem um item com `sessoes.total = 3` e vendidos somados.
- **Dado** um publicado **Quando** chamo DELETE **Então** recebo 400 "Só rascunhos podem ser apagados."
- **Dado** pausar um publicado **Quando** chamo **Então** ele e as sessões ficam rascunho e saem da vitrine.

### T-05.02 · Front-end · Meus eventos

[Card no Trello](https://trello.com/c/6TF82RQF) · Etiquetas: Prioridade P1, Front-end, Fase 3 · Eventos

Depende do card `T-05.02 · Back-end · Meus eventos` (o contrato vem de lá).

- **Rota:** `organizador` `/eventos`.
- **Componentes:** abas com contagem (Todos, À venda, Em preparação, Encerrados); `SearchBox` "Buscar pelo nome" (lupa/Enter);
  "+ Criar evento" (modal "Nome do evento" + "Começar" → abre o editor); cards com capa, título, status (tag), data ou
  "dd/mm/aaaa a dd/mm/aaaa · N sessões", local, barra "634 de 1.050 · R$ 78.400"; ações Editar, Ver página, Duplicar,
  menu com Pausar/Retomar/Apagar rascunho (confirmação).
- **Pacotes:** `ui`, `api`, `utils`.
- **Estados:** carregando; vazio "Nenhum evento aqui" + "Criar evento"; erro; mensagem vinda do editor (toast).
- **Celular/computador:** cards em lista no celular; grade de 2 colunas no computador.

**Critérios de aceitação**
- **Dado** que digito "jazz" sem Enter **Quando** olho a lista **Então** ela não muda; com Enter, filtra.
- **Dado** "Começar" com nome **Quando** confirmo **Então** abre `/eventos/{id}` na etapa Informações.

### T-05.03 · Back-end · Editor · Informações, data e sessões

[Card no Trello](https://trello.com/c/Rdaul6J2) · Etiquetas: Prioridade P1, Back-end, Fase 3 · Eventos, Pergunta

O front-end está no card `T-05.03 · Front-end · Editor · Informações, data e sessões`.

**Como** organizador, **quero** preencher nome, categoria, capa, data e sessões **para** definir o evento.
**Origem:** US-04.02, US-04.03.

- **Quem usa:** Proprietário, Administrador, Editor
  - **Rota / app:** `organizador` `/eventos/[id]?etapa=1`
  - **Prioridade:** P1
  - **Depende de:** T-05.02, RNF-25

**Contrato da API**

- **Método e rota:** `PATCH /org/eventos/{id}/informacoes`
  - **Quem pode:** `org:eventos` + `If-Match`
  - **Pedido:** `{ titulo*, categoria*, genero, publico, classificacao, palavrasChave, cor, inicio, termino, portoes, fuso, nomeSessao, descricaoSessao }`
  - **Resposta:** 200 `{ versao, revisao: bool }`
  - **Erros:** 400 `VALIDACAO` (término < início); 409 `EDICAO_CONCORRENTE`; 400 `ESTADO_INVALIDO` (recusado/cancelado)
- **Método e rota:** `PUT /org/eventos/{id}/sessoes`
  - **Quem pode:** `org:eventos` + `If-Match`
  - **Pedido:** `{ agruparPor: SESSAO|INGRESSO, sessoes: [{ id?, nome* (≤60), descricao (≤300), inicio*, termino? }] (≤30) }`
  - **Resposta:** 200 `{ versao, sessoes[] }`
  - **Erros:** 400 `SESSAO_SEM_NOME`, `VALIDACAO`; 400 `SESSAO_COM_VENDAS`
- **Método e rota:** `PUT /org/eventos/{id}/capa`
  - **Quem pode:** `org:eventos`
  - **Pedido:** multipart `arquivo` (JPG/PNG/WebP ≤ 5 MB)
  - **Resposta:** 200 `{ capaUrl }`
  - **Erros:** 400 `ARQUIVO_*`

**Regras:** limites de §6.6; com sessões, o nome da sessão principal também é obrigatório; sessões: §6.7 (cópia de dados e
tipos para sessões sem vendas, término pela duração, não remove com vendas, segue status do principal, nova sessão de evento
publicado já nasce publicada); mudança de título/data em evento publicado abre/acumula moderação "edição" (`revisao: true`);
sessão só existe no evento principal (`serieId` nulo).

**Dados / migrations:** usa `evento`; arquivo da capa em storage público com nome versionado.

**Eventos:** `EventoAlterado`, `SessoesAlteradas`, `EdicaoSensivel` (→ moderação).

**Como implementar:** `SessaoService.sincronizar(principal, lista)` transacional (cópia de colunas e tipos), validações antes de gravar; testes com sessão com vendas.

**Critérios de aceitação**
- **Dado** sessões sem nome **Quando** salvo **Então** recebo 400 `SESSAO_SEM_NOME` e nada muda.
- **Dado** um evento publicado **Quando** mudo o início **Então** recebo `revisao: true` e há item de moderação aberto com "Data: antes → depois".
- **Dado** `If-Match` antigo **Quando** salvo **Então** recebo 409 `EDICAO_CONCORRENTE`.

### T-05.03 · Front-end · Editor · Informações, data e sessões

[Card no Trello](https://trello.com/c/RPjfyLDG) · Etiquetas: Prioridade P1, Front-end, Fase 3 · Eventos

Depende do card `T-05.03 · Back-end · Editor · Informações, data e sessões` (o contrato vem de lá).

- **Componentes:** cabeçalho do editor (status, "← Voltar para Meus eventos", "Salvar rascunho", passos 1–6 clicáveis com
  progresso, faixa de decisão da equipe); Nome do evento, Categoria, Gênero, Público, Classificação, Palavras-chave, Capa
  (enviar/trocar com prévia do card), Cor de fundo; h3 "Data e horário": início, término, abertura dos portões, fuso;
  "Outras datas (sessões)": lista com Nome da sessão* (borda vermelha e `aria-invalid` quando vazio), Descrição da sessão,
  início, término, remover (desativado com vendas: "Esta sessão já tem vendas"), "+ Adicionar data"; rádio "Na página do
  evento, separar os ingressos por: Sessão / Ingresso". Em sessão filha: aviso "Esta é uma sessão de X" com link para o principal.
- **Pacotes:** `ui`, `api`, `utils` (datas no fuso do evento).
- **Estados:** salvando; salvo; erro de campo; conflito (modal "Recarregar").
- **Celular/computador:** passos viram seletor horizontal com rolagem; campos em 1 coluna no celular, 2 no computador; prévia
  lateral (card do evento, seções, progresso) só no computador.

**Critérios de aceitação**
- **Dado** uma sessão sem nome **Quando** clico Continuar **Então** o campo fica vermelho e vejo "Dê um nome para cada sessão."
- **Dado** um evento publicado **Quando** clico Salvar **Então** fico na etapa e vejo "salvo com sucesso".

### T-05.04 · Back-end · Editor · Página do evento

[Card no Trello](https://trello.com/c/he99CfWX) · Etiquetas: Back-end, Prioridade P2, Fase 3 · Eventos

O front-end está no card `T-05.04 · Front-end · Editor · Página do evento`.

**Como** organizador, **quero** montar as seções da página **para** explicar o evento ao público.
**Origem:** US-04.04.

- **Quem usa:** Proprietário, Administrador, Editor
  - **Rota / app:** `organizador` `/eventos/[id]?etapa=2`
  - **Prioridade:** P2
  - **Depende de:** T-05.03

**Contrato da API**

- **Método e rota:** `PUT /org/eventos/{id}/pagina`
  - **Quem pode:** `org:eventos` + `If-Match`
  - **Pedido:** `{ resumo (≤160), secoes: [{ id, tipo: TEXTO|PROGRAMACAO|ATRACOES|PERGUNTAS|ITENS, titulo (≤80), ligada, texto? (≤4000), linhas?: [[string, string]] (≤50), marcados?: string[] }] (≤30) }`
  - **Resposta:** 200 `{ versao }`
  - **Erros:** 400 `VALIDACAO`; 409

**Regras:** §6.8; HTML não é aceito (texto simples com quebras; links detectados na exibição); a primeira seção de texto
ligada vira `descricao`; itens marcados da lista fechada; detector de contato externo (telefone/WhatsApp/Pix) só sinaliza
para a moderação (não bloqueia).

**Como implementar:** validação de schema por tipo; sanitização; salvar em `secoes jsonb`.

**Critérios de aceitação**
- **Dado** 31 seções **Quando** salvo **Então** recebo 400.
- **Dado** `<script>` no texto **Quando** salvo e abro a página **Então** aparece como texto, sem executar.

### T-05.04 · Front-end · Editor · Página do evento

[Card no Trello](https://trello.com/c/9AnehjDD) · Etiquetas: Front-end, Prioridade P2, Fase 3 · Eventos

Depende do card `T-05.04 · Back-end · Editor · Página do evento` (o contrato vem de lá).

- **Componentes:** lista de seções com resumo ("3 horários", "sem texto ainda"), ligar/desligar, arrastar para reordenar
  (também com teclado), editar (texto; linhas com "+ Adicionar horário/atração/pergunta"; itens para marcar), apagar;
  "Adicionar seção" com modelos (Sobre o evento, Programação, Atrações e convidados, Perguntas frequentes, Informações
  importantes, Como chegar, O que levar, Acessibilidade, Política de cancelamento, Patrocinadores, Seção em branco); prévia
  ao vivo da página.
- **Pacotes:** `ui` (`SectionsEditor`, `EventSections` reaproveitado da página pública), `api`.
- **Celular/computador:** prévia abre em modal no celular.

**Critérios de aceitação**
- **Dado** que desligo "Perguntas frequentes" **Quando** vejo a prévia **Então** ela não aparece.
- **Dado** reordenar com o teclado **Quando** uso as setas **Então** a ordem muda e é anunciada ao leitor de tela.

### T-05.05 · Back-end · Editor · Local e mapa de lugares

[Card no Trello](https://trello.com/c/0urmES1S) · Etiquetas: Back-end, Prioridade P2, Fase 3 · Eventos, Pergunta

O front-end está no card `T-05.05 · Front-end · Editor · Local e mapa de lugares`.

**Como** organizador, **quero** escolher o local, ver o mapa, enviar plantas e ajustar o mapa deste evento **para** saber o que posso vender.
**Origem:** US-04.05, US-03.01 (atalho), US-03.06.

- **Quem usa:** Proprietário, Administrador, Editor
  - **Rota / app:** `organizador` `/eventos/[id]?etapa=3`
  - **Prioridade:** P2
  - **Depende de:** T-06.01, T-09.04, RNF-12

**Contrato da API**

- **Método e rota:** `PUT /org/eventos/{id}/local`
  - **Quem pode:** `org:eventos` + `If-Match`
  - **Pedido:** `{ online: bool, localId?, localNome, endereco, cidade }`
  - **Resposta:** 200 `{ versao, revisao }`
  - **Erros:** 400 `VALIDACAO`; 404 (local de outro)
- **Método e rota:** `GET /org/locais/{id}/mapa`
  - **Quem pode:** `org:locais`
  - **Resposta:** `{ status, mapa? (publicado, sem rascunho), estatisticas: { vendaveis, porSetor, porAndar } }`
  - **Erros:** 404
- **Método e rota:** `PUT /org/eventos/{id}/mapa-ajustes`
  - **Quem pode:** `org:eventos` + `If-Match`
  - **Pedido:** `{ andaresFechados[], blocosFechados[], setoresFechados[], lugaresBloqueados[], marcas: { "<lugar>": "PCD|ACOMP|BLOQ" }, setorPorLugar: {} }`
  - **Resposta:** 200 `{ versao, estatisticas }`
  - **Erros:** 400 `AJUSTE_LUGAR_VENDIDO`
- **Método e rota:** `POST /org/locais` e `POST /org/locais/{id}/plantas`
  - **Quem pode:** `org:locais`
  - **Pedido:** ver T-06.01

**Regras:** online limpa local; local cadastrado preenche nome/endereço/cidade (editáveis); local digitado não tem mapa;
mapa só aparece aprovado (rascunho da equipe nunca); mudança de local/endereço em publicado → moderação "edição"; ajustes
por evento não podem bloquear/fechar lugar já vendido ❓ P30; tipos de ingresso de setor fechado ficam indisponíveis.

**Como implementar:** reutilizar `MapaService.aplicarAjustes(mapa, ajustes)` do pacote de domínio do mapa (mesmas regras do
`packages/mapa-lugares`, portadas para Java ou validadas por testes de contrato com fixtures JSON compartilhadas).

**Critérios de aceitação**
- **Dado** um local de outro organizador **Quando** salvo com o `localId` dele **Então** recebo 404.
- **Dado** o lugar C10 vendido **Quando** tento bloqueá-lo no evento **Então** recebo 400 `AJUSTE_LUGAR_VENDIDO`.

### T-05.05 · Front-end · Editor · Local e mapa de lugares

[Card no Trello](https://trello.com/c/RLvGlqDf) · Etiquetas: Front-end, Prioridade P2, Fase 3 · Eventos

Depende do card `T-05.05 · Back-end · Editor · Local e mapa de lugares` (o contrato vem de lá).

- **Componentes:** h3 "Local": seg Presencial/Online; "Local cadastrado" (select; locais sem mapa com "(aguardando mapa)";
  "Outro local (digitar, sem mapa)"); quadro "O local ainda não está na lista? Envie a planta…" com "Enviar planta de um
  novo local" e, com local escolhido, "Enviar nova planta deste local" (ambos abrem o `VenueForm` de T-06.01; o local novo
  fica escolhido); Nome do local, Endereço, Cidade – UF. h3 "Mapa de lugares": online → "Evento online não usa mapa de
  lugares."; sem local cadastrado → nota; aguardando → aviso "⏳ Mapa de X em confecção. Nossa equipe está montando o mapa
  a partir da planta enviada. Aguarde: você recebe um e-mail quando ele for aprovado…"; pronto → prévia (`mapa-lugares`
  visualização, abas por andar, setores com lugares e "sem ingresso ligado") e "Ajustar mapa deste evento" (modo ajuste:
  fechar andar/bloco/setor, bloquear lugar, marcar PcD; contador de ajustes; "Desfazer tudo").
- **Pacotes:** `ui`, `mapa-lugares`, `api`.
- **Celular/computador:** mapa com pinça/zoom no celular; modo ajuste só no computador (no celular mostra "Use um computador para ajustar o mapa").

**Critérios de aceitação**
- **Dado** que escolho um local com mapa **Quando** a etapa carrega **Então** a prévia aparece na hora.
- **Dado** que envio a planta de um novo local **Quando** termina **Então** ele fica escolhido com o nome digitado e aparece o aviso de confecção.

### T-05.06 · Back-end · Editor · Ingressos e lotes

[Card no Trello](https://trello.com/c/33z5V9vC) · Etiquetas: Back-end, Prioridade P1, Fase 3 · Eventos, Pergunta, Decidir primeiro

O front-end está no card `T-05.06 · Front-end · Editor · Ingressos e lotes`.

**Como** organizador, **quero** criar e ajustar tipos de ingresso e lotes **para** controlar preços e quantidades.
**Origem:** US-04.06.

- **Quem usa:** Proprietário, Administrador, Editor
  - **Rota / app:** `organizador` `/eventos/[id]?etapa=4`
  - **Prioridade:** P1
  - **Depende de:** T-05.05

**Contrato da API**

- **Método e rota:** `PUT /org/eventos/{id}/ingressos`
  - **Quem pode:** `org:eventos` + `If-Match`
  - **Pedido:** `{ tipos: [{ id?, nome* (≤80), descricao (≤200), setor (id do mapa), lote (≤40), preco* (≥0), quantidade* (>0), meia: bool, maxPorPedido (1–20), fimVendas?, virada: AO_ESGOTAR|NA_DATA|PRIMEIRO, posicao }] }`
  - **Resposta:** 200 `{ versao, tipos: [{ …, vendidos }], revisao }`
  - **Erros:** 400 `VALIDACAO` ("Dê um nome ao ingresso 2.", "Informe a quantidade de 'Plateia'.", "Preço inválido em 'Plateia'."); 400 `INGRESSO_TIPO_COM_VENDAS`; 400 `SETOR_INVALIDO`

**Regras:** §6.9; setor obrigatório se o local tem mapa e precisa existir no mapa; remover tipo com vendas → erro;
quantidade < vendidos → erro com o número; mudança de preço de tipo com vendas em evento publicado → moderação
"edição" (Preço de X (lote): antes → depois); soma das quantidades de um setor de lugares marcados não pode passar da
lotação do setor (aviso, não erro ❓ P31); propaga para sessões sem vendas.

**Como implementar:** diff por `id` (inserir, atualizar, remover) numa transação com bloqueio do evento; contagem de vendidos por tipo do módulo `pedido`.

**Critérios de aceitação**
- **Dado** "Plateia" com 120 vendidos **Quando** envio quantidade 100 **Então** recebo "'Plateia' já vendeu 120. A quantidade não pode ser menor."
- **Dado** um tipo com vendas omitido da lista **Quando** salvo **Então** recebo "'Plateia' já tem vendas e não pode ser removido. Encerre as vendas dele."
- **Dado** o preço de um tipo vendido alterado num publicado **Quando** salvo **Então** `revisao: true`.

❓ P31.

### T-05.06 · Front-end · Editor · Ingressos e lotes

[Card no Trello](https://trello.com/c/TRtn8fU7) · Etiquetas: Prioridade P1, Front-end, Fase 3 · Eventos

Depende do card `T-05.06 · Back-end · Editor · Ingressos e lotes` (o contrato vem de lá).

- **Componentes:** grupos por ingresso (nome + setor) que abrem e fecham (sempre fechados ao abrir a etapa, com resumo
  "3 lotes · R$ 120 a R$ 180 · 634 vendidos"); em cada lote: nome, descrição, setor (select do mapa), lote, preço (máscara
  R$), quantidade, meia (switch), máximo por pedido, fim das vendas, virada (ao esgotar / na data / o que vier primeiro),
  vendidos; "+ Próximo lote" (copia com "2º lote"); "+ Adicionar ingresso"; remover (desativado com vendas); aviso amarelo
  quando o evento está publicado: "Mudar preço de ingresso já vendido vai para revisão da equipe."
- **Pacotes:** `ui`, `api`, `utils` (dinheiro em centavos).
- **Celular/computador:** cada lote vira um card no celular; tabela compacta no computador.

**Critérios de aceitação**
- **Dado** a etapa aberta **Quando** carrega **Então** todos os grupos estão fechados.
- **Dado** "+ Próximo lote" em "Pista 1º lote" **Quando** clico **Então** aparece "Pista 2º lote" com o mesmo setor.

### T-05.07 · Back-end · Editor · Configurações

[Card no Trello](https://trello.com/c/I7nbxDzB) · Etiquetas: Back-end, Prioridade P2, Fase 3 · Eventos, Pergunta, Decidir primeiro

O front-end está no card `T-05.07 · Front-end · Editor · Configurações`.

**Como** organizador, **quero** definir as regras de venda do evento **para** adequar política, pagamento e dados pedidos.
**Origem:** US-04.07.

- **Quem usa:** Proprietário, Administrador, Editor
  - **Rota / app:** `organizador` `/eventos/[id]?etapa=5`
  - **Prioridade:** P2
  - **Depende de:** T-05.03, T-09.07 (formas ligadas)

**Contrato da API**

- **Método e rota:** `PUT /org/eventos/{id}/configuracoes`
  - **Quem pode:** `org:eventos` + `If-Match`
  - **Pedido:** `{ politica: DIAS|HORAS48|NENHUMA, diasReembolso (1–30), mostrarRestantes, transferencia, taxaComprador, visibilidade: PUBLICO|PRIVADO, formas: [PIX|CARTAO|BOLETO] (≥1), pedeNascimento, pergunta (≤120), documentoMeia: NAO_EXIGE|NA_ENTRADA|NA_COMPRA, meta }`
  - **Resposta:** 200 `{ versao }`
  - **Erros:** 400 `VALIDACAO`; 400 `FORMA_PAGAMENTO_INDISPONIVEL`

**Regras:** §6.10; formas precisam estar ligadas na plataforma; política "nenhuma" ❓ P12; mudar política com vendas vale só
para novas compras (o pedido guarda o texto aceito); taxa absorvida ❓ P10.

**Critérios de aceitação**
- **Dado** `formas: []` **Quando** salvo **Então** recebo 400 "Escolha pelo menos uma forma de pagamento."
- **Dado** boleto desligado na plataforma **Quando** salvo com boleto **Então** recebo 400 `FORMA_PAGAMENTO_INDISPONIVEL`.

❓ P10, P12.

### T-05.07 · Front-end · Editor · Configurações

[Card no Trello](https://trello.com/c/scvduROt) · Etiquetas: Front-end, Prioridade P2, Fase 3 · Eventos

Depende do card `T-05.07 · Back-end · Editor · Configurações` (o contrato vem de lá).

- **Componentes:** Política de cancelamento (rádio com textos e dias); Mostrar ingressos restantes; Permitir transferência;
  Taxa de serviço (paga pelo comprador / absorvida, com simulação "Num ingresso de R$ 100, o comprador paga R$ 110" ou
  "você recebe R$ 90"); Visibilidade; Formas de pagamento (checkbox; desligadas na plataforma aparecem desativadas);
  Dados do participante (data de nascimento; pergunta personalizada); Documento da meia-entrada (3 opções com explicação).
- **Pacotes:** `ui`, `api`.

**Critérios de aceitação**
- **Dado** "taxa absorvida" **Quando** escolho **Então** a simulação mostra o valor que o organizador recebe.

### T-05.08 · Back-end · Editor · Revisar e publicar

[Card no Trello](https://trello.com/c/NLMY4VKX) · Etiquetas: Back-end, Prioridade P1, Fase 3 · Eventos, Pergunta

O front-end está no card `T-05.08 · Front-end · Editor · Revisar e publicar`.

**Como** organizador, **quero** revisar tudo, enviar para análise e ver a decisão da equipe **para** colocar o evento à venda.
**Origem:** US-04.08, US-04.09, US-05.04.

- **Quem usa:** Proprietário, Administrador, Editor
  - **Rota / app:** `organizador` `/eventos/[id]?etapa=6`
  - **Prioridade:** P1
  - **Depende de:** T-05.03 a T-05.07, T-09.02

**Contrato da API**

- **Método e rota:** `GET /org/eventos/{id}/revisao`
  - **Quem pode:** `org:eventos`
  - **Resposta:** `{ itens: [{ etapa, ok, resumo, falta? }], podeEnviar, avisos[] }`
  - **Erros:** 404
- **Método e rota:** `POST /org/eventos/{id}/envio`
  - **Quem pode:** `org:eventos`
  - **Pedido:** `{ resposta? (5–1000, obrigatória em AJUSTES) }`
  - **Resposta:** 200 `{ status: "EM_ANALISE" }`
  - **Erros:** 400 `EVENTO_INCOMPLETO` ("Falta preencher: nome, data, local, ingressos."); 400 `EVENTO_DATA_PASSADA`; 400 `ESTADO_INVALIDO`; 400 `VALIDACAO` (resposta)

**Regras:** §6.6 (envio) e §6.11; lotação > 5 mil cria pedido de Alvará/AVCB no KYC; envio leva sessões em rascunho/ajustes
junto; reenvio grava a resposta na última decisão e cria item `reenvio`; aviso se o organizador não está verificado
("Você pode publicar, mas só recebe os repasses depois da verificação.") ❓ P15.

**Eventos:** `EventoEnviadoParaAnalise` (→ fila de moderação, e-mail interno opcional).

**Critérios de aceitação**
- **Dado** rascunho sem ingressos **Quando** envio **Então** recebo "Falta preencher: ingressos."
- **Dado** evento em ajustes **Quando** envio sem resposta **Então** recebo "Conte para a equipe o que você ajustou."
- **Dado** lotação de 8.000 **Quando** envio **Então** o KYC ganha o documento "Alvará e AVCB do local".

### T-05.08 · Front-end · Editor · Revisar e publicar

[Card no Trello](https://trello.com/c/SxxMqHVY) · Etiquetas: Prioridade P1, Front-end, Fase 3 · Eventos

Depende do card `T-05.08 · Back-end · Editor · Revisar e publicar` (o contrato vem de lá).

- **Componentes:** lista de verificação por etapa (✓/!) com "Editar" que leva à etapa; prévia do card e "Abrir prévia da
  página"; faixa da última decisão ("A equipe pediu ajustes" com itens, mensagem e prazo; "Evento não aprovado." com motivo;
  "Em análise pela equipe. Você ainda pode ajustar detalhes."); campo "O que você ajustou?" quando em ajustes; botão
  "Enviar para análise" / "Reenviar"; "Apagar rascunho" (confirmação). Após enviar: volta para `/eventos` com toast
  "Enviado para análise. Você recebe um e-mail com a decisão."
- **Pacotes:** `ui`, `api`.

**Critérios de aceitação**
- **Dado** pendências **Quando** abro a etapa **Então** o botão de envio fica desativado e cada pendência leva à sua etapa.
- **Dado** o envio com sucesso **Quando** termina **Então** vou para Meus eventos e vejo o toast.

### T-09.02 · Back-end · Moderação de eventos

[Card no Trello](https://trello.com/c/tzjHglI6) · Etiquetas: Prioridade P1, Back-end, Fase 3 · Eventos, Pergunta, Decidir primeiro

O front-end está no card `T-09.02 · Front-end · Moderação de eventos`.

**Como** equipe, **quero** analisar eventos novos, edições sensíveis e reenvios **para** só publicar o que é seguro; e cancelar eventos quando preciso.
**Origem:** US-05.01, US-05.02, US-05.03, US-04.12.

- **Quem usa:** Admin (Operação)
  - **Rota / app:** `admin` `/moderacao`
  - **Prioridade:** P1
  - **Depende de:** T-05.08, RNF-22, RNF-27

**Contrato da API**

- **Método e rota:** `GET /admin/moderacao?aba=pendentes|decididos&tipo=&q=`
  - **Quem pode:** admin
  - **Resposta:** `{ itens: [{ id, tipo: NOVO|EDICAO|REENVIO, evento: { id, titulo, inicio, status }, organizador: { id, nome, status, eventosAprovados }, abertoEm, mudancas[], checagens: [{ chave, ok, texto }], risco, decisao?, decididoPor?, decididoEm? }], contagem }`
- **Método e rota:** `GET /admin/moderacao/{id}`
  - **Quem pode:** admin
  - **Resposta:** item + `evento` completo (como o editor) + prévia + histórico de decisões + resposta do organizador
  - **Erros:** 404
- **Método e rota:** `POST /admin/moderacao/{id}/decisao`
  - **Quem pode:** admin
  - **Pedido:** `{ decisao: APROVAR|AJUSTES|RECUSAR, itens: string[] (lista fechada), motivo, mensagem (≤2000), prazoDias (1–30) }`
  - **Resposta:** 200
  - **Erros:** 400 (ajustes sem item nem mensagem; recusa sem motivo); 409 `MODERACAO_JA_DECIDIDA`
- **Método e rota:** `POST /admin/moderacao/{id}/reabertura`
  - **Quem pode:** admin
  - **Pedido:** `{ motivo* }`
  - **Resposta:** 200
  - **Erros:** 400
- **Método e rota:** `POST /admin/eventos/{id}/cancelamento`
  - **Quem pode:** admin (Super-admin ❓ P18)
  - **Pedido:** `{ motivo* (10–500), reembolsar: true }`
  - **Resposta:** 202 `{ pedidosAfetados }`
  - **Erros:** 400 `ESTADO_INVALIDO`

**Regras:** §6.11 das regras; as 9 checagens automáticas (título, descrição ≥ 80 caracteres, capa, data futura, local ou
online, ingressos com preço válido, política coerente, organizador verificado, contato externo no texto) com resultado
guardado no item; aprovar: novo → publicado (sessões em análise juntas), edição/reenvio → aplica e mantém publicado; pedir
ajustes: evento → `AJUSTES` com itens, mensagem e prazo; recusar: → `RECUSADO` (fim); e-mail ao organizador em cada
decisão; uma decisão por item (bloqueio otimista); cancelar evento ❓ P4 (padrão: cancela evento e sessões, abre
reembolso integral de todos os pedidos pagos via PSP, e-mail "Evento cancelado" a compradores e titulares, invalida
ingressos, retira da vitrine).

**Dados / migrations:** `V6__moderacao.sql`: `moderacao (id, evento_id, tipo, status, mudancas jsonb, checagens jsonb, risco, decisao, itens jsonb, motivo, mensagem, prazo_dias, resposta, decidido_por, decidido_em, aberto_em, versao)`.

**Eventos:** `EventoAprovado` (→ vitrine, e-mail), `AjustesPedidos`, `EventoRecusado`, `EventoCancelado` (→ PA de reembolso em lote, e-mails, check-in).

**Como implementar:** serviço de decisão transacional; checagens como estratégia por chave (fácil acrescentar); cancelamento em job (RNF-26) que reembolsa pedido a pedido com idempotência.

**Critérios de aceitação**
- **Dado** um item novo **Quando** aprovo **Então** o evento fica publicado, aparece na vitrine em até 60 s e o organizador recebe o e-mail.
- **Dado** dois admins decidindo o mesmo item **Quando** o segundo confirma **Então** recebe 409 `MODERACAO_JA_DECIDIDA`.
- **Dado** um evento com 40 pedidos pagos **Quando** cancelo **Então** 40 reembolsos integrais são pedidos ao PSP e todos os ingressos ficam inválidos.

❓ P4, P18.

### T-09.02 · Front-end · Moderação de eventos

[Card no Trello](https://trello.com/c/qLpopp9g) · Etiquetas: Prioridade P1, Front-end, Fase 3 · Eventos

Depende do card `T-09.02 · Back-end · Moderação de eventos` (o contrato vem de lá).

- **Rota:** `admin` `/moderacao`, `/moderacao/[id]`.
- **Componentes:** abas Pendentes/Decididos; filtros por tipo (Novo, Edição, Reenvio); `SearchBox`; lista com tipo,
  evento, organizador (selo de status), aberto há; detalhe: checagens (✓/✗ com texto), "O que mudou" (antes → depois),
  resposta do organizador, prévia da página (mesmo componente do cliente), dados do organizador; ações "Aprovar", "Pedir
  ajustes" (modal: itens para marcar, mensagem, prazo em dias), "Recusar" (motivo obrigatório); em decididos, "Reabrir".
  Na ficha do evento, "Cancelar evento" (modal com motivo e aviso do impacto: N pedidos, R$ X a reembolsar; digitar o nome
  do evento para confirmar).
- **Pacotes:** `ui`, `api`.
- **Estados:** vazio "Nada para analisar agora."; conflito (toast "Outro membro da equipe já decidiu este item.").

**Critérios de aceitação**
- **Dado** "Pedir ajustes" sem item nem mensagem **Quando** confirmo **Então** o botão fica desativado.
- **Dado** a decisão salva **Quando** volto à lista **Então** o item sai de Pendentes e o contador do menu diminui.

## Fase 4 · Vitrine

### RNF-07 · App `cliente` (site público)

[Card no Trello](https://trello.com/c/TYXJXlJN) · Etiquetas: Requisito não funcional, Fase 4 · Vitrine

- **Repo:** `ticketeira-web/apps/cliente`.
- **O quê:** Next.js (App Router) com SSR, em `ingressos.com`.
- **Como implementar:** páginas públicas (`/`, `/busca`, `/evento/...`) com SSR e revalidação; checkout, pedido, meus
  ingressos e minha conta como client components com sessão (BFF leve: rotas `app/api/auth/*` guardam o token em cookie
  httpOnly); imagens com `next/image` e CDN; Node 22 em contêiner.
- **Critérios:** LCP < 2,5 s na página do evento em 4G; Lighthouse ≥ 90 em performance, acessibilidade e SEO.
- **Depende de:** RNF-06, RNF-11, RNF-13, RNF-14.

### RNF-20 · SEO

[Card no Trello](https://trello.com/c/fDMg4Sqb) · Etiquetas: Requisito não funcional, Fase 4 · Vitrine

- **Repo:** `ticketeira-web/apps/cliente`.
- **O quê:** páginas públicas encontráveis e bonitas ao compartilhar.
- **Como implementar:** `generateMetadata` (título, descrição, Open Graph com capa, Twitter card); JSON-LD `Event` com
  `offers`, `location`, `eventStatus`; `sitemap.xml` dinâmico (eventos públicos à venda); `robots.txt`; URL canônica
  `/evento/{id}/{slug}`; eventos privados com `noindex`; 404 real.
- **Critérios:** Rich Results Test do Google valida a página do evento.
- **Depende de:** RNF-07.

### T-02.01 · Back-end · Página inicial (vitrine)

[Card no Trello](https://trello.com/c/HqD13CLm) · Etiquetas: Back-end, Prioridade P2, Fase 4 · Vitrine

O front-end está no card `T-02.01 · Front-end · Página inicial (vitrine)`.

**Como** visitante, **quero** ver eventos em alta, categorias e cidades **para** descobrir o que fazer; e, se sou produtor, deixar meu contato.
**Origem:** US-06.01, US-16.01.

- **Quem usa:** Visitante, participante
  - **Rota / app:** `cliente` `/`
  - **Prioridade:** P2
  - **Depende de:** T-05.08 (eventos publicados), RNF-07, RNF-20

**Contrato da API**

- **Método e rota:** `GET /vitrine?cidade=`
  - **Quem pode:** público
  - **Resposta:** `{ emAlta: EventoCard[] (até 12), categorias: [{ nome, total }], cidades: string[], total }`
- **Método e rota:** `POST /leads/organizador`
  - **Quem pode:** público (anti-bot)
  - **Pedido:** `{ nome*, email*, telefone, produtora, tipoEvento, publico, mensagem (≤300), captcha }`
  - **Resposta:** 201
  - **Erros:** 400 `VALIDACAO`; 429

`EventoCard = { id, slug, titulo, categoria, capaUrl, cor, inicio, local ("Online" se online), cidade, organizador, aPartirDe, esgotado, emAlta, sessoes }`.

**Regras:** evento visível = publicado, público, fim + 6 h > agora, sem `serie_id`; `aPartirDe` = menor preço entre tipos
não encerrados; `esgotado` = lotação > 0 e vendidos ≥ lotação; `emAlta` = vendidos/lotação > 60%; `sessoes` = 1 + sessões
publicadas. Cache de 60 s por cidade. Lead de organizador: origem "Formulário 'Vai produzir um evento?'", temperatura
Quente, consentimento sim.

**Dados / migrations:** visão materializada ou tabela de leitura `evento_vitrine` atualizada por evento de domínio
(`EventoPublicado`, `VendasAlteradas`) para não contar vendas em cada pedido; índice por cidade e categoria.

**Eventos:** `LeadCriado`.

**Como implementar:** projeção de leitura no módulo `evento`; endpoint com cache HTTP (`Cache-Control: public, max-age=60`) e ETag; anti-bot (RNF-18) no lead.

**Critérios de aceitação**
- **Dado** um evento privado publicado **Quando** chamo `GET /vitrine` **Então** ele não vem.
- **Dado** 3 sessões publicadas **Quando** chamo **Então** o card vem uma vez com `sessoes: 3`.
- **Dado** lead sem e-mail **Quando** envio **Então** recebo 400 "Digite um e-mail válido."

### T-02.01 · Front-end · Página inicial (vitrine)

[Card no Trello](https://trello.com/c/us0HQhdD) · Etiquetas: Front-end, Prioridade P2, Fase 4 · Vitrine

Depende do card `T-02.01 · Back-end · Página inicial (vitrine)` (o contrato vem de lá).

- **Rota:** `cliente` `/` (SSR com revalidação de 60 s).
- **Componentes:** cabeçalho do site (logo, busca com lupa, Explorar, Entrar/Meus ingressos); hero "O que você quer viver
  este mês?" com busca (texto + cidade + Buscar); categorias (chips com contagem); "Em alta perto de você" (grade de
  `EventCard`, "Ver todos →"); bloco "Vai produzir um evento?" com "Começar a vender" (link para o cadastro de organizador)
  e "Falar com a equipe" (modal do lead: nome, e-mail, telefone opcional, produtora, tipo de evento, público por evento,
  "Conte rapidamente o que você produz").
- **Pacotes:** `ui` (`EventCard`, `SearchBox`), `api`, `utils` (datas, dinheiro).
- **Estados:** sem eventos na categoria ("Nenhum evento nesta categoria agora."); erro (bloco com "Tentar de novo"); lead enviado ("Recebemos! A equipe fala com você em até 1 dia útil.").
- **Comportamento:** busca vai para `/busca?q=…&cidade=…` só ao apertar Buscar/Enter.
- **Celular/computador:** 1 card por linha no celular, 2 no tablet, 4 no computador; categorias com rolagem horizontal no celular.

**Como implementar:** Server Component para a grade (dados do `GET /vitrine`), Client Component para busca e modal; metadados (RNF-20).

**Critérios de aceitação**
- **Dado** que digito "teatro" **Quando** clico na lupa **Então** vou para `/busca?q=teatro`.
- **Dado** o modal do lead **Quando** envio sem nome **Então** vejo "Informe seu nome." no campo.

### T-02.02 · Back-end · Explorar (busca e filtros)

[Card no Trello](https://trello.com/c/K7Gf5IaE) · Etiquetas: Back-end, Prioridade P2, Fase 4 · Vitrine

O front-end está no card `T-02.02 · Front-end · Explorar (busca e filtros)`.

**Como** visitante, **quero** buscar e filtrar eventos **para** achar o que procuro.
**Origem:** US-06.02.

- **Quem usa:** Visitante, participante
  - **Rota / app:** `cliente` `/busca`
  - **Prioridade:** P2
  - **Depende de:** T-02.01 (projeção da vitrine)

**Contrato da API**

- **Método e rota:** `GET /eventos`
  - **Quem pode:** público
  - **Pedido (query):** `q`, `categoria`, `cidade`, `quando` (hoje|fimdesemana|semana|mes|periodo), `de`, `ate` (AAAA-MM-DD), `preco` (gratis|ate50|meio|acima150), `online` (1|0), `ordem` (relevancia|data|preco|populares), `pagina`, `tamanho` (≤48)
  - **Resposta:** `{ eventos: EventoCard[], total, pagina, paginas, categorias: [{ nome, total }], cidades[] }`
  - **Erros:** 400 (`de` > `ate`, datas inválidas)

**Regras:** busca sem acento e sem caixa em título, subtítulo, categoria, gênero, palavras-chave, local, cidade,
organizador; todas as palavras precisam aparecer; relevância = 5 por palavra no título + 2 em gênero/palavras/categoria +
1 em local/cidade/organizador/subtítulo (desempate por vendidos); ordem padrão: relevância com `q`, data sem `q`;
"fim de semana" = sexta 18:00 a domingo 23:59 (o atual, se já é sexta a domingo); semana = 7 dias; mês = 31 dias;
faixas de preço sobre `aPartirDe`: grátis = 0, até 50 = ≤ 5.000, meio = 5.001–15.000, acima = > 15.000.

**Dados / migrations:** coluna `busca tsvector` (configuração `portuguese` + `unaccent`) na projeção, índice GIN; índices em `inicio`, `cidade`, `categoria`.

**Como implementar:** consulta com `websearch_to_tsquery` + `ts_rank` ajustado aos pesos (A título, B gênero/palavras/categoria, C local/cidade/organizador); paginação por offset (volume baixo) ou keyset.

**Critérios de aceitação**
- **Dado** `q=jazz` **Quando** busco **Então** o "Festival de Jazz ao Ar Livre" vem primeiro.
- **Dado** `q=sao paulo teatro` **Quando** busco **Então** só vêm eventos com as duas palavras (sem acento).
- **Dado** `quando=fimdesemana` numa quarta **Quando** busco **Então** vêm eventos de sexta 18:00 a domingo 23:59 seguintes.

### T-02.02 · Front-end · Explorar (busca e filtros)

[Card no Trello](https://trello.com/c/F9H2ZA1W) · Etiquetas: Front-end, Prioridade P2, Fase 4 · Vitrine

Depende do card `T-02.02 · Back-end · Explorar (busca e filtros)` (o contrato vem de lá).

- **Rota:** `cliente` `/busca` (SSR; filtros na URL, compartilháveis).
- **Componentes:** `SearchBox` (lupa; busca só no clique ou Enter; apagar tudo limpa); filtros: Quando (chips + período
  com De/Até), Preço (chips), Categoria, Cidade, Online/Presencial; ordenação (Mais relevantes, Data mais próxima, Menor
  preço, Mais vendidos); contador "N eventos"; "Limpar (N)"; grade de `EventCard`; paginação.
- **Pacotes:** `ui`, `api`, `utils`.
- **Estados:** carregando (esqueleto de cards); vazio ("Nenhum evento encontrado" + "Ver todos os eventos"); erro.
- **Celular/computador:** filtros num painel que abre por baixo ("Filtros") no celular; barra lateral fixa no computador.

**Como implementar:** filtros são estado da URL (`useSearchParams`); mudar filtro troca a URL e o servidor renderiza; `router.replace` sem rolar para o topo.

**Critérios de aceitação**
- **Dado** que digito "jazz" **Quando** não aperto Enter **Então** a lista não muda.
- **Dado** filtros aplicados **Quando** copio a URL e abro noutra aba **Então** vejo o mesmo resultado.
- **Dado** De posterior a Até **Quando** aplico **Então** vejo "A data inicial precisa ser igual ou anterior à final."

### T-02.03 · Back-end · Página do evento

[Card no Trello](https://trello.com/c/r8exRkaC) · Etiquetas: Back-end, Prioridade P1, Fase 4 · Vitrine, Pergunta

O front-end está no card `T-02.03 · Front-end · Página do evento`.

**Como** visitante, **quero** ver o evento, escolher ingressos, falar com o organizador e entrar na lista de espera **para** decidir e comprar.
**Origem:** US-06.03, US-06.04, US-09.01, US-09.02.

- **Quem usa:** Visitante, participante; organizador e admin (prévia)
  - **Rota / app:** `cliente` `/evento/[id]/[slug]`
  - **Prioridade:** P1
  - **Depende de:** T-05.03 a T-05.08, T-09.04, RNF-12, RNF-20, RNF-23

**Contrato da API**

- **Método e rota:** `GET /eventos/{id}`
  - **Quem pode:** público (publicado/encerrado); dono e admin (outros estados)
  - **Resposta:** `EventoPublico` (abaixo)
  - **Erros:** 404 `EVENTO_NAO_ENCONTRADO`
- **Método e rota:** `GET /eventos/{id}/disponibilidade?reserva=`
  - **Quem pode:** público
  - **Pedido:** token de reserva opcional
  - **Resposta:** `{ tipos: [{ id, restantes, ativo, proximo, encerrado, indisponivel }], ocupados: string[] }` (cache 5 s)
  - **Erros:** 404
- **Método e rota:** `POST /eventos/{id}/visualizacoes`
  - **Quem pode:** público
  - **Resposta:** 204 (conta 1 por visitante/30 min)
- **Método e rota:** `POST /eventos/{id}/contato`
  - **Quem pode:** público (anti-bot)
  - **Pedido:** `{ nome*, email*, mensagem* (10–1000), captcha }`
  - **Resposta:** 202
  - **Erros:** 400; 429 (3/h por IP)
- **Método e rota:** `POST /eventos/{id}/lista-espera`
  - **Quem pode:** público
  - **Pedido:** `{ email* (logado: o da conta), nome, telefone, whatsapp: bool, quantidade 1–6 }`
  - **Resposta:** 201 `{ id, posicao, email }`
  - **Erros:** 400 `EVENTO_NAO_A_VENDA`, `VALIDACAO`
- **Método e rota:** `DELETE /lista-espera/{id}?email=`
  - **Quem pode:** dono da inscrição (conta ou e-mail + assinatura do link)
  - **Resposta:** 204
  - **Erros:** 404
- **Método e rota:** `GET /eventos/{id}/minha-lista-espera`
  - **Quem pode:** participante
  - **Resposta:** `{ id, status, quantidade, posicao } | null`

`EventoPublico = { id, titulo, categoria, genero, publico, classificacao, resumo, cor, capaUrl, inicio, termino, portoes, fuso, online, local: { nome, endereco, cidade }, status, organizador: { nome, verificado, eventosRealizados }, secoes[], configuracoes: { politicaTexto, mostrarRestantes, agruparPor, transferencia, taxaComprador, visibilidade, formas[], pedeNascimento, pergunta, documentoMeia }, mapa (setores e lugares, sem planta), tipos: TipoPublico[], ocupados[], aPartirDe, esgotado, sessoes: [{ id, nome, descricao, inicio, status, esgotado, tipos: TipoPublico[] }], listaEspera: total }`.
`TipoPublico = { id, nome, descricao, setor, lote, preco, restantes?, meia, maxPorPedido, ativo, proximo, encerrado, indisponivel, fimVendas, virada }`.

**Regras de negócio**
- Disponibilidade e lotes conforme §6.9 das regras; ajustes do mapa por evento aplicados; planta de fundo nunca enviada.
- `restantes` só vem se "mostrar restantes" estiver ligado.
- Sessões: lista as publicadas/encerradas + a atual; cada uma com os seus tipos.
- Rascunho/análise/ajustes: só dono e admin (com aviso "Prévia"); para os outros, 404.
- Lista de espera: só evento publicado; uma inscrição ativa por e-mail; cria lead "Lista de espera" (Quente) se não existir.
- Contato: e-mail ao organizador com `Reply-To` do visitante; o e-mail do organizador não é exposto.

**Dados / migrations:** `lista_espera (id, evento_id, usuario_id, nome, email, telefone, whatsapp, quantidade, status, avisado_em, expira_em, criado_em)`, índice único parcial `(evento_id, lower(email)) WHERE status IN ('AGUARDANDO','AVISADO')`.

**Eventos:** `ListaEsperaInscrita`, `ContatoEnviado`.

**Como implementar**
1. Serviço `DisponibilidadeService` (módulo `evento` + leitura de vendidos do módulo `pedido` via consulta exposta), com cache curto (Caffeine, 5 s) invalidado por `VendasAlteradas`.
2. `GET /eventos/{id}` monta a resposta numa só ida ao banco por bloco (evento, tipos, sessões, mapa normalizado).
3. Lista de espera com upsert pelo índice parcial.
4. Testes: prévia 404 para estranho; lote ativo/virado; setor fechado → indisponível.

**Critérios de aceitação**
- **Dado** "Plateia 1º lote" esgotado com virada "ao esgotar" **Quando** consulto **Então** o 2º lote vem `ativo: true` e o 1º `encerrado`/esgotado.
- **Dado** um rascunho **Quando** um visitante consulta **Então** recebe 404; **Quando** o dono consulta **Então** recebe 200 com `status: "RASCUNHO"`.
- **Dado** uma inscrição ativa do mesmo e-mail **Quando** inscrevo de novo com quantidade 3 **Então** a inscrição é atualizada (mesmo `id`).

❓ P7 (prazo da vaga), P39 (limites de contato).

### T-02.03 · Front-end · Página do evento

[Card no Trello](https://trello.com/c/k3xLYF6j) · Etiquetas: Prioridade P1, Front-end, Fase 4 · Vitrine

Depende do card `T-02.03 · Back-end · Página do evento` (o contrato vem de lá).

- **Rota:** `cliente` `/evento/[id]/[slug]` (SSR; slug só para SEO; id errado → 404; slug errado → redireciona 301).
- **Componentes**
  - Topo: capa/cor, categoria, título, data por extenso com dia da semana, local com "Abrir no mapa", organizador (selo
    verificado, "N eventos realizados"), "Contato", "Evento privado · só com o link" quando privado, faixa "Prévia" para o dono.
  - Seções da página (texto, programação, atrações, perguntas, itens marcados) — componente `EventSections` do `ui`.
  - "Local": mapa dos setores (`mapa-lugares` modo visualização); tocar num setor filtra os ingressos ("Ver todos").
  - "Ingressos": agrupados **por sessão** (accordion com selo de data mês/dia/ano, nome, "Sábado · 21:00", "a partir de",
    descrição) ou **por ingresso** (um accordion por ingresso com as datas). Todos **fechados** ao abrir, exceto o que já
    tem escolha. Linha do tipo: nome, descrição, lote, preço, "restam N", Inteira/Meia com − e +, "em breve" para o próximo
    lote, "Esgotado", "Indisponível". Totais e "Continuar" (fixo no rodapé no celular). "Máximo de 6 ingressos por pedido."
    "Tem cupom? Você aplica no pagamento."
  - Esgotado: "Ingressos esgotados" + "Entrar na lista de espera" (modal: e-mail, nome, celular com DDD, "Também me avisar
    por WhatsApp", quantidade); depois "Você está na lista de espera · posição N" + "Sair da lista".
  - Política de cancelamento; Acessibilidade e meia-entrada.
  - Modal "Contato" (nome, e-mail, mensagem).
- **Pacotes:** `ui`, `mapa-lugares`, `api`, `utils`.
- **Estados:** carregando (SSR, sem esqueleto); 404 "Evento não encontrado" + "Voltar para a página inicial"; disponibilidade
  atualizada a cada 30 s e ao focar a aba; erro ao continuar (lote mudou) mostra o aviso e recarrega os tipos.
- **Comportamento:** trocar de sessão zera a escolha da outra; "Continuar" vai para `/evento/{sessaoId}/comprar?s=<escolhas>`;
  dispara `POST /visualizacoes` uma vez.
- **Celular/computador:** celular em coluna, resumo fixo no rodapé; computador com coluna de ingressos fixa à direita.

**Como implementar:** Server Component para conteúdo e SEO; Client Component para escolha de ingressos (estado local por sessão), mapa e modais; codificação das escolhas na URL (`tipoId:modalidade:qtd`).

**Critérios de aceitação**
- **Dado** a primeira visita **Quando** a página abre **Então** todos os grupos de ingressos estão fechados.
- **Dado** 2 ingressos escolhidos na sessão 19/12 **Quando** abro a sessão 20/12 e escolho 1 **Então** a escolha de 19/12 é zerada.
- **Dado** um setor tocado no mapa **Quando** clico "Ver todos" **Então** a lista volta a mostrar todos os ingressos.
- **Dado** evento esgotado **Quando** entro na lista **Então** vejo a minha posição sem recarregar a página.

## Fase 5 · Compra

### RNF-21 · Pagamentos com PSP brasileiro

[Card no Trello](https://trello.com/c/vwsdHbOo) · Etiquetas: Requisito não funcional, Fase 5 · Compra, Pergunta, Decidir primeiro

- **Repo:** `ticketeira-ms` (módulo `pagamento`).
- **O quê:** cartão (com parcelas), Pix e boleto num gateway ❓ P37.
- **Como implementar:** interface `GatewayPagamento` (criarCobrancaPix, criarBoleto, autorizarCartao, capturar, estornar,
  consultar, transferir) com adaptador do PSP escolhido e um simulador; cartão tokenizado no navegador pelo SDK do PSP
  (fora do escopo PCI, SAQ A); `Idempotency-Key` obrigatória em `POST /pedidos`, reembolsos e saques (tabela `idempotencia`,
  24 h, mesmo corpo → mesma resposta, corpo diferente → 409 `IDEMPOTENCIA_CONFLITO`); webhooks assinados (PA-04);
  antifraude do PSP com nota de risco gravada no pedido e revisão manual acima do limite ❓ P28; 3-D Secure quando o PSP pedir;
  chargeback ❓ P5; conciliação (PA-11).
- **Critérios:** suíte de cenários do simulador passa: aprovado, recusado, Pix pago, Pix expirado, boleto pago após
  expirar, estorno, chargeback, webhook duplicado e fora de ordem.
- **Depende de:** RNF-01, RNF-29.

### RNF-22 · E-mails e notificações

[Card no Trello](https://trello.com/c/zDNHjdf8) · Etiquetas: Requisito não funcional, Fase 5 · Compra, Pergunta

- **Repo:** `ticketeira-ms` (módulo `notificacao`).
- **O quê:** e-mails transacionais confiáveis e push para os apps.
- **Como implementar:** provedor SMTP/API (Amazon SES, Postmark ou similar) com domínio próprio: SPF, DKIM e DMARC
  (`p=quarantine` e depois `reject`); outbox (PA-05); modelos em T-09.08 (MJML para HTML responsivo + versão texto);
  remetente `ingressos@` e `Reply-To` conforme o caso; webhook de devoluções/reclamações; link de descadastro em marketing;
  push via FCM ❓ P34 com tabela `dispositivo (usuario_id, token, app, plataforma)`.
- **Critérios:** mail-tester ≥ 9/10; e-mail de ingresso chega em < 1 min no p95.
- **Depende de:** RNF-26.

### RNF-23 · Concorrência na venda

[Card no Trello](https://trello.com/c/oZAxU5I4) · Etiquetas: Requisito não funcional, Fase 5 · Compra, Pergunta

- **Repo:** `ticketeira-ms`.
- **O quê:** nunca vender mais do que existe nem o mesmo lugar duas vezes.
- **Como implementar:** na criação do pedido, `SELECT … FOR UPDATE` no tipo de ingresso (ordem fixa por id para evitar
  deadlock) e conferência de vendidos + reservados; lugar com índice único `(evento_id, lugar)` em `ingresso` (status
  válido) e em `reserva`; isolamento `READ COMMITTED` com bloqueios explícitos; transação curta (chamada ao PSP de cartão
  com padrão autorizar-fora/capturar-dentro ou compensação); fila virtual para picos ❓ P28.
- **Critérios:** teste de carga (k6) com 2 mil compradores para 500 ingressos → exatamente 500 vendidos, 0 lugares duplicados.
- **Depende de:** RNF-01, RNF-03.

### RNF-24 · QR assinado e validação única

[Card no Trello](https://trello.com/c/qnP7DcyP) · Etiquetas: Requisito não funcional, Fase 5 · Compra

- **Repo:** `ticketeira-ms` (módulo `ingresso`/`checkin`) e `apps/checkin`.
- **O quê:** QR impossível de falsificar e usado uma vez só.
- **Como implementar:** conteúdo do QR = token compacto assinado com Ed25519 (`v1.<ingressoId>.<eventoId>.<versao>.<assinatura>`);
  chave por evento (pública enviada ao app de check-in, privada no cofre); transferência/cancelamento incrementa `versao`;
  validação única por `UPDATE … WHERE checkin_em IS NULL`; QR só aparece após o pagamento; código curto legível (`TKT-XXXX`)
  para digitar.
- **Critérios:** QR alterado em 1 caractere → inválido offline; QR antigo após transferência → inválido.
- **Depende de:** RNF-01.

### PA-01 · Expirar reservas de lugar

[Card no Trello](https://trello.com/c/8DgmJAYi) · Etiquetas: Fase 5 · Compra, Processo automático

- **O quê:** apaga reservas de lugar vencidas para o lugar voltar a ficar livre.
- **Quando:** a cada 1 minuto. Também na leitura: a disponibilidade ignora reservas com `expira_em < agora`.
- **Regras:** reserva dura 10 min (§6.12 das regras); apagar em lotes de 1.000; publica `VendasAlteradas` por evento afetado.
- **Critérios:** **Dado** uma reserva de 10:00 **Quando** são 10:11 **Então** o lugar aparece livre na página do evento.
- **Fazer junto de:** T-03.01.

### PA-02 · Expirar pedidos Pix e boleto

[Card no Trello](https://trello.com/c/5M28BLpS) · Etiquetas: Fase 5 · Compra, Processo automático

- **O quê:** pedido pendente vencido → `EXPIRADO`; libera vagas; cancela a cobrança no PSP.
- **Quando:** a cada 1 minuto.
- **Regras:** Pix 30 min, boleto 3 dias (configurável em T-09.07); antes de expirar, consulta o PSP (se já pago, trata como
  pago — PA-04); e-mail "Seu pedido expirou" com link para o evento; cupom não é consumido.
- **Critérios:** **Dado** um Pix criado às 10:00 sem pagamento **Quando** são 10:31 **Então** o pedido está expirado e os ingressos voltaram ao estoque.
- **Fazer junto de:** T-03.01, T-03.02.

### PA-03 · Encerrar eventos

[Card no Trello](https://trello.com/c/67Rtbgzq) · Etiquetas: Fase 5 · Compra, Processo automático, Pergunta

- **O quê:** evento publicado com fim + 6 h no passado → `ENCERRADO`; agenda a liberação do repasse.
- **Quando:** a cada 15 minutos.
- **Regras:** fim = término ou início + 4 h quando não há término; sessões encerram cada uma pela sua data; publica
  `EventoEncerrado` (→ financeiro grava `libera_em = fim + 2 dias` ❓ P14; staff com validade "fim do evento" expira — PA-09).
- **Critérios:** **Dado** um evento que terminou às 23:00 **Quando** são 05:15 do dia seguinte **Então** ele está encerrado e fora da vitrine.
- **Fazer junto de:** T-05.02.

### PA-04 · Webhooks do PSP

[Card no Trello](https://trello.com/c/CGmHFCgC) · Etiquetas: Fase 5 · Compra, Processo automático, Pergunta

- **O quê:** recebe e processa as notificações do gateway: pagamento confirmado, recusado, estornado, chargeback aberto e resolvido.
- **Quando:** a cada chamada em `POST /v1/webhooks/psp` (resposta 200 rápida; processamento assíncrono pela fila interna).
- **Regras:** assinatura HMAC verificada (sem assinatura válida → 401 e alerta); idempotência pelo id do evento do PSP;
  eventos fora de ordem tratados pela máquina de estados (§6.13 das regras); pagamento de pedido expirado com vagas → pago;
  sem vagas → reembolso automático + e-mail "Não foi possível confirmar"; chargeback ❓ P5.
- **Critérios:** **Dado** o mesmo webhook recebido 3 vezes **Quando** processado **Então** os ingressos são emitidos uma vez só.
  **Dado** uma assinatura inválida **Quando** chega **Então** recebe 401 e nada muda.
- **Fazer junto de:** T-03.01, T-09.05.

### PA-05 · Envio de e-mails (outbox)

[Card no Trello](https://trello.com/c/PGSQX2Io) · Etiquetas: Fase 5 · Compra, Processo automático

- **O quê:** envia os e-mails gravados na outbox na mesma transação da ação que os gerou.
- **Quando:** contínuo (a cada 5 s), em lotes.
- **Regras:** até 6 tentativas com espera crescente (1 min, 5 min, 15 min, 1 h, 6 h); devolução definitiva marca o e-mail
  como inválido para envios de marketing; usa os modelos de T-09.08; anexos (PDF dos ingressos) gerados na hora.
- **Critérios:** **Dado** o provedor de e-mail fora do ar **Quando** volta **Então** os e-mails pendentes saem sem duplicar.
- **Fazer junto de:** T-09.08 (e todas as telas que mandam e-mail).

### T-03.01 · Back-end · Checkout

[Card no Trello](https://trello.com/c/PK53e7TN) · Etiquetas: Prioridade P1, Back-end, Fase 5 · Compra, Pergunta, Decidir primeiro

O front-end está no card `T-03.01 · Front-end · Checkout`.

**Como** comprador, **quero** escolher lugares, informar titulares, aplicar cupom e pagar **para** garantir meus ingressos.
**Origem:** US-07.01 a US-07.08.

- **Quem usa:** Visitante, participante
  - **Rota / app:** `cliente` `/evento/[id]/comprar`
  - **Prioridade:** P1
  - **Depende de:** T-02.03, T-07.02 (cupons), RNF-21, RNF-23, RNF-24, RNF-25, PA-01 a PA-04

**Contrato da API**

- **Método e rota:** `POST /reservas`
  - **Quem pode:** público
  - **Pedido:** `{ eventoId, lugares: ["plateia:C10", …] (1–6), token? }`
  - **Resposta:** 201 `{ token, expiraEm }`
  - **Erros:** 400 `EVENTO_NAO_A_VENDA`, `LIMITE_POR_PEDIDO`, `LUGAR_INVALIDO`; 409 `PEDIDO_LUGAR_OCUPADO`
- **Método e rota:** `DELETE /reservas/{token}`
  - **Quem pode:** quem tem o token
  - **Resposta:** 204
- **Método e rota:** `POST /eventos/{id}/cupons/validacao`
  - **Quem pode:** público
  - **Pedido:** `{ codigo, itens: [{ tipoId, meia }] }`
  - **Resposta:** `{ codigo, tipo, valor, desconto, valeParaTexto }`
  - **Erros:** 400 `CUPOM_INVALIDO`, `CUPOM_EXPIRADO`, `CUPOM_ESGOTADO`, `CUPOM_NAO_SE_APLICA`
- **Método e rota:** `POST /uploads/documento-meia`
  - **Quem pode:** público (anti-bot)
  - **Pedido:** multipart `arquivo` (JPG/PNG/WebP/PDF ≤ 2 MB)
  - **Resposta:** 201 `{ arquivoId, expiraEm }` (temporário 1 h)
  - **Erros:** 400 `ARQUIVO_TIPO_INVALIDO`, `ARQUIVO_GRANDE_DEMAIS`
- **Método e rota:** `GET /pagamentos/parcelas?eventoId=&valor=`
  - **Quem pode:** público
  - **Resposta:** `[{ parcelas, valorParcela, total, juros }]`
- **Método e rota:** `POST /pedidos`
  - **Quem pode:** público (anti-bot); `Idempotency-Key` obrigatório
  - **Pedido:** ver abaixo
  - **Resposta:** 201 `{ codigo, chave, status, pix?: { qrCode, copiaECola, expiraEm }, boleto?: { linhaDigitavel, pdfUrl, venceEm } }`
  - **Erros:** 400 (validações); 402 `PAGAMENTO_RECUSADO`; 403 `COMPRADOR_BLOQUEADO`; 409 `PEDIDO_LUGAR_OCUPADO`, `LOTE_MUDOU`, `INGRESSO_ESGOTADO`, `IDEMPOTENCIA_CONFLITO`; 410 `RESERVA_EXPIRADA`

Pedido de `POST /pedidos`:
```json
{
  "eventoId": 16,
  "reservaToken": "b1f…",
  "itens": [
    { "tipoId": 37, "modalidade": "INTEIRA", "lugar": "plateia:C10",
      "titular": { "nome": "Ana Souza", "email": "ana@demo.com", "cpf": "52998224725", "nascimento": "1994-05-02", "resposta": "M" } },
    { "tipoId": 37, "modalidade": "MEIA", "lugar": "plateia:C12",
      "titular": { "nome": "Carla Dias" }, "documentoMeiaId": "a4c…" }
  ],
  "cupom": "JAZZ10",
  "comprador": { "nome": "Ana Souza", "email": "ana@demo.com", "cpf": "52998224725", "telefone": "(11) 98888-1234" },
  "pagamento": { "forma": "CARTAO", "parcelas": 3, "cartaoToken": "tok_psp_…", "salvarCartao": true },
  "aceitePolitica": true,
  "ofertas": true
}
```

**Regras de negócio** (todas de §6.12–§6.15 e §5.4 das regras)
- Evento publicado; forma de pagamento ligada na plataforma e no evento; 1–6 itens; tipo ativo, não encerrado, setor aberto;
  quantidade ≤ restantes e ≤ máximo por pedido; meia só se permitida; lugar obrigatório em setor marcado, existente,
  não bloqueado, não fechado e livre (considerando reservas de outros tokens); titular com nome (e-mail/CPF válidos se
  informados; nascimento e resposta se o evento pede); documento da meia obrigatório se "enviar na compra".
- Comprador: nome, e-mail válido (logado: o da conta, ignora o enviado), CPF válido; bloqueado → 403 genérico.
- `aceitePolitica` precisa ser `true`; o texto da política é gravado no pedido.
- Cálculo: meia `round(p/2)`; cupom só nos elegíveis; taxa 10% de (subtotal − desconto) ou 0 se absorvida; total.
- Total 0 (gratuito ou cupom 100%): sem PSP, pedido nasce **pago**.
- Cartão: autoriza no PSP dentro do fluxo; aprovado → pago (emite ingressos); recusado → 402 e **rollback** (nenhum pedido).
- Pix/boleto: cria cobrança no PSP; pedido **pendente** com `expiraEm` (30 min / 3 dias).
- Reserva usada é convertida (apagada); se expirou e os lugares continuam livres, segue; se ocupados, 409.
- Chave secreta do pedido (`chave`, 32 bytes) devolvida e enviada no e-mail para acesso sem conta ❓ P24.
- Concorrência: RNF-23 (bloqueio por tipo de ingresso e por lugar na mesma transação).

**Dados / migrations:** `reserva (token, evento_id, lugar, expira_em)` com único `(evento_id, lugar)`; `pedido (id, codigo unique, chave_hash, usuario_id, evento_id, comprador_*, status, forma, parcelas, cartao_final, canal, subtotal, desconto, taxa, total, cupom_codigo, politica_texto, ofertas, risco, psp_id, reembolsado, ... , criado_em, pago_em, expira_em, versao)`; `ingresso (...)` (ver T-04.01); `idempotencia (chave, rota, hash_corpo, resposta, criado_em)`.

**Eventos:** `PedidoCriado`, `PedidoPago` (→ ingressos, e-mail, cupom +1, lead convertido, lista de espera "comprou"), `VendasAlteradas`.

**Como implementar**
1. Módulo `pedido`: `CriarPedidoService` orquestra cupom (`cupom`), disponibilidade (`evento`), pagamento (`pagamento`) e emissão (`ingresso`) numa transação; chamada ao PSP de cartão dentro de um padrão "autorizar → gravar → capturar" com compensação (estornar se o commit falhar).
2. Cálculo de preços numa classe pura (`CalculadoraPedido`) com testes de tabela (exemplos do §8 das regras).
3. Idempotência por filtro (RNF-21). Rate limit e anti-bot (RNF-18).
4. Documento da meia: upload temporário em storage privado (RNF-25), movido para definitivo ao criar o pedido.
5. Testes de concorrência: 50 threads disputando o último ingresso e o mesmo lugar → só uma vence.

**Critérios de aceitação**
- **Dado** o exemplo do §8.1 das regras **Quando** crio o pedido **Então** `subtotal 30000, desconto 3000, taxa 2700, total 29700`.
- **Dado** dois pedidos simultâneos pelo último ingresso **Quando** processados **Então** um recebe 201 e o outro 409 `INGRESSO_ESGOTADO`.
- **Dado** a mesma `Idempotency-Key` enviada duas vezes **Quando** processada **Então** só um pedido existe e as duas respostas são iguais.
- **Dado** cartão recusado **Quando** crio **Então** recebo 402 e nenhum pedido, ingresso ou uso de cupom é gravado.
- **Dado** um comprador bloqueado **Quando** crio **Então** recebo 403 "Não foi possível concluir a compra. Fale com o suporte."
- **Dado** `aceitePolitica: false` **Quando** crio **Então** recebo 400 `VALIDACAO`.

❓ P11, P13, P21, P24, P25, P28.

### T-03.01 · Front-end · Checkout

[Card no Trello](https://trello.com/c/hwKaFEOa) · Etiquetas: Prioridade P1, Front-end, Fase 5 · Compra, Pergunta

Depende do card `T-03.01 · Back-end · Checkout` (o contrato vem de lá).

- **Rota:** `cliente` `/evento/[id]/comprar?s=…` (client-side; sem SSR de dados pessoais).
- **Etapas na mesma página**
  1. **Escolha seus lugares** (se houver setor marcado): mapa `mapa-lugares` modo escolha, abas por setor, contador por
     setor; ao avançar → `POST /reservas`; contador "Reservado por 09:41" (`role="timer"`); "Recomeçar" libera e volta.
  2. **Quem vai usar cada ingresso**: um bloco por ingresso (nome*, e-mail, CPF; data de nascimento e pergunta se o evento
     pede; meia: "Documento da meia-entrada" com enviar/trocar/remover e aviso de apresentar na entrada).
  3. **Para qual e-mail enviamos seus ingressos?** (sem conta: nome, e-mail, CPF, celular; "Já tem conta? Entrar"; logado:
     "Os ingressos ficam salvos na sua conta (e-mail)").
  4. **Forma de pagamento**: Pix, Cartão (número, nome impresso, validade MM/AA, código; parcelas com valores; "Salvar
     cartão para próximas compras" se logado; cartão salvo como opção), Boleto. Só as formas do evento.
  5. **Resumo** (fixo à direita no computador, recolhível no celular): itens, cupom ("Aplicar", "vale para…"), subtotal,
     desconto, taxa de serviço, total; "Li e aceito a política de cancelamento do evento: …" (obrigatório); "Quero receber
     ofertas deste evento e do organizador" (desmarcado); botão "Pagar R$ 297,00".
- **Pacotes:** `ui`, `mapa-lugares`, `api`, `auth`, `utils` (CPF, máscaras, dinheiro); SDK do PSP para tokenizar o cartão
  (dados do cartão nunca vão à nossa API).
- **Estados:** carregando evento; reserva expirada (modal "Sua reserva expirou" + "Escolher de novo"); lugar ocupado (destaca
  o lugar e pede outro); lote mudou (volta à página do evento com aviso); pagamento recusado (mensagem no bloco de cartão,
  mantém os dados); enviando (botão com "Processando…", bloqueado contra duplo clique; a mesma `Idempotency-Key` é reusada
  em novas tentativas do mesmo envio); sucesso → `/pedido/{codigo}?chave=…`.
- **Textos:** mensagens da API nos campos; "Nenhum ingresso escolhido." se a URL vier vazia; "Alterar ingressos" volta à página do evento.
- **Celular/computador:** etapas empilhadas; botão de pagar fixo no rodapé no celular.

**Como implementar**
1. Estado do checkout num store local (Zustand) por evento; nada é guardado depois de sair (o carrinho salvo foi removido do protótipo ❓ P3).
2. Validação com schema compartilhado (Zod) gerado/espelhado das regras da API.
3. Tokenização do cartão com o SDK do PSP no `onSubmit`; `Idempotency-Key` gerada uma vez por tentativa de compra.
4. Ao sair da página (Recomeçar/voltar) chama `DELETE /reservas/{token}`.

**Critérios de aceitação**
- **Dado** um titular sem nome **Quando** clico Pagar **Então** o campo fica marcado com "Informe o nome do participante 2." e a página rola até ele.
- **Dado** a política não aceita **Quando** olho o botão **Então** ele está desativado com a orientação.
- **Dado** duplo clique em Pagar **Quando** a rede está lenta **Então** só um pedido é criado.
- **Dado** que a reserva acabou **Quando** o contador chega a 0 **Então** aparece o modal "Sua reserva expirou".
- **Dado** um cupom só de meia e só inteiras escolhidas **Quando** aplico **Então** vejo a mensagem da API abaixo do campo.

### T-03.02 · Back-end · Pedido

[Card no Trello](https://trello.com/c/JeHkMGAm) · Etiquetas: Prioridade P1, Back-end, Fase 5 · Compra

O front-end está no card `T-03.02 · Front-end · Pedido`.

**Como** comprador, **quero** acompanhar o pedido, pagar o Pix/boleto, ver os ingressos e adicionar à agenda **para** concluir e guardar a compra.
**Origem:** US-07.07, US-07.09.

- **Quem usa:** Comprador (com ou sem conta)
  - **Rota / app:** `cliente` `/pedido/[codigo]`
  - **Prioridade:** P1
  - **Depende de:** T-03.01, RNF-21, RNF-24

**Contrato da API**

- **Método e rota:** `GET /pedidos/{codigo}?chave=`
  - **Quem pode:** dono (conta) ou quem tem a chave; admin
  - **Resposta:** `{ pedido: { codigo, status, forma, parcelas, cartaoFinal, subtotal, desconto, taxa, total, cupom, comprador: { nome, email }, naConta, criadoEm, pagoEm, expiraEm, pix?, boleto? }, evento: { id, titulo, inicio, local, endereco, cidade, cor }, ingressos: [{ id, codigo, tipo, modalidade, preco, lugar, titular, cpfMascarado, qr? }] }`
  - **Erros:** 404 (sem chave válida ou não existe)
- **Método e rota:** `POST /pedidos/{codigo}/cancelamento?chave=`
  - **Quem pode:** dono ou chave
  - **Resposta:** 200
  - **Erros:** 400 `PEDIDO_NAO_PENDENTE`
- **Método e rota:** `GET /pedidos/{codigo}/agenda.ics?chave=`
  - **Quem pode:** dono ou chave
  - **Resposta:** `text/calendar`
  - **Erros:** 404
- **Método e rota:** `GET /ingressos/{id}/pdf?chave=`
  - **Quem pode:** dono do pedido, titular, chave
  - **Resposta:** `application/pdf`
  - **Erros:** 404; 400 se não pago
- **Método e rota:** `GET /pedidos/{codigo}/eventos` (SSE)
  - **Quem pode:** dono ou chave
  - **Resposta:** stream `status`

**Regras:** QR só para pedido **pago**; antes disso `qr: null` ("QR code liberado após o pagamento"); comparar a chave
por hash em tempo constante; cancelar só pendente (libera vagas, cancela cobrança no PSP); ambiente sandbox permite
"Simular pagamento" (`POST /sandbox/pedidos/{codigo}/pagamento`, desligado em produção); SSE/polling notifica quando o
webhook confirma.

**Dados / migrations:** nenhum novo (usa `pedido`, `ingresso`).

**Eventos:** `PedidoCancelado`, `VendasAlteradas`.

**Como implementar:** consulta de leitura com projeção; `.ics` com `VEVENT` (fuso do evento); PDF gerado no back (biblioteca de PDF + QR) ou no front a partir do QR assinado; SSE com fallback para polling de 5 s.

**Critérios de aceitação**
- **Dado** o código sem chave e sem login **Quando** consulto **Então** recebo 404.
- **Dado** um pedido pendente **Quando** o webhook confirma **Então** quem está na página recebe o novo status em até 5 s.
- **Dado** um pedido pago **Quando** tento cancelar **Então** recebo 400 `PEDIDO_NAO_PENDENTE`.

### T-03.02 · Front-end · Pedido

[Card no Trello](https://trello.com/c/AFrxdjpn) · Etiquetas: Prioridade P1, Front-end, Fase 5 · Compra

Depende do card `T-03.02 · Back-end · Pedido` (o contrato vem de lá).

- **Rota:** `cliente` `/pedido/[codigo]?chave=` (a chave fica só no fragmento/sessão após o primeiro acesso, não em links compartilhados).
- **Componentes:** status ("Compra confirmada!", "Aguardando pagamento", "Expirado", "Cancelado"); Pix: QR, "Copiar código",
  contador; boleto: linha digitável ("Copiar linha digitável"), PDF, vencimento; ingressos (cards com titular, lugar, QR
  quando pago, "Ver PDF"); resumo de valores (subtotal, desconto, taxa de serviço, total, forma/parcelas); "Adicionar à
  agenda"; "Ir para Meus ingressos" (logado) ou "Crie uma conta com este e-mail para ver seus ingressos"; "Cancelar pedido"
  (pendente); em sandbox, faixa "Ambiente de teste." com "Simular pagamento".
- **Pacotes:** `ui`, `api`, `utils`.
- **Estados:** carregando; 404 "Pedido não encontrado"; expirado com "Ver ingressos disponíveis" (volta ao evento).
- **Celular/computador:** QR grande no celular; no computador, QR e instruções lado a lado.

**Como implementar:** assina SSE ao abrir com pedido pendente; ao receber `PAGO`, recarrega e mostra confetti discreto (respeitando `prefers-reduced-motion`).

**Critérios de aceitação**
- **Dado** um Pix pendente **Quando** clico "Copiar código" **Então** vejo "Código copiado."
- **Dado** que o pagamento é confirmado **Quando** estou na página **Então** o status muda sem recarregar.

## Fase 6 · Pós-compra e suporte

### T-04.01 · Back-end · Meus ingressos

[Card no Trello](https://trello.com/c/WCq5VnPe) · Etiquetas: Prioridade P1, Back-end, Fase 6 · Pós-compra e suporte, Pergunta, Decidir primeiro

O front-end está no card `T-04.01 · Front-end · Meus ingressos`.

**Como** participante, **quero** ver meus ingressos, transferir, pedir reembolso e acompanhar listas de espera **para** gerir minhas compras.
**Origem:** US-08.01, US-08.02, US-08.03, US-09.02 (e lembrete US-08.05 via PA-06).

- **Quem usa:** Participante
  - **Rota / app:** `cliente` `/meus-ingressos`
  - **Prioridade:** P1
  - **Depende de:** T-03.01, RNF-24

**Contrato da API**

- **Método e rota:** `GET /me/ingressos?periodo=proximos|passados`
  - **Quem pode:** participante
  - **Resposta:** `[{ id, codigo, modalidade, preco, lugar, setor, titular, cpfTitular, pedido: { codigo, status, forma, total, taxa }, evento: { id, titulo, inicio, local, endereco, cidade, cor }, usado, transferidoDe, qr?, podeTransferir, podeReembolsar, reembolsoNoPrazo, prazoReembolsoAte, politicaTexto }]`
  - **Erros:** 401
- **Método e rota:** `GET /me/listas-espera`
  - **Quem pode:** participante
  - **Resposta:** `[{ id, eventoId, titulo, inicio, quantidade, status, posicao }]`
- **Método e rota:** `POST /me/ingressos/{id}/transferencia`
  - **Quem pode:** dono do pedido
  - **Pedido:** `{ nome* (2+ palavras), email*, cpf? }`
  - **Resposta:** 200 `{ novoCodigo }`
  - **Erros:** 404; 400 `TRANSFERENCIA_NAO_PERMITIDA`, `VALIDACAO`
- **Método e rota:** `POST /me/pedidos/{codigo}/reembolso`
  - **Quem pode:** dono do pedido; `Idempotency-Key`
  - **Pedido:** `{ motivo* (5–500) }`
  - **Resposta:** 200
  - **Erros:** 404; 400 `PEDIDO_NAO_PAGO`, `VALIDACAO`

**Regras de negócio**
- Lista ingressos de pedidos da conta **e** ingressos cujo titular tem o e-mail da conta (pago, reembolso pedido, reembolsado, pendente).
- `podeTransferir` = dono do pedido, pedido pago, não usado, evento futuro, transferência ligada (❓ P23 prazo mínimo).
- `podeReembolsar` = dono, pago, evento futuro, sem reembolso; `reembolsoNoPrazo` pela política (§6.10): 7d → pago há ≤ N dias e > 48 h para o evento; 48h → > 48 h; nenhum → falso.
- Transferência: novo código (`…-T57`), novo QR (o anterior fica inválido), titular novo, `transferido_de`, histórico, e-mail ao novo titular; auditoria.
- Pedido de reembolso: status `REEMBOLSO_PEDIDO`, motivo, data; e-mail ao comprador; contador para o organizador e fila do admin.

**Dados / migrations:** `ingresso (id, pedido_id, evento_id, tipo_id, codigo unique, qr_versao, modalidade, preco, lugar, titular_nome, titular_email, titular_cpf, titular_telefone, camiseta, respostas jsonb, documento_meia_id, observacao, checkin_em, checkin_por, portao, transferido_de, status)`; `ingresso_historico (id, ingresso_id, texto, autor, criado_em)`.

**Eventos:** `IngressoTransferido` (invalida QR na lista offline do check-in), `ReembolsoPedido`.

**Como implementar:** consultas de leitura no módulo `ingresso`; transferência transacional com `UPDATE … WHERE status = 'VALIDO' AND checkin_em IS NULL`; QR assinado novo (RNF-24).

**Critérios de aceitação**
- **Dado** um ingresso usado **Quando** transfiro **Então** recebo 400 `TRANSFERENCIA_NAO_PERMITIDA`.
- **Dado** ingresso de outro pedido **Quando** transfiro **Então** recebo 404.
- **Dado** uma transferência **Quando** o QR antigo é validado no check-in **Então** o resultado é `invalido`.
- **Dado** um pedido pago há 3 dias com política 7 dias e evento em 20 dias **Quando** listo **Então** `reembolsoNoPrazo: true`.

❓ P23, P11.

### T-04.01 · Front-end · Meus ingressos

[Card no Trello](https://trello.com/c/e5u10VzQ) · Etiquetas: Prioridade P1, Front-end, Fase 6 · Pós-compra e suporte

Depende do card `T-04.01 · Back-end · Meus ingressos` (o contrato vem de lá).

- **Rota:** `cliente` `/meus-ingressos` (exige login; abas Próximos, Passados, Listas de espera; perfil em `/minha-conta`).
- **Componentes:** cards por evento com os ingressos (titular, lugar, modalidade, QR grande ao tocar, código, PDF);
  selos "Usado", "Transferido de X", "Aguardando pagamento. Comprar agora"; ações "Transferir" (modal: nome completo de
  quem vai, e-mail, CPF opcional, aviso de que o QR atual deixa de valer) e "Pedir reembolso deste pedido" (modal: política,
  "Prazo para pedir até dd/mm", "Dentro/Fora do prazo", motivo, taxa de serviço explicada, "Enviar pedido"); listas de espera
  com posição e "Sair da lista"; vazio "Nenhum ingresso." + "Descobrir eventos".
- **Pacotes:** `ui`, `api`, `auth`, `utils`.
- **Estados:** carregando (esqueleto); vazio; erro; ações com toast de sucesso ("Ingresso transferido para Pedro.").
- **Celular/computador:** QR em tela cheia no celular com brilho máximo sugerido; lista em grade no computador.

**Como implementar:** React Query para a lista; mutações com invalidação; modais acessíveis do `ui`.

**Critérios de aceitação**
- **Dado** um ingresso pago **Quando** toco no QR **Então** ele abre em tela cheia.
- **Dado** a transferência concluída **Quando** a lista recarrega **Então** o ingresso mostra o novo titular e o novo código.
- **Dado** um pedido fora do prazo **Quando** abro o reembolso **Então** vejo "Fora do prazo" e ainda posso enviar.

### T-01.03 · Back-end · Perfil, privacidade e cartão salvo

[Card no Trello](https://trello.com/c/3TdubLKl) · Etiquetas: Back-end, Fase 6 · Pós-compra e suporte, Prioridade P3, Pergunta, Decidir primeiro

O front-end está no card `T-01.03 · Front-end · Perfil, privacidade e cartão salvo`.

**Como** participante, **quero** manter meus dados, preferências e cartão salvo e exercer meus direitos LGPD **para** controlar minha conta.
**Origem:** US-01.05, US-01.06, US-08.04.

- **Quem usa:** Participante
  - **Rota / app:** `cliente` `/minha-conta`
  - **Prioridade:** P3
  - **Depende de:** T-01.01, RNF-21, RNF-28

**Contrato da API**

- **Método e rota:** `PATCH /me`
  - **Quem pode:** participante
  - **Pedido:** `{ nome (2+ palavras, ≤120), telefone (≤30), generos: string[] (lista fechada), marketing: bool }`
  - **Resposta:** 200 perfil
  - **Erros:** 400 `VALIDACAO`
- **Método e rota:** `GET /me/cartao`
  - **Quem pode:** participante
  - **Resposta:** `{ final, nome, validade } | null`
- **Método e rota:** `DELETE /me/cartao`
  - **Quem pode:** participante
  - **Resposta:** 204
- **Método e rota:** `POST /me/exportacao`
  - **Quem pode:** participante
  - **Resposta:** 202 `{ pedidoId }` (link por e-mail)
  - **Erros:** 429 (1 por dia)
- **Método e rota:** `POST /me/exclusao`
  - **Quem pode:** participante
  - **Pedido:** `{ confirmacao: "EXCLUIR" }`
  - **Resposta:** 202
  - **Erros:** 400

**Regras:** nome e sobrenome; gêneros da lista; `marketing` atualiza o lead (evento `ConsentimentoAlterado`); e-mail e CPF
não mudam aqui (e-mail muda no Keycloak com verificação); remover cartão apaga o token no PSP; exportação gera JSON
(perfil, pedidos, ingressos, listas de espera, consentimentos) com link de 24 h; exclusão: cancela inscrições, anonimiza
dados pessoais, desativa no Keycloak, mantém registros fiscais pelo prazo ❓ P26; auditoria.

**Dados / migrations:** `cartao_salvo (usuario_id, psp_token, final, nome, validade)`; `pedido_titular_dados (id, usuario_id, tipo, status, arquivo_id, criado_em)`.

**Eventos:** `ConsentimentoAlterado`, `UsuarioExcluido` (consumidos por `lead`, `pedido`, `ingresso`).

**Como implementar:** endpoints simples no módulo `identidade`; exportação e exclusão como jobs (RNF-26) com e-mail ao fim.

**Critérios de aceitação**
- **Dado** gêneros `["Rock"]` **Quando** salvo **Então** recebo 400 (gênero fora da lista).
- **Dado** exclusão pedida **Quando** o job roda **Então** nome e e-mail ficam anonimizados nos pedidos e a conta não entra mais.

❓ P26.

### T-01.03 · Front-end · Perfil, privacidade e cartão salvo

[Card no Trello](https://trello.com/c/jo5BYNgb) · Etiquetas: Front-end, Fase 6 · Pós-compra e suporte, Prioridade P3

Depende do card `T-01.03 · Back-end · Perfil, privacidade e cartão salvo` (o contrato vem de lá).

- **Rota:** `cliente` `/minha-conta` (aba de Meus ingressos no protótipo).
- **Campos:** nome completo, telefone, e-mail (só leitura, com "alterar no login"), "O que você curte?" (chips de gêneros),
  "Quero receber novidades e ofertas por e-mail"; cartão "final 4242 · 12/29" com "Remover"; "Baixar meus dados";
  "Excluir conta" (modal com digitar EXCLUIR e aviso sobre ingressos futuros).
- **Pacotes:** `ui`, `api`, `auth`.
- **Estados:** carregando; salvo ("Dados salvos."); erro de campo; sem cartão ("Nenhum cartão salvo").
- **Celular/computador:** seções empilhadas; no computador, 2 colunas.

**Como implementar:** formulário controlado com validação; ações destrutivas com modal de confirmação.

**Critérios de aceitação**
- **Dado** que removo o cartão **Quando** confirmo **Então** ele some e o checkout não o oferece mais.
- **Dado** que peço exclusão sem digitar EXCLUIR **Quando** confirmo **Então** o botão fica desativado.

### T-09.05 · Back-end · Pedidos, reembolsos e chargebacks

[Card no Trello](https://trello.com/c/H5sAKRfh) · Etiquetas: Prioridade P1, Back-end, Fase 6 · Pós-compra e suporte, Pergunta, Decidir primeiro

O front-end está no card `T-09.05 · Front-end · Pedidos, reembolsos e chargebacks`.

**Como** suporte, **quero** buscar pedidos, tratar reembolsos e chargebacks, corrigir dados e bloquear compradores **para** atender e proteger a plataforma.
**Origem:** US-15.01 a US-15.06, US-17.04.

- **Quem usa:** Admin (Operação, Financeiro)
  - **Rota / app:** `admin` `/pedidos`, `/pedidos/[codigo]`
  - **Prioridade:** P1
  - **Depende de:** T-03.01, T-04.01, RNF-21, RNF-27

**Contrato da API**

- **Método e rota:** `GET /admin/pedidos?aba=todos|reembolsos|chargebacks&status=&q=&de=&ate=&pagina=`
  - **Quem pode:** admin
  - **Resposta:** `{ pedidos: [{ codigo, status, comprador, email, evento, total, forma, criadoEm, risco }], contagem, total }`
- **Método e rota:** `GET /admin/pedidos/{codigo}`
  - **Quem pode:** admin
  - **Resposta:** pedido completo + ingressos + pagamentos (eventos do PSP) + histórico + notas + comprador: `{ pedidos, gasto, reembolsos, chargebacks, bloqueado }`
  - **Erros:** 404
- **Método e rota:** `POST /admin/pedidos/{codigo}/reembolso`
  - **Quem pode:** admin; `Idempotency-Key`
  - **Pedido:** `{ tipo: TOTAL|PARCIAL, valor? , ingressos?: [id], devolverTaxa: bool, motivo* }`
  - **Resposta:** 200 `{ reembolsado, status }`
  - **Erros:** 400 `REEMBOLSO_VALOR_INVALIDO`; 400 `ESTADO_INVALIDO`; 502 `PSP_INDISPONIVEL`
- **Método e rota:** `POST /admin/pedidos/{codigo}/reembolso/recusa`
  - **Quem pode:** admin
  - **Pedido:** `{ motivo* }`
  - **Resposta:** 200 (volta a pago)
  - **Erros:** 400
- **Método e rota:** `POST /admin/pedidos/{codigo}/chargeback/evidencias`
  - **Quem pode:** admin
  - **Pedido:** multipart arquivos + `{ texto }`
  - **Resposta:** 202
  - **Erros:** 400 `CHARGEBACK_PRAZO_ENCERRADO`
- **Método e rota:** `PATCH /admin/pedidos/{codigo}`
  - **Quem pode:** admin
  - **Pedido:** `{ comprador: { nome, email, telefone }, ingressos: [{ id, titular }] }`
  - **Resposta:** 200
  - **Erros:** 400
- **Método e rota:** `POST /admin/pedidos/{codigo}/reenvio`
  - **Quem pode:** admin
  - **Resposta:** 202
- **Método e rota:** `POST /admin/compradores/bloqueio` / `DELETE …`
  - **Quem pode:** admin
  - **Pedido:** `{ email, cpf?, motivo* }`
  - **Resposta:** 200
  - **Erros:** 400

**Regras:** §6.13 e §8.3 das regras; reembolso parcial por ingressos ou valor (≤ total − já reembolsado), taxa devolvida
conforme ❓ P11; total → pedido `REEMBOLSADO`, ingressos inválidos, vagas liberadas; parcial → ingressos escolhidos inválidos;
lançamento negativo no financeiro do organizador; chargeback ❓ P5 (padrão: aberto por webhook, ingressos invalidados,
desconto no repasse, evidências em até 7 dias, resultado por webhook: ganho → volta a pago, perdido → fica chargeback);
bloqueio por e-mail e CPF, mensagem genérica na compra; tudo na auditoria.

**Dados / migrations:** `reembolso (id, pedido_id, valor, taxa_devolvida, ingressos jsonb, motivo, psp_id, status, autor, criado_em)`; `chargeback (id, pedido_id, psp_id, valor, motivo_psp, prazo_evidencia, status, evidencias jsonb, resultado, criado_em)`; `comprador_bloqueado (id, email, cpf, motivo, autor, criado_em)`.

**Eventos:** `PedidoReembolsado`, `ReembolsoRecusado`, `ChargebackAberto`, `ChargebackResolvido` (→ financeiro, check-in, e-mails).

**Critérios de aceitação**
- **Dado** o exemplo do §8.3 das regras **Quando** reembolso 1 de 3 ingressos com taxa proporcional **Então** o valor é 5940.
- **Dado** a mesma `Idempotency-Key` **Quando** reenviada **Então** o PSP recebe um só estorno.
- **Dado** o PSP fora do ar **Quando** reembolso **Então** recebo 502 e o pedido continua "reembolso pedido".

❓ P5, P11.

### T-09.05 · Front-end · Pedidos, reembolsos e chargebacks

[Card no Trello](https://trello.com/c/wAWutT6E) · Etiquetas: Prioridade P1, Front-end, Fase 6 · Pós-compra e suporte

Depende do card `T-09.05 · Back-end · Pedidos, reembolsos e chargebacks` (o contrato vem de lá).

- **Rotas:** `admin` `/pedidos`, `/pedidos/[codigo]`.
- **Componentes:** abas Todos, Reembolsos pedidos (N), Chargebacks (N); filtros de status e período; `SearchBox` (código,
  e-mail, CPF, nome); tabela; ficha: resumo e valores, ingressos (titular, lugar, status), linha do tempo de pagamento
  (eventos do PSP), comprador (outros pedidos, gasto, reembolsos, chargebacks, "Bloquear comprador"), motivo do pedido de
  reembolso, "Reembolsar" (modal: total/parcial, escolher ingressos ou valor, "Devolver taxa de serviço", motivo, prévia do
  valor), "Recusar reembolso", "Enviar evidências" (com prazo), "Corrigir dados", "Reenviar ingressos", notas internas.
- **Pacotes:** `ui`, `api`, `utils`.

**Critérios de aceitação**
- **Dado** reembolso parcial **Quando** escolho 1 ingresso **Então** a prévia mostra o valor calculado antes de confirmar.
- **Dado** um chargeback com prazo vencido **Quando** abro **Então** "Enviar evidências" está desativado com a data limite.

### PA-12 · Reembolso em lote de evento cancelado

[Card no Trello](https://trello.com/c/55K1DkPt) · Etiquetas: Fase 6 · Pós-compra e suporte, Processo automático, Pergunta, Decidir primeiro

- **O quê:** reembolsa todos os pedidos pagos de um evento cancelado pela equipe.
- **Quando:** ao receber `EventoCancelado`; processa em lotes de 50 com pausa para respeitar o limite do PSP.
- **Regras:** reembolso integral com taxa ❓ P4; idempotência por pedido; falhas ficam em "reembolso pendente" para
  tratamento manual em T-09.05; e-mail "Evento cancelado" com valor e prazo do estorno.
- **Critérios:** **Dado** 300 pedidos pagos **Quando** o job termina **Então** 300 reembolsos existem e o job pode ser rodado de novo sem duplicar.
- **Fazer junto de:** T-09.02.

## Fase 7 · Check-in

### RNF-10 · App `checkin` (PWA offline)

[Card no Trello](https://trello.com/c/cxFpc5DQ) · Etiquetas: Requisito não funcional, Fase 7 · Check-in, Pergunta, Decidir primeiro

- **Repo:** `ticketeira-web/apps/checkin`.
- **O quê:** PWA instalável em `checkin.ingressos.com` que funciona sem internet ❓ P19, P20.
- **Como implementar:** Vite + `vite-plugin-pwa` (Workbox); IndexedDB (Dexie) com a lista do evento e a fila de leituras;
  verificação da assinatura do QR no aparelho (Web Crypto, chave pública do evento); sincronização em segundo plano e ao
  voltar a rede; Wake Lock; câmera com BarcodeDetector + fallback (`zxing`).
- **Critérios:** com o modo avião ligado, valida 100 QRs seguidos e sincroniza todos ao voltar a rede sem duplicar.
- **Depende de:** RNF-06, RNF-24.

### T-07.03 · Back-end · Check-in e equipe de portaria

[Card no Trello](https://trello.com/c/7WVKQCCX) · Etiquetas: Back-end, Prioridade P2, Fase 7 · Check-in, Pergunta

O front-end está no card `T-07.03 · Front-end · Check-in e equipe de portaria`.

**Como** organizador, **quero** configurar o check-in, gerir a equipe da portaria e acompanhar as entradas **para** organizar o acesso ao evento.
**Origem:** US-10.01, US-10.02, US-10.05.

- **Quem usa:** Proprietário, Administrador, Editor, Somente check-in
  - **Rota / app:** `organizador` `/checkin`
  - **Prioridade:** P2
  - **Depende de:** T-05.02, RNF-22

**Contrato da API**

- **Método e rota:** `GET /org/eventos/{id}/checkin`
  - **Quem pode:** `org:checkin`
  - **Resposta:** `{ evento: { id, titulo, inicio, local, codigo, aprovarAparelhos }, estatisticas: { total, entraram, porPortao: [{ portao, total }], invalidas }, equipe: Staff[], pedidos: Staff[], portoes[] }`
  - **Erros:** 404
- **Método e rota:** `POST /org/eventos/{id}/checkin/codigo`
  - **Quem pode:** `org:checkin`
  - **Resposta:** 200 `{ codigo }`
  - **Erros:** 404
- **Método e rota:** `PATCH /org/eventos/{id}/checkin`
  - **Quem pode:** `org:checkin`
  - **Pedido:** `{ aprovarAparelhos }`
  - **Resposta:** 200
  - **Erros:** 404
- **Método e rota:** `POST /org/eventos/{id}/staff`
  - **Quem pode:** `org:checkin`
  - **Pedido:** `{ nome*, contato* (e-mail ou celular ≥10 dígitos), papel: PORTARIA|SUPERVISOR, portao, escopo: EVENTO|TODOS, validade: FIM_EVENTO|FIM_DIA|ATE_REMOVER }`
  - **Resposta:** 201
  - **Erros:** 400; 409 "Essa pessoa já está na equipe."
- **Método e rota:** `PUT /org/staff/{id}`
  - **Quem pode:** `org:checkin`
  - **Pedido:** idem
  - **Resposta:** 200
  - **Erros:** 404
- **Método e rota:** `POST /org/staff/{id}/pausa` / `/ativacao`
  - **Quem pode:** `org:checkin`
  - **Resposta:** 200 `{ status }`
  - **Erros:** 404
- **Método e rota:** `POST /org/staff/{id}/aprovacao` / `/recusa`
  - **Quem pode:** `org:checkin`
  - **Resposta:** 200
  - **Erros:** 404
- **Método e rota:** `POST /org/staff/{id}/convite`
  - **Quem pode:** `org:checkin`
  - **Resposta:** 202
  - **Erros:** 404
- **Método e rota:** `DELETE /org/staff/{id}`
  - **Quem pode:** `org:checkin`
  - **Resposta:** 204
  - **Erros:** 404

`Staff = { id, nome, contato, papel, portao, escopo, validade, status, aparelhos: [{ nome, ultimoUso }], ultimoUso }`.

**Regras:** §6.17; novo código `XX-NNNN` (letras do título + aleatório) e derruba tokens de quem não está ativo; pausar
revoga todos os tokens; convite por e-mail (se o contato é e-mail) com código e link; validade ❓ P9; estatísticas
atualizadas por eventos de leitura (RNF-24).

**Dados / migrations:** `V8__checkin.sql`: `staff (id, organizador_id, evento_id, nome, contato, papel, portao, escopo, validade, status, criado_em)`; `staff_token (hash, staff_id, aparelho, criado_em, expira_em, revogado_em)`; `leitura_checkin (id, evento_id, ingresso_id, codigo_lido, resultado, staff_id, portao, lido_em, recebido_em, id_local)`.

**Eventos:** `StaffConvidado`, `AcessoStaffRevogado`.

**Critérios de aceitação**
- **Dado** um código novo **Quando** gerado **Então** tokens de staff "convidado" ou "pedido" deixam de valer e os ativos continuam.
- **Dado** pausar Lúcia com 2 aparelhos **Quando** confirmo **Então** os 2 tokens são revogados.
- **Dado** um "Somente check-in" **Quando** chama estes endpoints **Então** recebe 200.

❓ P9, P19.

### T-07.03 · Front-end · Check-in e equipe de portaria

[Card no Trello](https://trello.com/c/9N089JZz) · Etiquetas: Front-end, Prioridade P2, Fase 7 · Check-in

Depende do card `T-07.03 · Back-end · Check-in e equipe de portaria` (o contrato vem de lá).

- **Rota:** `organizador` `/checkin?evento=`.
- **Componentes:** seletor de evento (só à venda/encerrados recentes; vazio "Nenhum evento à venda"); "Acesso ao app de
  check-in": código grande, "Gerar novo código" (confirmação), "Aprovar novos aparelhos" (switch), "Abrir app de check-in",
  instrução "A pessoa abre checkin.ingressos.com, digita o código e o e-mail/celular"; "Pedindo acesso agora" (Aprovar /
  Recusar); "Equipe" (lista com papel, portão, status, aparelhos, último uso; Editar, Pausar/Ativar, Reenviar convite,
  Remover; "Adicionar pessoa": nome, e-mail ou celular, papel, portão "Todos os portões", escopo "Só este evento / Todos os
  meus eventos", validade "Fim do evento / Fim do dia / Até eu remover"; vazio "Ninguém na equipe ainda."); "Entradas no
  evento": entraram/total, por portão, "Tentativas inválidas"; atualiza a cada 15 s.
- **Pacotes:** `ui`, `api`.
- **Celular/computador:** pensado para uso no celular do organizador durante o evento (cards empilhados).

**Critérios de aceitação**
- **Dado** um pedido de acesso **Quando** aprovo **Então** ele sai de "Pedindo acesso" e aparece na equipe como ativo.
- **Dado** a tela aberta **Quando** alguém entra na portaria **Então** o contador sobe em até 15 s.

### T-10.01 · Back-end · Entrar na portaria

[Card no Trello](https://trello.com/c/Gsu1mks9) · Etiquetas: Prioridade P1, Back-end, Fase 7 · Check-in, Pergunta

O front-end está no card `T-10.01 · Front-end · Entrar na portaria`.

**Como** pessoa da portaria, **quero** entrar com o código do evento e o meu contato **para** validar ingressos sem criar conta.
**Origem:** US-10.03.

- **Quem usa:** Staff (portaria, supervisor)
  - **Rota / app:** `checkin` `/`
  - **Prioridade:** P1
  - **Depende de:** T-07.03, RNF-10, RNF-18

**Contrato da API**

- **Método e rota:** `POST /checkin/sessoes`
  - **Quem pode:** público (rate limit 10/min por IP e por código)
  - **Pedido:** `{ codigo* (XX-NNNN), contato* , nome? (obrigatório se desconhecido), aparelho (nome do navegador) }`
  - **Resposta:** 201 `{ token, staff: { nome, papel, portao }, eventos: [{ id, titulo, inicio, local }], expiraEm }` ou 202 `{ status: "PEDIDO", mensagem }`
  - **Erros:** 400 `CHECKIN_CODIGO_INVALIDO`; 403 `CHECKIN_ACESSO_PAUSADO`; 403 `CHECKIN_ACESSO_EXPIRADO`; 400 `VALIDACAO` ("Informe seu nome para pedir acesso.")
- **Método e rota:** `GET /checkin/sessoes/atual`
  - **Quem pode:** staff
  - **Resposta:** idem 201 (verifica se continua válido)
  - **Erros:** 401 `CHECKIN_TOKEN_INVALIDO`
- **Método e rota:** `DELETE /checkin/sessoes/atual`
  - **Quem pode:** staff
  - **Resposta:** 204

**Regras:** §6.17 das regras; contato comparado sem formatação (e-mail minúsculo, celular só dígitos); conhecido e ativo
→ token; conhecido "convidado" → vira ativo + token; desconhecido com "aprovar aparelhos" ligado → cria "Pedido" e devolve
202 (o app consulta de novo a cada 10 s com o mesmo `pedidoId`); desligado → ativo; token guardado só como hash, expira
conforme validade ❓ P9; escopo "todos" lista todos os eventos à venda do organizador.

**Critérios de aceitação**
- **Dado** o código errado **Quando** entro **Então** recebo 400 "Código do evento não encontrado."
- **Dado** 11 tentativas num minuto **Quando** tento de novo **Então** recebo 429.
- **Dado** um staff pausado **Quando** o app chama `GET /checkin/sessoes/atual` **Então** recebe 401 e volta à tela de entrada.

❓ P9, P19.

### T-10.01 · Front-end · Entrar na portaria

[Card no Trello](https://trello.com/c/XEa8W9Ha) · Etiquetas: Prioridade P1, Front-end, Fase 7 · Check-in

Depende do card `T-10.01 · Back-end · Entrar na portaria` (o contrato vem de lá).

- **Rota:** `checkin` `/`.
- **Componentes:** "Código do evento" (maiúsculas automáticas, formato XX-NNNN), "Seu e-mail ou celular", "Seu nome"
  (aparece quando a API pede), "Entrar"; tela "Aguardando aprovação do organizador…" com "Cancelar"; seleção do evento
  quando há mais de um.
- **Pacotes:** `ui`, `api` (cliente com token de staff), `utils`.
- **Estados:** offline na entrada ("Sem internet. Conecte para entrar."); erro da API no campo.
- **Celular/computador:** feito para celular; botões grandes; funciona em modo paisagem.

**Critérios de aceitação**
- **Dado** um pedido aprovado pelo organizador **Quando** estou aguardando **Então** entro sozinho em até 10 s.

### T-10.02 · Back-end · Validar entrada

[Card no Trello](https://trello.com/c/C5y4o77p) · Etiquetas: Prioridade P1, Back-end, Fase 7 · Check-in, Pergunta, Decidir primeiro

O front-end está no card `T-10.02 · Front-end · Validar entrada`.

**Como** pessoa da portaria, **quero** ler o QR, buscar por nome e ver o resultado na hora, mesmo sem internet, **para** liberar a entrada certa.
**Origem:** US-10.04, US-10.05.

- **Quem usa:** Staff
  - **Rota / app:** `checkin` `/evento/[id]`
  - **Prioridade:** P1
  - **Depende de:** T-10.01, RNF-10, RNF-24

**Contrato da API**

- **Método e rota:** `POST /checkin/eventos/{id}/validacoes`
  - **Quem pode:** staff do evento
  - **Pedido:** `{ conteudo (QR lido ou código digitado), portao, idLocal (uuid do aparelho), lidoEm }`
  - **Resposta:** 200 `{ resultado: VALIDO|JA_USADO|INVALIDO|OUTRO_EVENTO|CANCELADO|REEMBOLSADO, ingresso?: { codigo, titular, tipo, modalidade, lugar, meiaSemDocumento }, primeiraEntrada?: { em, portao, por } }`
  - **Erros:** 401; 403 (evento fora do escopo)
- **Método e rota:** `POST /checkin/eventos/{id}/validacoes/lote`
  - **Quem pode:** staff
  - **Pedido:** `{ leituras: [mesmo formato] (≤500) }` (sincronizar offline)
  - **Resposta:** 200 `[{ idLocal, resultado, … }]`
- **Método e rota:** `GET /checkin/eventos/{id}/lista?desde=`
  - **Quem pode:** staff
  - **Resposta:** `{ chavePublica, ingressos: [{ id, codigo, hash, titular, tipo, lugar, status, entrouEm }], removidos[], versao }` (incremental)
- **Método e rota:** `GET /checkin/eventos/{id}/busca?q=`
  - **Quem pode:** staff
  - **Resposta:** `[{ codigo, titular, tipo, lugar, entrouEm }]` (≤20)
- **Método e rota:** `GET /checkin/eventos/{id}/resumo`
  - **Quem pode:** staff
  - **Resposta:** `{ entraram, total, porPortao }`

**Regras:** §6.18 das regras e RNF-24; validação única com `UPDATE ingresso SET checkin_em = … WHERE id = ? AND
checkin_em IS NULL` (quem atualizou primeiro vence); toda leitura é gravada (inclusive inválidas); leitura repetida do
mesmo `idLocal` é idempotente; offline: o app valida pela assinatura e pela lista baixada, marca localmente, e o lote
resolve conflitos (a mais antiga por `lidoEm` vence; a outra vira `JA_USADO` e aparece no resumo) ❓ P20; meia sem
documento → aviso "Peça o documento da meia-entrada".

**Dados / migrations:** usa `leitura_checkin` (T-07.03) com único `(staff_id, id_local)`.

**Eventos:** `CheckinRealizado` (→ estatísticas do organizador).

**Critérios de aceitação**
- **Dado** dois aparelhos lendo o mesmo QR ao mesmo tempo **Quando** a API processa **Então** um recebe `VALIDO` e o outro `JA_USADO` com hora e portão da primeira.
- **Dado** um QR de ingresso transferido (versão antiga) **Quando** leio **Então** recebo `INVALIDO`.
- **Dado** um QR com assinatura adulterada **Quando** leio offline **Então** o app mostra "Ingresso inválido" sem consultar a API.

❓ P20.

### T-10.02 · Front-end · Validar entrada

[Card no Trello](https://trello.com/c/mrD9rIss) · Etiquetas: Prioridade P1, Front-end, Fase 7 · Check-in

Depende do card `T-10.02 · Back-end · Validar entrada` (o contrato vem de lá).

- **Rota:** `checkin` `/evento/[id]`.
- **Componentes:** câmera com leitura contínua de QR (BarcodeDetector com fallback em biblioteca JS), lanterna, troca de
  câmera; "Digitar código"; busca por nome; resultado em tela cheia por 2 s (verde "Entrada liberada" com titular, tipo,
  lugar; amarelo "Já entrou às 21:04 pelo Portão A"; vermelho "Ingresso inválido" / "De outro evento" / "Cancelado");
  vibração e som diferentes por resultado; contador "entraram/total"; selo "Offline · N leituras para enviar"; portão
  atual; "Sair".
- **Pacotes:** `ui`, `api`, `utils`; service worker + IndexedDB (RNF-10).
- **Estados:** baixando lista ("Preparando o modo offline… 1.240/3.000"); sem permissão de câmera ("Permita a câmera nas
  configurações do navegador" + "Digitar código"); sessão encerrada (volta à entrada).
- **Celular/computador:** só celular/tablet; tela sempre acesa (Wake Lock).

**Critérios de aceitação**
- **Dado** o celular sem internet **Quando** leio um QR válido **Então** vejo "Entrada liberada" em menos de 300 ms e a leitura fica na fila.
- **Dado** a internet de volta **Quando** a fila sincroniza **Então** o selo "Offline" some e o contador fica certo.
- **Dado** a câmera negada **Quando** abro **Então** posso digitar o código.

## Fase 8 · Gestão do organizador

### T-07.01 · Back-end · Participantes

[Card no Trello](https://trello.com/c/LM6J5wJT) · Etiquetas: Back-end, Prioridade P2, Fase 8 · Gestão do organizador, Pergunta

O front-end está no card `T-07.01 · Front-end · Participantes`.

**Como** organizador, **quero** ver, buscar, editar e exportar participantes, fazer check-in manual e enviar comunicados **para** atender o público.
**Origem:** US-11.01 a US-11.05.

- **Quem usa:** Proprietário, Administrador, Editor
  - **Rota / app:** `organizador` `/participantes`
  - **Prioridade:** P2
  - **Depende de:** T-03.01, T-04.01, RNF-24, RNF-27

**Contrato da API**

- **Método e rota:** `GET /org/participantes?evento=&q=&entrada=todos|entrou|nao&pagina=&tamanho=(5–100)`
  - **Quem pode:** `org:participantes`
  - **Resposta:** `{ total, entraram, encontrados, pagina, paginas, pessoas: [{ id, codigo, pedido, statusPedido, evento: { id, titulo, inicio }, nome, email, cpf, telefone, tipo, modalidade, preco, lugar, documentoMeia: bool, camiseta, observacao, respostas, entrouEm, entrouPor, portao, transferidoDe, ofertas, historico[] }] }`
- **Método e rota:** `GET /org/participantes/exportacao?…`
  - **Quem pode:** `org:participantes`
  - **Pedido:** mesmos filtros
  - **Resposta:** `text/csv` (≤ 5 mil síncrono; acima: 202 + e-mail com link)
- **Método e rota:** `PATCH /org/participantes/{ingressoId}`
  - **Quem pode:** `org:participantes`
  - **Pedido:** `{ nome* (2+ palavras), email, cpf, telefone, modalidade: INTEIRA|MEIA|CORTESIA, camiseta (≤4), observacao (≤500), entrou: bool }`
  - **Resposta:** 200 `{ alterado, aviso? }`
  - **Erros:** 404; 400
- **Método e rota:** `POST /org/participantes/{id}/checkin` / `DELETE …/checkin`
  - **Quem pode:** `org:participantes`
  - **Resposta:** 200 `{ entrou }`
  - **Erros:** 404; 409 (já entrou pela portaria)
- **Método e rota:** `POST /org/participantes/{id}/reenvio`
  - **Quem pode:** `org:participantes`
  - **Resposta:** 202
  - **Erros:** 400 "Este participante não tem e-mail. Edite e informe um."
- **Método e rota:** `GET /org/participantes/{id}/pdf`
  - **Quem pode:** `org:participantes`
  - **Resposta:** PDF
  - **Erros:** 404
- **Método e rota:** `GET /org/participantes/{id}/documento-meia`
  - **Quem pode:** `org:participantes`
  - **Resposta:** 302 URL assinada (5 min)
  - **Erros:** 404
- **Método e rota:** `POST /org/eventos/{id}/comunicados`
  - **Quem pode:** `org:participantes`
  - **Pedido:** `{ assunto* (≤140), mensagem* (≤3000) }`
  - **Resposta:** 202 `{ destinatarios }`
  - **Erros:** 404; 429 ❓ P39

**Regras:** só pedidos pagos e com reembolso pedido; busca sem acento em nome, e-mail, CPF, código, pedido, comprador;
cada mudança no histórico com autor e texto ("nome: A → B", "CPF alterado", "check-in feito manualmente"); sem mudança →
`alterado: false`; mudar para meia devolve aviso de conferir documento; check-in manual grava portão "Manual (painel)";
comunicado: um e-mail por endereço distinto (titular ou comprador), assinatura "— Produtora, organizador de Evento";
exportação e visualização de documento vão para a auditoria; CPF completo só aqui (organizador do evento).

**Dados / migrations:** usa `ingresso`, `ingresso_historico`; `comunicado (id, evento_id, assunto, mensagem, autor, destinatarios, criado_em)`.

**Eventos:** `IngressoAlterado` (→ lista offline do check-in), `CheckinManual`, `ComunicadoEnviado`.

**Como implementar:** consulta paginada com índices (`evento_id`, `titular_nome` com `unaccent`, `codigo`); exportação em streaming; envio do comunicado em lote pela outbox.

**Critérios de aceitação**
- **Dado** um Editor **Quando** busca "silva" **Então** só vê participantes dos eventos do próprio organizador.
- **Dado** mudar Inteira → Meia **Quando** salvo **Então** recebo o aviso de documento e o histórico registra a mudança.
- **Dado** 800 participantes com 760 e-mails distintos **Quando** envio o comunicado **Então** `destinatarios = 760`.

❓ P22, P39.

### T-07.01 · Front-end · Participantes

[Card no Trello](https://trello.com/c/mvzg3E38) · Etiquetas: Front-end, Prioridade P2, Fase 8 · Gestão do organizador

Depende do card `T-07.01 · Back-end · Participantes` (o contrato vem de lá).

- **Rota:** `organizador` `/participantes` (filtros na URL).
- **Componentes:** seletor de evento ("Todos os eventos"); `SearchBox` "Nome, e-mail, CPF ou código" (lupa/Enter); filtros
  Todos/Entraram/Não entraram com contagem; "Exportar CSV"; "Enviar comunicado" (modal: assunto, mensagem, "Vai por e-mail
  para os participantes de X", "Enviar para todos"); tabela com nome, ingresso, lugar, modalidade, entrou (botão de check-in
  rápido), "Detalhes"; painel lateral (Drawer) com edição (nome completo, e-mail, CPF, telefone, modalidade, camiseta,
  "Observação interna", entrou), "Respostas do checkout", documento da meia ("Ver documento" ou "Meia-entrada sem documento
  enviado: confira na entrada."), "Transferido de", "Aceita ofertas", histórico ("Nenhuma alteração registrada."),
  "Reenviar por e-mail", "Ver PDF do ingresso", "Salvar alterações"; paginação.
- **Pacotes:** `ui` (`Drawer`, `Pager`, `SearchBox`), `api`, `utils`.
- **Estados:** vazio "Ninguém encontrado"; carregando; erro; contador de reembolsos pedidos no menu.
- **Celular/computador:** tabela vira lista; Drawer em tela cheia no celular.

**Critérios de aceitação**
- **Dado** que digito um nome sem Enter **Quando** olho **Então** nenhuma busca é feita.
- **Dado** check-in rápido **Quando** clico **Então** a linha mostra "Entrou" e o contador sobe sem recarregar a página.

### T-07.02 · Back-end · Cupons

[Card no Trello](https://trello.com/c/zoBvEA41) · Etiquetas: Back-end, Prioridade P2, Fase 8 · Gestão do organizador

O front-end está no card `T-07.02 · Front-end · Cupons`.

**Como** organizador, **quero** criar e gerir cupons **para** fazer promoções controladas.
**Origem:** US-12.01, US-12.02.

- **Quem usa:** Proprietário, Administrador, Editor
  - **Rota / app:** `organizador` `/cupons`
  - **Prioridade:** P2
  - **Depende de:** T-05.06

**Contrato da API**

- **Método e rota:** `GET /org/cupons`
  - **Quem pode:** `org:cupons`
  - **Resposta:** `{ cupons: [{ id, codigo, tipo, valor, eventoId, eventoTitulo, valePara, valeParaTexto, limite, usos, descontoDado, ativo, expiraEm }], eventos: [{ id, titulo }], opcoes: { [eventoId]: { tipos[], lotes[], setores: [{ id, nome }] } } }`
- **Método e rota:** `POST /org/cupons` / `PUT /org/cupons/{id}`
  - **Quem pode:** `org:cupons`
  - **Pedido:** `{ codigo* (3–30, A-Z0-9_-), tipo: PERCENTUAL|FIXO, valor* (1–100 ou ≥100 centavos), eventoId?, valePara: TODOS|INTEIRA|MEIA|TIPO:<nome>|LOTE:<lote>|SETOR:<id>, limite?, expiraEm? }`
  - **Resposta:** 200/201
  - **Erros:** 400 `VALIDACAO` (mensagens de §6.15); 409 `CUPOM_DUPLICADO` ("Já existe um cupom com o código X."); 400 (limite < usos)
- **Método e rota:** `PATCH /org/cupons/{id}`
  - **Quem pode:** `org:cupons`
  - **Pedido:** `{ ativo }`
  - **Resposta:** 200
  - **Erros:** 404
- **Método e rota:** `DELETE /org/cupons/{id}`
  - **Quem pode:** `org:cupons`
  - **Resposta:** 204
  - **Erros:** 400 "Este cupom já foi usado e não pode ser apagado. Desative-o."

**Regras:** §6.15; código em maiúsculas; restrição por tipo/lote/setor só com evento; evento precisa ser do organizador;
`descontoDado` = Σ desconto de pedidos pagos com o cupom; uso conta só em pedido pago (atômico: `UPDATE cupom SET usos = usos + 1 WHERE usos < limite`).

**Dados / migrations:** `cupom (id, organizador_id, evento_id, codigo, tipo, valor, vale_para, limite, usos, ativo, expira_em, criado_em)`, único `(organizador_id, upper(codigo))`.

**Critérios de aceitação**
- **Dado** "JA" **Quando** salvo **Então** recebo "O código precisa ter pelo menos 3 letras ou números."
- **Dado** limite 1 e dois pedidos pagos ao mesmo tempo **Quando** processados **Então** só um ganha o desconto (o outro falha na criação com `CUPOM_ESGOTADO`).

### T-07.02 · Front-end · Cupons

[Card no Trello](https://trello.com/c/XQvTTxOi) · Etiquetas: Front-end, Prioridade P2, Fase 8 · Gestão do organizador

Depende do card `T-07.02 · Back-end · Cupons` (o contrato vem de lá).

- **Componentes:** lista (código, desconto, evento, "vale para", usos/limite, desconto dado, validade, ativo com switch,
  Editar, Apagar desativado se usado com dica); "+ Novo cupom" (modal: código, % ou R$, valor, evento "Todos os meus
  eventos", "Vale para" — Todos os ingressos, Somente Inteira, Somente Meia-entrada, e por tipo/lote/setor quando há evento
  ("Escolha um evento para restringir por tipo, lote ou setor."), "Limite de usos (opcional)", "Válido até (opcional)",
  "Salvar cupom").
- **Estados:** vazio "Nenhum cupom ainda"; erro de campo.
- **Pacotes:** `ui`, `api`, `utils`.

**Critérios de aceitação**
- **Dado** que digito "jazz10" **Quando** saio do campo **Então** ele vira "JAZZ10".
- **Dado** "Todos os meus eventos" **Quando** abro "Vale para" **Então** só vejo Todos, Inteira e Meia.

### T-05.01 · Back-end · Dashboard

[Card no Trello](https://trello.com/c/Bg2HPddm) · Etiquetas: Back-end, Prioridade P2, Fase 8 · Gestão do organizador, Pergunta

O front-end está no card `T-05.01 · Front-end · Dashboard`.

**Como** organizador, **quero** um painel de vendas com metas, destaques e ações por evento **para** saber onde agir.
**Origem:** US-14.01, US-14.02, US-14.03, US-09.03, US-02.06.

- **Quem usa:** Proprietário, Administrador, Editor, Financeiro
  - **Rota / app:** `organizador` `/`
  - **Prioridade:** P2
  - **Depende de:** T-03.01 (vendas), T-05.02, PA-07

**Contrato da API**

- **Método e rota:** `GET /org/contexto`
  - **Quem pode:** `org:*`
  - **Resposta:** `{ organizador: { id, nome, status, documentosPendentes, reembolsosPedidos }, papel, areas[], usuario: { nome, email } }`
  - **Erros:** 403 `AUTH_SEM_PERMISSAO`
- **Método e rota:** `GET /org/dashboard`
  - **Quem pode:** `org:dashboard`
  - **Resposta:** `{ preferencias: { escondidos[] }, metas: { porDia, abertas, batidas, maisAtrasado }, kpis: { receita, eventosComVendas, vendidos, ocupacaoPct, aVenda, esgotados, emPreparacao, ritmoDia, ticketMedio }, maisRapidos[≤5], parados[≤5], destaques: { maisVendido, maiorReceita, maisParado }, alertasParados[], eventos: EventoStat[], grafico: [{ dia, valor, ingressos }] (30 d) }`
- **Método e rota:** `GET /org/dashboard/eventos/{id}`
  - **Quem pode:** `org:dashboard`
  - **Resposta:** `{ evento: EventoStat, meta: Meta, tipos: [{ id, nome, lote, preco, qtd, vendidos }], canais: [{ canal, total }], meia, recentes[≤8], restantes, listaEspera, ticketMedio, ritmo, grafico (14 d) }`
  - **Erros:** 404
- **Método e rota:** `PUT /org/dashboard/preferencias`
  - **Quem pode:** `org:dashboard`
  - **Pedido:** `{ escondidos: string[] }` (chaves conhecidas)
  - **Resposta:** 200
  - **Erros:** 400
- **Método e rota:** `PUT /org/eventos/{id}/meta`
  - **Quem pode:** `org:dashboard`
  - **Pedido:** `{ meta: 0–1.000.000 }` (0 = lotação)
  - **Resposta:** 200 `Meta`
  - **Erros:** 404
- **Método e rota:** `POST /org/eventos/{id}/lista-espera/liberacao`
  - **Quem pode:** `org:dashboard`
  - **Pedido:** `{ vagas: 1–200 }`
  - **Resposta:** 200 `{ avisados }`
  - **Erros:** 404
- **Método e rota:** `POST /org/eventos/{id}/interessados/aviso`
  - **Quem pode:** `org:dashboard`
  - **Resposta:** 202 `{ enviados }`
  - **Erros:** 404; 429 (1 por evento/7 dias)

`EventoStat = { id, titulo, status, inicio, serieId, lotacao, vendidos, receita, semana, diasSemVenda, conversao }`.
`Meta = { meta, personalizada, vendidos, faltam, dias, prazo, porDia, ritmo, batida, encerrada }`.

**Regras:** cálculo de metas do §8.4 das regras; parados = à venda, sem vendas há 5+ dias (ou nunca); vendidos e receita
contam pagos, reembolso pedido e chargeback (receita = Σ subtotal − desconto); sessões somam no principal nas listas;
chaves de destaques: `k_meta, d_top, d_receita, d_parado, d_rapido, d_meta, a_parado, e_receita, e_vendidos, e_semana,
e_conversao, e_medio, e_meta`; avisar interessados ❓ P40 (padrão: só quem aceitou ofertas do organizador, enviado pela
plataforma); liberação da lista ❓ P7.

**Dados / migrations:** tabela de leitura `estatistica_evento_dia (evento_id, dia, ingressos, receita)` alimentada por `PedidoPago`/`PedidoReembolsado`; `organizador.preferencias`; `evento.configuracoes.meta`.

**Como implementar:** consultas agregadas sobre a tabela diária (não sobre pedidos), cache de 60 s por organizador; cálculos em classe pura testada com os exemplos.

**Critérios de aceitação**
- **Dado** meta 1.050, 634 vendidos e prazo em 6 dias **Quando** consulto a meta **Então** `porDia = 70`.
- **Dado** um Financeiro **Quando** chama `GET /org/dashboard` **Então** recebe 200; **Dado** um "Somente check-in" **Então** 403.
- **Dado** `escondidos: ["chave_invalida"]` **Quando** salvo **Então** a chave é ignorada.

❓ P7, P40.

### T-05.01 · Front-end · Dashboard

[Card no Trello](https://trello.com/c/QrDlkyBL) · Etiquetas: Front-end, Prioridade P2, Fase 8 · Gestão do organizador

Depende do card `T-05.01 · Back-end · Dashboard` (o contrato vem de lá).

- **Rota:** `organizador` `/` (quem só tem check-in é redirecionado para `/checkin`).
- **Componentes:** seletor "Todos os eventos / evento"; KPIs (cards); "Meta diária" com "Editar meta" ("Quantos ingressos
  você quer vender?", "Com essa meta: N por dia", Salvar/Cancelar); gráfico de vendas (`dataviz`); "Destaques" com
  "Personalizar destaques" (liga/desliga cada destaque, "Pronto"); "Quem vende mais, quem está parado e quanto falta para
  lotar"; tabela "Desempenho por evento" (filtro "Só à venda/Todos", ordenação por coluna, "Clique em um evento para ver o
  painel dele"); alerta de evento parado com "Ver painel" e "Avisar interessados". Painel do evento: "← Todos os eventos",
  KPIs do evento, "Por tipo de ingresso", "Canais de venda", meia-entrada, últimos pedidos, lista de espera com "Liberar
  vagas para a lista" (modal com nº de vagas), "Editar evento", "Participantes".
- **Pacotes:** `ui` (KPI, gráficos), `api`, `auth`, `utils`.
- **Estados:** carregando; sem vendas ("Sem vendas ainda."); nenhum evento no filtro ("Nenhum evento neste filtro."); erro.
- **Celular/computador:** KPIs em 2 colunas no celular; tabela vira lista de cards.

**Como implementar:** React Query com `staleTime` 60 s; preferências salvas otimisticamente.

**Critérios de aceitação**
- **Dado** que escondo "Maior receita" **Quando** recarrego **Então** continua escondido.
- **Dado** meta 0 **Quando** salvo **Então** a meta volta a ser a lotação.

### T-08.01 · Back-end · Financeiro

[Card no Trello](https://trello.com/c/PFF5wtjW) · Etiquetas: Back-end, Prioridade P2, Fase 8 · Gestão do organizador, Pergunta, Decidir primeiro

O front-end está no card `T-08.01 · Front-end · Financeiro`.

**Como** organizador, **quero** ver vendas, descontos, reembolsos, repasses e sacar **para** receber o dinheiro.
**Origem:** US-13.01 a US-13.04.

- **Quem usa:** Proprietário, Administrador, Financeiro
  - **Rota / app:** `organizador` `/financeiro`
  - **Prioridade:** P2
  - **Depende de:** T-03.01, T-08.03, RNF-21, PA-08

**Contrato da API**

- **Método e rota:** `GET /org/financeiro`
  - **Quem pode:** `org:financeiro`
  - **Resposta:** `{ verificado, conta: { banco, titular, comprovanteOk }, totais: { bruto, descontos, reembolsos, chargebacks, liquido, taxasCompradores, repassado, agendado }, disponivel, sacado, eventos: [{ id, titulo, status, inicio, fim, bruto, descontos, reembolsos, chargebacks, taxaAbsorvida, liquido, liberaEm, situacao: RETIDO|AGENDADO|LIBERADO }], saques: [{ id, valor, status, criadoEm, pagoEm, motivo }] }`
- **Método e rota:** `GET /org/financeiro/exportacao`
  - **Quem pode:** `org:financeiro`
  - **Resposta:** CSV
- **Método e rota:** `POST /org/saques`
  - **Quem pode:** `org:financeiro`; `Idempotency-Key`
  - **Pedido:** `{ valor* (centavos) }`
  - **Resposta:** 201 `{ id, status: "EM_PROCESSAMENTO" }`
  - **Erros:** 400 `KYC_PENDENTE`, `SAQUE_SEM_CONTA`, `SAQUE_VALOR_INVALIDO` ("O saque mínimo é R$ 10,00.", "O valor passa do saldo disponível (R$ X)."); 409
- **Método e rota:** `PUT /org/conta-bancaria`
  - **Quem pode:** `org:financeiro`
  - **Pedido:** `{ banco*, agencia*, conta*, tipo, titular*, documentoTitular }`
  - **Resposta:** 200
  - **Erros:** 400 ("Informe banco, agência e conta.", "Informe o titular da conta.", titular diferente do documento)

**Regras:** §5.4, §6.19 e §8 das regras; liberação D+2 após o fim se verificado ❓ P14; taxa absorvida sai do líquido ❓ P10;
saque bloqueado se o comprovante bancário não está aprovado; trocar a conta volta o comprovante a "faltando", avisa o
Proprietário e entra na auditoria; saldo calculado no banco com bloqueio do organizador (`SELECT … FOR UPDATE`) para dois
saques simultâneos não passarem do saldo.

**Dados / migrations:** `V9__financeiro.sql`: `lancamento (id, organizador_id, evento_id, pedido_id, tipo: VENDA\|DESCONTO\|REEMBOLSO\|CHARGEBACK\|TAXA_ABSORVIDA\|SAQUE\|ESTORNO_SAQUE, valor, libera_em, criado_em)` (livro-razão só de inserção); `saque (id, organizador_id, valor, status, conta_snapshot jsonb, psp_id, motivo, criado_em, pago_em)`; `conta_bancaria (organizador_id, banco, agencia, conta, tipo, titular, documento, atualizado_em, atualizado_por)`.

**Eventos:** `SaqueSolicitado` (→ PA-08), `ContaBancariaAlterada` (→ e-mail ao Proprietário, KYC).

**Como implementar:** livro-razão alimentado por eventos de pedido; saldo = Σ lançamentos liberados; testes com os números do F-11 das regras.

**Critérios de aceitação**
- **Dado** o exemplo do F-11 **Quando** consulto **Então** o líquido do Jazz é 7.642.000 e libera em fim + 2 dias.
- **Dado** dois saques simultâneos que somados passam do saldo **Quando** processados **Então** só um é aceito.
- **Dado** um Editor **Quando** chama `GET /org/financeiro` **Então** recebe 403.

❓ P6, P10, P14.

### T-08.01 · Front-end · Financeiro

[Card no Trello](https://trello.com/c/FkOan0Sg) · Etiquetas: Front-end, Prioridade P2, Fase 8 · Gestão do organizador

Depende do card `T-08.01 · Back-end · Financeiro` (o contrato vem de lá).

- **Componentes:** aviso "Os repasses ficam retidos até a verificação do cadastro." com "Ver documentos"; cards "Disponível
  para saque" ("Solicitar saque"), "Já repassado", "Agendado", "Desde o início da conta"; "Como você recebe": taxa da
  plataforma, prazo de repasse (2 dias após o fim do evento), "Conta de recebimento" com "Alterar dados bancários"; tabela
  por evento (bruto, descontos, reembolsos, chargebacks, líquido, liberação, situação); "Repasses" (saques; vazio "Nenhum
  repasse ainda."); "Exportar CSV". Modais: saque (valor, "Disponível: R$ X", "Confirmar saque"); conta (banco, agência e
  conta, titular, "Precisa ser o mesmo titular do CPF/CNPJ da produtora.", aviso de nova verificação, "Salvar nova conta").
- **Pacotes:** `ui`, `api`, `utils` (dinheiro).
- **Estados:** vazio "Nenhuma venda ainda"; sem permissão.

**Critérios de aceitação**
- **Dado** valor acima do disponível **Quando** confirmo **Então** vejo a mensagem da API no campo.
- **Dado** a troca de conta salva **Quando** volto **Então** vejo que o comprovante precisa ser enviado de novo.

### PA-08 · Liberar saldo e processar saques

[Card no Trello](https://trello.com/c/Th6PAgOV) · Etiquetas: Fase 8 · Gestão do organizador, Processo automático, Pergunta

- **O quê:** (1) marca como disponível o saldo dos eventos com `libera_em` vencido e organizador verificado; (2) envia os
  saques ao PSP (transferência Pix/TED) e acompanha o resultado.
- **Quando:** (1) a cada hora; (2) a cada 15 minutos em dias úteis.
- **Regras:** saque `EM_PROCESSAMENTO` → `PAGO` ou `RECUSADO` (devolve o valor ao saldo com `ESTORNO_SAQUE` e e-mail com
  o motivo) ❓ P6; conta sempre a do momento do pedido (snapshot); conciliação com PA-11.
- **Critérios:** **Dado** um saque aceito pelo PSP **Quando** o PSP confirma **Então** o saque fica "Pago" com data e o organizador recebe e-mail.
- **Fazer junto de:** T-08.01.

## Fase 9 · Operação

### T-09.01 · Back-end · Visão geral da plataforma

[Card no Trello](https://trello.com/c/mykrZyp3) · Etiquetas: Back-end, Prioridade P2, Fase 9 · Operação

O front-end está no card `T-09.01 · Front-end · Visão geral da plataforma`.

**Como** equipe da plataforma, **quero** ver números e filas pendentes **para** saber o que fazer primeiro.
**Origem:** US-17.01.

- **Quem usa:** Admin
  - **Rota / app:** `admin` `/`
  - **Prioridade:** P2
  - **Depende de:** T-09.02 a T-09.06

**Contrato da API**

- **Método e rota:** `GET /admin/visao-geral?periodo=7|30|90`
  - **Quem pode:** admin
  - **Resposta:** `{ kpis: { vendasBrutas, receitaPlataforma, pedidosPagos, ticketMedio, organizadoresAtivos, eventosAVenda }, grafico: [{ dia, bruto, taxa }], filas: { moderacao, organizadores, mapas, reembolsos, chargebacks, leadsQuentes }, topEventos[≤5], topOrganizadores[≤5], alertas: [{ tipo, texto, link }] }`
  - **Erros:** 403
- **Método e rota:** `GET /admin/contadores`
  - **Quem pode:** admin
  - **Resposta:** `{ moderacao, organizadores, mapas, pedidos, leads }` (para o menu; cache 30 s)

**Regras:** receita da plataforma = Σ taxa de pedidos pagos − taxas devolvidas; alertas: gateway em sandbox em produção,
webhook do PSP sem eventos há 1 h em horário de venda, fila de e-mails com falhas, chargeback novo.

**Como implementar:** consultas sobre tabelas de leitura diárias (`estatistica_plataforma_dia`), cache de 60 s.

**Critérios de aceitação**
- **Dado** 3 eventos em análise **Quando** consulto **Então** `filas.moderacao = 3` e o menu mostra 3.
- **Dado** um usuário sem papel `admin` **Quando** consulta **Então** recebe 403.

### T-09.01 · Front-end · Visão geral da plataforma

[Card no Trello](https://trello.com/c/IoqfoTHM) · Etiquetas: Front-end, Prioridade P2, Fase 9 · Operação

Depende do card `T-09.01 · Back-end · Visão geral da plataforma` (o contrato vem de lá).

- **Rota:** `admin` `/`.
- **Componentes:** menu lateral do admin (Visão geral, Moderação, Organizadores, Mapas de locais, Pedidos, Leads,
  Pagamentos, E-mails) com contadores; período (7/30/90 dias); KPIs; gráfico bruto × taxa; cards de fila com "Abrir";
  tops; alertas.
- **Pacotes:** `ui`, `api`, `auth`.
- **Estados:** carregando; erro; sem dados no período ("Sem vendas no período.").
- **Celular/computador:** pensado para computador; no celular o menu vira gaveta.

**Critérios de aceitação**
- **Dado** a fila de moderação **Quando** clico "Abrir" **Então** vou para `/moderacao`.

### T-09.06 · Back-end · Leads

[Card no Trello](https://trello.com/c/OZYj5tUf) · Etiquetas: Back-end, Prioridade P3, Fase 9 · Operação, Pergunta, Decidir primeiro

O front-end está no card `T-09.06 · Front-end · Leads`.

**Como** equipe comercial, **quero** ver, qualificar e agir sobre leads **para** converter compradores e produtores.
**Origem:** US-16.01, US-16.02, US-16.03, US-17.04.

- **Quem usa:** Admin (Comercial)
  - **Rota / app:** `admin` `/leads`
  - **Prioridade:** P3
  - **Depende de:** T-02.01, T-02.03, T-01.01, RNF-28

**Contrato da API**

- **Método e rota:** `GET /admin/leads?tipo=comprador|organizador&temperatura=&status=&origem=&q=&pagina=`
  - **Quem pode:** admin
  - **Resposta:** `{ leads: [{ id, nome, email, telefone, tipo, origem, temperatura, status, consentimento, interesse, criadoEm, ultimoContato }], contagem, total }`
- **Método e rota:** `PATCH /admin/leads/{id}`
  - **Quem pode:** admin
  - **Pedido:** `{ status: NOVO|CONTATADO|CONVERTIDO|DESCARTADO, temperatura: QUENTE|MORNO|FRIO, responsavel }`
  - **Resposta:** 200
  - **Erros:** 400
- **Método e rota:** `POST /admin/leads/{id}/email`
  - **Quem pode:** admin
  - **Pedido:** `{ assunto*, mensagem* }`
  - **Resposta:** 202
  - **Erros:** 400 `LEAD_SEM_CONSENTIMENTO` (para marketing)
- **Método e rota:** `GET /admin/leads/exportacao`
  - **Quem pode:** admin
  - **Pedido:** filtros
  - **Resposta:** CSV (só com consentimento)

**Regras:** §6.20 das regras; origens: Cadastro sem compra, Lista de espera, Formulário "Vai produzir um evento?";
envio de marketing só com consentimento; descarte apaga dados pessoais após o prazo ❓ P26; vira "Convertido" sozinho quando
compra (comprador) ou cria conta de organizador (organizador).

**Dados / migrations:** `lead (id, tipo, nome, email, telefone, produtora, interesse jsonb, origem, temperatura, status, consentimento, responsavel, criado_em, ultimo_contato, descartado_em)`.

**Critérios de aceitação**
- **Dado** um lead sem consentimento **Quando** envio e-mail de oferta **Então** recebo 400 `LEAD_SEM_CONSENTIMENTO`.
- **Dado** um lead de lista de espera **Quando** a pessoa compra **Então** ele vira "Convertido".

❓ P25, P26.

### T-09.06 · Front-end · Leads

[Card no Trello](https://trello.com/c/Q0bhd63Z) · Etiquetas: Front-end, Prioridade P3, Fase 9 · Operação

Depende do card `T-09.06 · Back-end · Leads` (o contrato vem de lá).

- **Rota:** `admin` `/leads`.
- **Componentes:** abas Compradores/Organizadores; filtros (temperatura, status, origem); `SearchBox`; tabela com selo de
  consentimento; ficha lateral (dados, interesse, origem, histórico, notas, "Enviar e-mail" desativado sem consentimento,
  mudar status/temperatura); "Exportar CSV".
- **Pacotes:** `ui`, `api`.

**Critérios de aceitação**
- **Dado** filtro "Quente" **Quando** aplico **Então** só aparecem leads quentes e a URL guarda o filtro.

### T-09.07 · Back-end · Pagamentos e gateway

[Card no Trello](https://trello.com/c/iRn2mBh5) · Etiquetas: Back-end, Prioridade P1, Fase 9 · Operação, Pergunta, Decidir primeiro

O front-end está no card `T-09.07 · Front-end · Pagamentos e gateway`.

**Como** equipe financeira, **quero** configurar o gateway, as formas de pagamento, parcelas e taxas **para** controlar como a plataforma recebe.
**Origem:** US-17.02.

- **Quem usa:** Admin (Super-admin, Financeiro)
  - **Rota / app:** `admin` `/pagamentos`
  - **Prioridade:** P1
  - **Depende de:** RNF-21

**Contrato da API**

- **Método e rota:** `GET /admin/gateway`
  - **Quem pode:** admin
  - **Resposta:** `{ provedor, ambiente: SANDBOX|PRODUCAO, chavePublica, chaveSecretaFinal, webhook: { url, ultimoEvento, falhas24h }, formas: { pix, cartao, boleto }, parcelas: { maximo, semJuros, jurosMes }, pixMinutos, boletoDias, taxaPadraoPct, antifraude: { ativo, limiteRisco } }`
- **Método e rota:** `PUT /admin/gateway`
  - **Quem pode:** admin (Super-admin)
  - **Pedido:** mesmos campos (chave secreta só se trocada)
  - **Resposta:** 200
  - **Erros:** 400 `VALIDACAO`; 400 `GATEWAY_CREDENCIAL_INVALIDA` (teste de conexão falhou)
- **Método e rota:** `POST /admin/gateway/teste`
  - **Quem pode:** admin
  - **Resposta:** 200 `{ ok, latenciaMs, mensagem }`

**Regras:** chaves secretas guardadas cifradas (cofre/variável, nunca devolvidas); ao salvar, teste de conexão com o PSP;
desligar uma forma tira-a do checkout na hora (eventos que só tinham essa forma geram alerta); limites: parcelas 1–12,
Pix 10–120 min, boleto 1–5 dias, taxa 0–30%; trocar para produção exige confirmação dupla e auditoria ❓ P13, P37, P38.

**Dados / migrations:** `configuracao_plataforma (chave, valor jsonb, atualizado_por, atualizado_em)`; segredos fora do banco (RNF-29).

**Critérios de aceitação**
- **Dado** uma chave secreta inválida **Quando** salvo **Então** recebo 400 `GATEWAY_CREDENCIAL_INVALIDA` e nada muda.
- **Dado** boleto desligado **Quando** abro um checkout **Então** boleto não aparece.

❓ P13, P28, P37, P38.

### T-09.07 · Front-end · Pagamentos e gateway

[Card no Trello](https://trello.com/c/D7hr1ufo) · Etiquetas: Front-end, Prioridade P1, Fase 9 · Operação

Depende do card `T-09.07 · Back-end · Pagamentos e gateway` (o contrato vem de lá).

- **Rota:** `admin` `/pagamentos`.
- **Componentes:** provedor e ambiente (faixa vermelha "Produção" / amarela "Sandbox"); chaves (pública visível, secreta
  "••••1234" com "Trocar"); webhook (URL para copiar, último evento, falhas); formas (switches); parcelas; prazos do Pix e
  do boleto; taxa padrão; antifraude; "Testar conexão"; "Salvar" (confirmação extra ao ir para produção).
- **Pacotes:** `ui`, `api`.

**Critérios de aceitação**
- **Dado** a troca para produção **Quando** salvo **Então** preciso digitar "PRODUÇÃO" para confirmar.

### T-09.08 · Back-end · E-mails transacionais

[Card no Trello](https://trello.com/c/H89XB0bD) · Etiquetas: Back-end, Prioridade P2, Fase 9 · Operação, Pergunta, Decidir primeiro

O front-end está no card `T-09.08 · Front-end · E-mails transacionais`.

**Como** equipe, **quero** ver e ajustar os modelos de e-mail e acompanhar os envios **para** garantir a comunicação.
**Origem:** US-17.03.

- **Quem usa:** Admin (Operação)
  - **Rota / app:** `admin` `/emails`
  - **Prioridade:** P2
  - **Depende de:** RNF-22, PA-05

**Contrato da API**

- **Método e rota:** `GET /admin/emails/modelos`
  - **Quem pode:** admin
  - **Resposta:** `[{ chave, nome, assunto, ativo, atualizadoEm }]`
- **Método e rota:** `GET /admin/emails/modelos/{chave}`
  - **Quem pode:** admin
  - **Resposta:** `{ chave, assunto, corpo, variaveis[], exemplo }`
  - **Erros:** 404
- **Método e rota:** `PUT /admin/emails/modelos/{chave}`
  - **Quem pode:** admin
  - **Pedido:** `{ assunto* (≤140), corpo* , ativo }`
  - **Resposta:** 200
  - **Erros:** 400 `MODELO_VARIAVEL_DESCONHECIDA`; 400 (desligar modelo obrigatório)
- **Método e rota:** `POST /admin/emails/modelos/{chave}/teste`
  - **Quem pode:** admin
  - **Pedido:** `{ email }`
  - **Resposta:** 202
  - **Erros:** 400
- **Método e rota:** `GET /admin/emails/envios?status=&q=&pagina=`
  - **Quem pode:** admin
  - **Resposta:** `[{ id, modelo, para, status: PENDENTE|ENVIADO|FALHOU|DEVOLVIDO, tentativas, erro, criadoEm, enviadoEm }]`
- **Método e rota:** `POST /admin/emails/envios/{id}/reenvio`
  - **Quem pode:** admin
  - **Resposta:** 202

**Regras:** modelos com variáveis fixas por chave (ex.: `{{comprador.nome}}`, `{{evento.titulo}}`, `{{pedido.codigo}}`);
modelos obrigatórios (ingressos, recuperação, pedido pendente, reembolso) não podem ser desligados; HTML do corpo
sanitizado; versão anterior guardada; envios guardados 6 meses ❓ P26.

**Dados / migrations:** `email_modelo (chave, assunto, corpo, ativo, versao, atualizado_por, atualizado_em)`, `email_modelo_versao`; `email_envio` (outbox, ver PA-05).

**Critérios de aceitação**
- **Dado** `{{evento.nome_errado}}` **Quando** salvo **Então** recebo 400 `MODELO_VARIAVEL_DESCONHECIDA`.
- **Dado** um envio que falhou **Quando** reenvio **Então** ele volta para a fila.

### T-09.08 · Front-end · E-mails transacionais

[Card no Trello](https://trello.com/c/TdJwtA0k) · Etiquetas: Front-end, Prioridade P2, Fase 9 · Operação

Depende do card `T-09.08 · Back-end · E-mails transacionais` (o contrato vem de lá).

- **Rota:** `admin` `/emails`.
- **Componentes:** abas Modelos/Envios; editor (assunto, corpo com inserir variável, prévia com dados de exemplo, "Enviar
  teste", ativo); lista de envios com filtros e "Reenviar".
- **Pacotes:** `ui`, `api`.

**Critérios de aceitação**
- **Dado** que edito o assunto **Quando** olho a prévia **Então** ela atualiza com os dados de exemplo.

### PA-06 · Lembrete 24 h antes do evento

[Card no Trello](https://trello.com/c/d8eDzwTv) · Etiquetas: Fase 9 · Operação, Processo automático, Pergunta

- **O quê:** e-mail (e push nos apps ❓ P34) para titulares e compradores de pedidos pagos.
- **Quando:** a cada 15 minutos, para eventos que começam entre 23 h 45 e 24 h depois.
- **Regras:** um lembrete por ingresso/e-mail (marca `lembrete_enviado_em`); inclui QR, endereço, portões e "Adicionar à
  agenda"; não envia para eventos cancelados ❓ P8.
- **Critérios:** **Dado** um evento às 21:00 de sábado **Quando** são 21:00 de sexta **Então** cada titular recebe um lembrete só.
- **Fazer junto de:** T-04.01.

### PA-07 · Lista de espera: passar a vez

[Card no Trello](https://trello.com/c/8LRc69VV) · Etiquetas: Fase 9 · Operação, Processo automático, Pergunta

- **O quê:** quando a vaga liberada para a lista não é comprada no prazo, passa para o próximo.
- **Quando:** a cada 1 minuto.
- **Regras:** avisado com link exclusivo que reserva a quantidade por 30 min ❓ P7; vencido → `EXPIRADO` e o próximo da
  fila é avisado; compra pelo link → `COMPROU`; vaga reservada não aparece para o público.
- **Critérios:** **Dado** Ana avisada às 10:00 sem comprar **Quando** são 10:31 **Então** o próximo da fila recebe o aviso.
- **Fazer junto de:** T-05.01, T-02.03.

### PA-09 · Expirar acesso do staff

[Card no Trello](https://trello.com/c/epARKcx2) · Etiquetas: Fase 9 · Operação, Processo automático, Pergunta

- **O quê:** revoga tokens de staff cuja validade acabou.
- **Quando:** a cada 15 minutos.
- **Regras:** validade: fim do evento (fim + 6 h), fim do dia (23:59 no fuso do evento) ou até remover ❓ P9; staff com
  escopo "todos os eventos" e validade "fim do evento" segue o último evento à venda.
- **Critérios:** **Dado** validade "fim do dia" **Quando** passa da meia-noite **Então** o app de check-in pede login de novo.
- **Fazer junto de:** T-07.03, T-10.01.

### PA-10 · Retenção e limpeza (LGPD)

[Card no Trello](https://trello.com/c/daUEFlWd) · Etiquetas: Fase 9 · Operação, Processo automático, Pergunta, Decidir primeiro

- **O quê:** apaga ou anonimiza dados vencidos conforme a política de retenção.
- **Quando:** diariamente às 03:00.
- **Regras (padrão ❓ P26):** documento de meia-entrada 30 dias após o evento; KYC 5 anos após encerrar a conta; leads sem
  consentimento 12 meses; leads descartados 30 dias; envios de e-mail e leituras de check-in 6 meses; logs de acesso 6
  meses; plantas substituídas 30 dias; uploads temporários 1 h; pedidos e lançamentos financeiros 5 anos (depois
  anonimizados); exclusões pedidas pelos titulares (T-01.03).
- **Critérios:** **Dado** um documento de meia de evento encerrado há 31 dias **Quando** o job roda **Então** o arquivo some do storage e o registro fica "documento descartado".
- **Fazer junto de:** RNF-28.

### PA-11 · Conciliação diária com o PSP

[Card no Trello](https://trello.com/c/6jMdfiMg) · Etiquetas: Fase 9 · Operação, Processo automático

- **O quê:** compara pedidos, reembolsos, chargebacks e saques do dia com o extrato do PSP.
- **Quando:** diariamente às 04:00 (dia anterior).
- **Regras:** diferença (pago lá e pendente aqui, valor diferente, estorno sem registro) vira alerta na visão geral do admin
  e e-mail à equipe financeira; corrige sozinho só o que é seguro (pedido pendente pago no PSP → processa como PA-04).
- **Critérios:** **Dado** um pagamento confirmado no PSP sem webhook recebido **Quando** a conciliação roda **Então** o pedido vira pago e o alerta registra a correção.
- **Fazer junto de:** T-09.07, T-09.01.

## Fase 10 · Produção e apps

### RNF-18 · Cabeçalhos, CORS, rate limit e anti-bot

[Card no Trello](https://trello.com/c/U41WmVXu) · Etiquetas: Requisito não funcional, Fase 10 · Produção e apps, Pergunta

- **Repo:** `ticketeira-ms` e proxy.
- **O quê:** proteção de borda.
- **Como implementar:** HSTS, CSP restrita por app, `X-Content-Type-Options`, `Referrer-Policy`, `Permissions-Policy`
  (câmera só no checkin); CORS só para os domínios das apps; rate limit (Bucket4j + Redis ou no proxy): login/checkin 10/min,
  pedidos 10/min por IP e 3/min por e-mail, formulários públicos 5/h; anti-bot (Cloudflare Turnstile ou hCaptcha) em pedido,
  lista de espera, contato, lead e upload público; fila virtual para vendas de alta procura ❓ P28.
- **Critérios:** varredura OWASP ZAP sem alto/médio; 11ª tentativa por minuto recebe 429 com `Retry-After`.
- **Depende de:** RNF-30.

### RNF-28 · LGPD e retenção

[Card no Trello](https://trello.com/c/7Sj5z6j8) · Etiquetas: Requisito não funcional, Fase 10 · Produção e apps, Pergunta, Decidir primeiro

- **Repo:** todos.
- **O quê:** tratar dados pessoais com base legal, mínimo necessário e prazo.
- **Como implementar:** inventário de dados por tabela (finalidade, base legal, prazo) em `docs/lgpd.md`; consentimentos
  versionados (termos, marketing, ofertas do organizador ❓ P25); CPF mascarado em todas as telas exceto onde necessário;
  exportação e exclusão a pedido (T-01.03); retenção (PA-10) ❓ P26; logs sem CPF, cartão ou token; aviso de cookies só com
  cookies essenciais por padrão; encarregado (DPO) indicado na política.
- **Critérios:** busca por CPF em claro nos logs de staging não encontra nada.
- **Depende de:** RNF-27.

### RNF-30 · Deploy na VPS e proxy

[Card no Trello](https://trello.com/c/sK78UVow) · Etiquetas: Requisito não funcional, Fase 10 · Produção e apps, Pergunta, Decidir primeiro

- **Repo:** `ticketeira-ms/infra` e `ticketeira-web/infra`.
- **O quê:** publicar tudo numa VPS com Caddy.
- **Como implementar:** Docker Compose de produção; Caddy com HTTPS automático para `ingressos.com`, `produtor.`,
  `admin.`, `checkin.`, `api.`, `auth.`; contêineres: api (8080), cliente (3000), organizador (3001, estático),
  admin (3002, estático), checkin (3003, estático), keycloak, postgres (sem porta pública), minio; deploy sem parada
  (duas réplicas da API e troca gradual); firewall só 80/443 e SSH com chave; atualizações de segurança automáticas.
- **Critérios:** deploy de nova versão sem erro 5xx para quem está comprando.
- **Depende de:** RNF-29.

### RNF-31 · CI/CD

[Card no Trello](https://trello.com/c/UK20T20Y) · Etiquetas: Requisito não funcional, Fase 10 · Produção e apps

- **Repo:** todos (GitHub Actions).
- **O quê:** um workflow por app.
- **Como implementar:** `ms.yml` (build, testes com Testcontainers, OpenAPI, imagem Docker, deploy), `web-cliente.yml`,
  `web-organizador.yml`, `web-admin.yml`, `web-checkin.yml` (filtro de caminhos + Turbo; lint, tipos, testes, build,
  imagem, deploy), `keycloak.yml` (realm/tema); staging automático na `main`, produção por tag com aprovação manual;
  Playwright E2E em staging; varreduras de dependências (Dependabot/Renovate) e de segredos.
- **Critérios:** do merge à staging em < 15 min; rollback com um comando (tag anterior).
- **Depende de:** RNF-06, RNF-30.

### RNF-33 · Backups

[Card no Trello](https://trello.com/c/ynGi378L) · Etiquetas: Requisito não funcional, Fase 10 · Produção e apps

- **Repo:** `infra`.
- **O quê:** não perder dados.
- **Como implementar:** PostgreSQL com backup completo diário + WAL contínuo (pgBackRest ou wal-g) para armazenamento
  externo cifrado; retenção 30 dias; arquivos do bucket privado com versionamento/replicação; teste de restauração mensal
  automatizado; RPO 5 min, RTO 2 h.
- **Critérios:** restauração de teste mensal registrada e bem-sucedida.
- **Depende de:** RNF-30.

### RNF-34 · API para o app do organizador

[Card no Trello](https://trello.com/c/Y59EWSt0) · Etiquetas: Requisito não funcional, Fase 10 · Produção e apps, Pergunta

- **Repo:** `ticketeira-ms`.
- **O quê:** o que o `ticketeira-app` (organizador), feito por outro desenvolvedor, precisa ❓ P33.
- **Como implementar:** reaproveita as rotas `/v1/org/*` (dashboard, eventos, participantes, check-in e equipe) e
  `/v1/checkin/*` (validação e lista offline); login pelo cliente Keycloak `ticketeira-app-organizador` (PKCE com deep
  link); registro de push `POST /v1/me/dispositivos`; versão mínima do app via `GET /v1/apps/organizador/versao`; paginação
  e campos enxutos; documentação de uso no OpenAPI com a tag "App organizador".
- **Critérios:** o desenvolvedor do app consegue fazer login, ver vendas e validar QR só com o OpenAPI e o ambiente de staging.
- **Depende de:** RNF-04, RNF-16, RNF-24.

### RNF-35 · API para o app do cliente

[Card no Trello](https://trello.com/c/HUJkUiOJ) · Etiquetas: Requisito não funcional, Fase 10 · Produção e apps, Pergunta

- **Repo:** `ticketeira-ms`.
- **O quê:** o que o `ticketeira-app` (cliente) precisa.
- **Como implementar:** rotas públicas (`/v1/vitrine`, `/v1/eventos`, disponibilidade, lista de espera), compra
  (`/v1/reservas`, `/v1/pedidos` com tokenização do cartão pelo SDK nativo do PSP), `/v1/me/*` (ingressos, transferência,
  reembolso, perfil); QR guardado no aparelho para uso sem internet ❓ P32; push (lembrete, pedido pago, lista de espera)
  ❓ P34; deep links `ingressos.com/evento/...` e `/pedido/...` (Universal Links/App Links com `apple-app-site-association`
  e `assetlinks.json` servidos pelo `cliente`); login social ❓ P16.
- **Critérios:** comprar, ver o ingresso offline e receber o push de "pedido pago" funcionam em staging.
- **Depende de:** RNF-04, RNF-16, RNF-21, RNF-22.

## Apêndice: perguntas ao dono

### P1 · Onde estão as normas e o documento de segurança? 🟡

- **Pergunta:** quais são as normas de código da empresa e onde está o documento `SEGURANCA_BACKEND_REFERENCIA.md`?
- **Por que importa:** o pedido citava `C:\Codagis\...`, que não existe nesta máquina. As regras de segurança podem mudar
  RNF-02, RNF-17, RNF-18 e RNF-28.
- **Opções:** (a) enviar os arquivos; (b) usar as normas genéricas escritas no RNF-02.
- **Padrão:** (b), revisando quando os arquivos chegarem.

- **Citada em:** RNF-02

### P2 · A stack de exemplo é a definitiva? 🔴

- **Pergunta:** o back-end será mesmo Java 25 + Spring Boot + PostgreSQL + Flyway + Keycloak?
- **Por que importa:** define o RNF-01 a RNF-05 e toda a fase 0. Trocar depois custa caro.
- **Opções:** (a) a stack de exemplo; (b) Kotlin no lugar de Java; (c) outra linguagem.
- **Padrão:** (a), com Spring Modulith para separar os módulos.

- **Citada em:** RNF-01

### P3 · O lembrete de carrinho abandonado volta? ⚪

- **Pergunta:** o e-mail para quem começou a compra e não terminou entra no sistema real?
- **Por que importa:** o modelo do pedido pedia o lembrete, mas ele foi tirado do protótipo a pedido. Precisa de
  consentimento (LGPD) e de guardar o carrinho.
- **Opções:** (a) fora; (b) só para usuários logados com consentimento de marketing, 1 e-mail após 1 h.
- **Padrão:** (a), fora do escopo.

- **Citada em:** T-03.01 Front

### P4 · Quem cancela um evento e o que acontece? 🔴

- **Pergunta:** o organizador pode cancelar um evento à venda? O reembolso devolve a taxa de serviço? Quem paga a taxa do PSP?
- **Por que importa:** o protótipo não tem cancelamento (o estado existe, mas nenhuma tela chega nele). É o caso de maior
  impacto em dinheiro e reclamação (CDC e Procon).
- **Opções:** (a) só a equipe da plataforma cancela, a pedido do organizador; (b) o organizador cancela sozinho;
  (c) adiar evento (nova data) com opção de reembolso.
- **Padrão:** (a): cancela evento e sessões, reembolso integral com taxa a todos (PA-12), custo do PSP descontado do
  organizador, e-mail "Evento cancelado". Adiamento (c) fica para depois.

- **Citada em:** T-09.02 Back, PA-12

### P5 · Como tratar chargebacks? 🟡

- **Pergunta:** quem responde à contestação e quem perde o dinheiro?
- **Por que importa:** o estado "chargeback" existe no protótipo, mas nada o cria.
- **Opções:** (a) aberto pelo webhook do PSP, ingressos invalidados, valor descontado do repasse do organizador, equipe envia
  evidências em até 7 dias; (b) a plataforma absorve.
- **Padrão:** (a).

- **Citada em:** RNF-21, PA-04, T-09.05 Back

### P6 · Como o saque é pago? 🟡

- **Pergunta:** o saque é feito pelo PSP (transferência automática) ou manualmente pelo financeiro? Em quanto tempo?
- **Por que importa:** no protótipo o saque fica "Em processamento" para sempre.
- **Opções:** (a) automático pelo PSP, 1 dia útil; (b) manual com aprovação no admin; (c) automático com aprovação acima de um valor.
- **Padrão:** (a), com estados Em processamento → Pago / Recusado (PA-08).

- **Citada em:** T-08.01 Back, PA-08

### P7 · Lista de espera: quanto tempo dura a vaga liberada? 🟡

- **Pergunta:** quando o organizador libera vagas, por quanto tempo a pessoa avisada tem a vaga só para ela?
- **Por que importa:** o protótipo só avisa todos; não há prazo nem passagem de vez.
- **Opções:** (a) 30 min com link exclusivo, depois passa ao próximo; (b) aviso a todos, quem comprar primeiro leva.
- **Padrão:** (a) (PA-07).

- **Citada em:** T-02.03 Back, T-05.01 Back, PA-07

### P8 · Lembrete antes do evento ⚪

- **Pergunta:** o lembrete vai 24 h antes, por e-mail e push?
- **Por que importa:** não existe no protótipo.
- **Opções:** (a) e-mail + push 24 h antes; (b) também 2 h antes; (c) não enviar.
- **Padrão:** (a) (PA-06).

- **Citada em:** PA-06

### P9 · Validade do acesso da equipe de portaria 🟡

- **Pergunta:** o campo "validade" do staff vale como no formulário (fim do evento, fim do dia, até remover)?
- **Por que importa:** o protótipo guarda o campo, mas não aplica.
- **Opções:** (a) as três opções, com fim do evento = fim + 6 h; (b) também data e hora livres.
- **Padrão:** (a) (PA-09).

- **Citada em:** T-07.03 Back, T-10.01 Back, PA-09

### P10 · Taxa absorvida pelo organizador 🔴

- **Pergunta:** quando o organizador absorve a taxa, ela sai do repasse dele?
- **Por que importa:** no protótipo o financeiro **não** desconta a taxa absorvida; a plataforma não ganharia nada nesses eventos.
- **Opções:** (a) descontar do repasse (10% de subtotal − desconto); (b) não cobrar taxa nesses eventos.
- **Padrão:** (a) (exemplo no §8.2 das regras).

- **Citada em:** T-05.07 Back, T-08.01 Back

### P11 · A taxa de serviço volta no reembolso? 🔴

- **Pergunta:** no reembolso, o comprador recebe a taxa de serviço de volta?
- **Por que importa:** muda o valor de todo reembolso e o que a plataforma perde.
- **Opções:** (a) total devolve a taxa; parcial devolve proporcional; (b) a taxa nunca volta; (c) volta só se a culpa é do organizador.
- **Padrão:** (a). O CDC tende a exigir devolução integral no arrependimento.

- **Citada em:** T-03.01 Back, T-04.01 Back, T-09.05 Back

### P12 · A política "Sem reembolso" pode existir? 🔴

- **Pergunta:** mantemos a opção "Sem reembolso" do protótipo?
- **Por que importa:** o art. 49 do CDC dá 7 dias de arrependimento em compras online. Há discussão jurídica para eventos,
  mas o risco é alto.
- **Opções:** (a) tirar a opção: mínimo 7 dias após a compra, se faltarem mais de 48 h para o evento; (b) manter com aviso
  claro; (c) pedir parecer jurídico.
- **Padrão:** (a) até haver parecer.

- **Citada em:** T-05.07 Back

### P13 · Parcelamento 🟡

- **Pergunta:** até quantas parcelas, com juros de quem?
- **Por que importa:** o protótipo mostra parcelas sem regra.
- **Opções:** (a) até 12x, juros do comprador, mostrados antes de pagar; (b) até 3x sem juros (custo do organizador).
- **Padrão:** (a), configurável em T-09.07.

- **Citada em:** T-03.01 Back, T-09.07 Back

### P14 · Prazo do repasse 🟡

- **Pergunta:** o repasse sai 2 dias após o fim do evento? Haverá antecipação?
- **Por que importa:** afeta o fluxo de caixa do organizador e o risco da plataforma (chargebacks chegam depois).
- **Opções:** (a) D+2, sem antecipação; (b) D+2 com antecipação paga; (c) prazo maior para organizadores novos.
- **Padrão:** (a).

- **Citada em:** PA-03, T-08.01 Back

### P15 · Organizador sem verificação pode vender? 🟡

- **Pergunta:** um evento de organizador "Pendente" pode ser publicado?
- **Por que importa:** o protótipo permite e só retém o repasse.
- **Opções:** (a) pode vender, repasse retido; (b) só publica depois de verificado.
- **Padrão:** (a), com aviso no envio e checagem na moderação.

- **Citada em:** T-09.03 Back, T-05.08 Back

### P16 · Login social ⚪

- **Pergunta:** queremos entrar com Google e Apple?
- **Por que importa:** reduz atrito na compra; Apple é obrigatório no app iOS se houver outro login social.
- **Opções:** (a) Google e Apple só para participantes; (b) nenhum.
- **Padrão:** (a), pelo Keycloak.

- **Citada em:** RNF-16, T-01.01 Back, RNF-35

### P17 · Verificação em duas etapas 🟡

- **Pergunta:** 2FA é obrigatório para organizadores e equipe da plataforma?
- **Por que importa:** contas com acesso a dinheiro e dados pessoais.
- **Opções:** (a) obrigatório (TOTP) para organizador e admin; (b) opcional.
- **Padrão:** (a).

- **Citada em:** RNF-16, T-01.01 Back

### P18 · Papéis dentro da equipe da plataforma 🟡

- **Pergunta:** todo admin pode tudo, ou há sub-papéis?
- **Por que importa:** o protótipo tem um só papel "admin". Reembolsos, gateway e documentos são sensíveis.
- **Opções:** (a) Operação, Financeiro, Comercial, Super-admin; (b) um papel só.
- **Padrão:** (a); até ser implementado (fase 9), todos veem tudo e tudo fica na auditoria.

- **Citada em:** RNF-09, T-09.03 Back, T-09.02 Back

### P19 · Check-in num app próprio ou no app do organizador? 🟡

- **Pergunta:** a portaria usa um PWA (`checkin.ingressos.com`) ou o app do organizador?
- **Por que importa:** muda onde o trabalho é feito (este time ou o outro desenvolvedor).
- **Opções:** (a) PWA primeiro, mesma API servindo o app depois; (b) só o app.
- **Padrão:** (a).

- **Citada em:** RNF-10, T-07.03 Back, T-10.01 Back

### P20 · Como funciona o check-in sem internet? 🔴

- **Pergunta:** a portaria precisa funcionar offline? Como resolver duas leituras do mesmo QR em aparelhos offline?
- **Por que importa:** muitos locais têm sinal ruim. O protótipo só funciona online.
- **Opções:** (a) lista baixada + QR assinado, valida no aparelho, sincroniza depois; primeira leitura vence e a outra
  aparece como alerta; (b) só online.
- **Padrão:** (a) (RNF-10, RNF-24).

- **Citada em:** RNF-10, T-10.02 Back

### P21 · Cota legal de 40% de meia-entrada 🔴

- **Pergunta:** o sistema deve garantir a cota mínima de 40% de meia (Lei 12.933/2013)?
- **Por que importa:** o protótipo não controla cota. Bloquear muda a regra de disponibilidade.
- **Opções:** (a) alertar o organizador quando a meia disponível ficar abaixo de 40%; (b) reservar 40% da lotação para meia;
  (c) não controlar.
- **Padrão:** (a). Recomenda-se parecer jurídico.

- **Citada em:** T-03.01 Back

### P22 · Cortesias ⚪

- **Pergunta:** cortesia continua só como edição de um participante, ou haverá emissão de cortesias?
- **Por que importa:** o protótipo só tem "Cortesia" como modalidade na edição.
- **Opções:** (a) manter; (b) tela para emitir cortesias com cota por evento.
- **Padrão:** (a).

- **Citada em:** T-07.01 Back

### P23 · Regras de transferência 🟡

- **Pergunta:** quem pode transferir e até quando?
- **Por que importa:** cambistas usam transferências.
- **Opções:** (a) só o dono do pedido, até 2 h antes do evento, sem limite de vezes; (b) uma transferência por ingresso; (c) o titular também pode.
- **Padrão:** (a).

- **Citada em:** T-04.01 Back

### P24 · Acesso ao pedido sem conta 🟡

- **Pergunta:** quem compra sem conta acessa o pedido como?
- **Por que importa:** no protótipo, basta saber o código. Isso expõe dados pessoais.
- **Opções:** (a) código + link com chave secreta (enviado por e-mail); (b) código + e-mail com código de confirmação; (c) exigir conta.
- **Padrão:** (a).

- **Citada em:** T-03.01 Back

### P25 · Consentimento de ofertas 🟡

- **Pergunta:** "Quero receber ofertas deste evento e do organizador" autoriza quem a enviar o quê?
- **Por que importa:** base legal (LGPD) dos comunicados e do "Avisar interessados".
- **Opções:** (a) consentimento para o organizador do evento, revogável, guardado com data e texto; (b) também para a plataforma.
- **Padrão:** (a).

- **Citada em:** T-03.01 Back, T-09.06 Back, RNF-28

### P26 · Prazos de retenção 🔴 (antes da produção)

- **Pergunta:** por quanto tempo guardamos cada tipo de dado?
- **Por que importa:** LGPD exige prazo e finalidade; fiscal exige guardar pedidos.
- **Opções:** tabela proposta ou outra definida pelo jurídico.
- **Padrão:** pedidos e financeiro 5 anos; KYC 5 anos após encerrar a conta; documento de meia 30 dias após o evento; leads
  sem consentimento 12 meses; logs de acesso e envios 6 meses (PA-10).

- **Citada em:** T-01.03 Back, T-09.06 Back, T-09.08 Back, PA-10, RNF-28

### P27 · Nota fiscal da taxa de serviço 🟡

- **Pergunta:** a plataforma emite NFS-e da taxa de serviço?
- **Por que importa:** obrigação fiscal provável; precisa de integração com prefeitura ou emissor.
- **Opções:** (a) fora agora, recibo por e-mail; (b) integrar um emissor (NFE.io, Focus NFe).
- **Padrão:** (a). Recomenda-se confirmar com a contabilidade.

- **Citada em:** T-03.01 Back

### P28 · Antifraude e limites de compra 🟡

- **Pergunta:** que proteção contra fraude e cambismo queremos?
- **Por que importa:** chargebacks e revenda.
- **Opções:** (a) antifraude do PSP, revisão manual acima da nota 70, 6 ingressos por pedido, rate limit; (b) também
  limite por CPF por evento; (c) fila virtual em vendas grandes.
- **Padrão:** (a); (b) e (c) quando houver eventos grandes.

- **Citada em:** RNF-21, RNF-23, T-03.01 Back, T-09.07 Back, RNF-18

### P29 · Pausar evento ⚪

- **Pergunta:** mantemos o "Pausar" do protótipo?
- **Por que importa:** pausar tira o evento da vitrine e exige nova análise.
- **Opções:** (a) manter; (b) pausar só as vendas, sem tirar a página.
- **Padrão:** (a).

- **Citada em:** T-05.02 Back

### P30 · O organizador edita o mapa? 🟡

- **Pergunta:** o organizador pode editar o mapa do local ou só ajustá-lo por evento?
- **Por que importa:** o editor completo é da equipe; liberar para o organizador muda permissões e suporte.
- **Opções:** (a) só envia a planta e faz ajustes por evento (fechar, bloquear, PcD), sem mexer em lugares vendidos; (b) editor completo.
- **Padrão:** (a).

- **Citada em:** T-05.05 Back

### P31 · Como vira o lote? 🔴

- **Pergunta:** os modos "ao esgotar", "na data" e "o que vier primeiro" se comportam como?
- **Por que importa:** no protótipo, "ao esgotar" e "o que vier primeiro" fazem a mesma coisa.
- **Opções:** (a) ao esgotar = só quando acaba; na data = só na data (sobra não vendida morre); o que vier primeiro = o que
  acontecer antes; (b) outra regra.
- **Padrão:** (a).

- **Citada em:** T-05.06 Back

### P32 · Ingresso offline no app do cliente ⚪

- **Pergunta:** o app do cliente mostra o ingresso sem internet?
- **Por que importa:** muitos chegam ao evento sem sinal.
- **Opções:** (a) QR guardado no aparelho e atualizado quando há rede; (b) só online.
- **Padrão:** (a) (RNF-35).

- **Citada em:** RNF-35

### P33 · O que o app do organizador faz? 🟡

- **Pergunta:** qual o escopo do app do organizador?
- **Por que importa:** define o RNF-34 e a prioridade das rotas para o outro desenvolvedor.
- **Opções:** (a) dashboard, participantes, check-in e equipe; (b) também criar e editar eventos.
- **Padrão:** (a).

- **Citada em:** RNF-34

### P34 · Notificações push ⚪

- **Pergunta:** usamos push nos apps? Com que serviço?
- **Por que importa:** lembrete, pedido pago, lista de espera.
- **Opções:** (a) Firebase Cloud Messaging (Android e iOS); (b) OneSignal; (c) sem push.
- **Padrão:** (a).

- **Citada em:** RNF-22, PA-06, RNF-35

### P35 · Nome do produto e domínio 🔴

- **Pergunta:** qual o nome comercial e o domínio definitivo?
- **Por que importa:** o documento usa `ingressos.com` (do pedido). Domínio muda Keycloak, e-mails (SPF/DKIM), deep links e SEO.
- **Opções:** (a) `ingressos.com` (se a empresa tem o domínio); (b) outro.
- **Padrão:** `ingressos.com` como provisório, trocado por variável de ambiente.

- **Citada em:** RNF-30

### P36 · Fuso horário 🟡

- **Pergunta:** os eventos podem ser em outros fusos do Brasil?
- **Por que importa:** o protótipo grava hora local sem fuso.
- **Opções:** (a) guardar em UTC e cada evento com o seu fuso (padrão `America/Sao_Paulo`); (b) tudo em horário de Brasília.
- **Padrão:** (a).

- **Citada em:** T-05.03 Back

### P37 · Qual gateway de pagamento? 🔴

- **Pergunta:** qual PSP vamos usar?
- **Por que importa:** muda taxas, antifraude, split, saques, prazo de integração e homologação.
- **Opções:** (a) Pagar.me; (b) Mercado Pago; (c) Asaas; (d) outro. Critérios: Pix e boleto, cartão com 3DS, antifraude,
  transferências para saques, webhooks assinados, sandbox, preço.
- **Padrão:** decisão até o início da fase 5; o código usa a interface `GatewayPagamento` com simulador.

- **Citada em:** RNF-21, T-09.07 Back

### P38 · Taxa diferente por organizador 🟡

- **Pergunta:** a taxa de 10% pode mudar por organizador?
- **Por que importa:** negociações comerciais com grandes produtores.
- **Opções:** (a) 10% padrão e taxa própria definida pelo admin; (b) taxa única.
- **Padrão:** (a).

- **Citada em:** T-09.03 Back, T-09.07 Back

### P39 · Limites de comunicados e contato ⚪

- **Pergunta:** quantos comunicados o organizador pode mandar e quantas mensagens um visitante pode enviar?
- **Por que importa:** spam derruba a reputação do domínio de e-mail.
- **Opções:** (a) 3 comunicados por evento por dia; contato 3 por hora por IP; (b) sem limite.
- **Padrão:** (a).

- **Citada em:** T-02.03 Back, T-07.01 Back

### P40 · Quem recebe o "Avisar interessados"? 🟡

- **Pergunta:** o botão do dashboard avisa quem?
- **Por que importa:** no protótipo, avisa todos os interessados. Sem consentimento é ilegal (LGPD).
- **Opções:** (a) só quem aceitou ofertas daquele organizador, enviado pela plataforma, 1 vez por evento a cada 7 dias;
  (b) também quem está na lista de espera de outros eventos.
- **Padrão:** (a).

- **Citada em:** T-05.01 Back
