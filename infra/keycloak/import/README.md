# Realm do Ticket Show

`ticket-show-realm.json` é o realm versionado (RNF-16): o Keycloak o importa ao subir (`start-dev --import-realm`)
se o realm ainda não existir no banco dele. Vale para todos os ambientes; URLs e segredo vêm de variáveis
(`TS_URL_*`, `TS_APP_*_REDIRECT`, `KC_TICKET_SHOW_MS_SECRET`, `KC_SMTP_*`). As contas de demonstração ficam à
parte, em `../demo`, e só o compose de dev as monta. Detalhes na secção «Keycloak (RNF-16)» do README da raiz.
