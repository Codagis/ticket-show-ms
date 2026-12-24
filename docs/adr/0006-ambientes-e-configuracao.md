# ADR-0006: ambientes local, staging e produção

- **Data:** 24/12/2026
- **Situação:** Aceito (segredos de staging/produção: Proposto)
- **Card:** RNF-29

## Contexto
O card pede `local`, `staging` e `producao` separados, configuração por variáveis de ambiente (12-factor), segredos
fora do Git (SOPS/age ou cofre), produção sem rotas de sandbox e varredura de segredos (gitleaks) no CI.

## Decisão
- Três perfis Spring: `dev` (local, já existente; não renomeado para não quebrar compose, IntelliJ e seed), `staging`
  e `prod`. Cada um fixa `ticket-show.environment.name` (`LOCAL`, `STAGING`, `PRODUCTION`).
- Em `staging` e `prod` o banco e o Keycloak vêm só de variáveis de ambiente (`DB_URL`, `DB_USERNAME`,
  `DB_PASSWORD`, `KEYCLOAK_ISSUER`, `KEYCLOAK_JWK_SET_URI`), sem padrão local: faltou variável, a API não sobe.
  `server.forward-headers-strategy=framework` (atrás do balanceador).
- O documento `prod` é o último do `application.yml`: ligado junto com `dev` por engano, ele vence (sem seed, sem
  OpenAPI, sem sandbox).
- Rotas de simulação (`/v1/sandbox/**`) ficam em beans `@SandboxOnly`, criados só com
  `ticket-show.environment.sandbox-enabled=true` (dev e staging). Sandbox ligado em produção impede a subida.
- CI: job `secrets` com gitleaks no histórico inteiro.
- Segredos de staging e produção: **proposto** usar o gerenciador de segredos da hospedagem (injetados como
  variáveis de ambiente). SOPS/age só se a equipe precisar versionar segredos cifrados; decidir quando a
  hospedagem for escolhida.

## Consequências
Um mesmo artefato roda nos três ambientes mudando só variáveis. Configuração nova de staging/produção precisa
entrar como variável (e no README). PSP sandbox e e-mail restrito em staging ficam para os cards de pagamento
e e-mail (RNF-22), usando `ticket-show.environment`.
