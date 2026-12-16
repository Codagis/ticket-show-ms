# Realms importados pelo Keycloak local

O contêiner `ticket-show-keycloak` importa, ao subir, todo `*.json` desta pasta (`start-dev --import-realm`).
O realm do Ticket Show (clientes PKCE, papéis e as contas de demonstração com os mesmos ids do seed
`db/seed/R__demo_accounts.sql`) entra aqui no RNF-16. Realm que já existe no Keycloak não é sobrescrito.
