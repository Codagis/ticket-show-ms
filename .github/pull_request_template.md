<!-- Título no formato de commit convencional: feat(order): adiciona reserva de lugares -->

## Card

<!-- Link do card no Trello (T-AA.NN, RNF-NN ou PA-NN). -->

## O que muda

<!-- O que foi feito e por quê, em poucas linhas. Decisões tomadas e perguntas (P-xx) assumidas pelo padrão. -->

## Endpoints

<!-- Um bloco por endpoint: método e rota, quem pode, pedido, respostas e erros (status e code). "Nenhum" se não houver. -->

## Banco de dados

<!-- Migration nova (V14+), tabelas e colunas afetadas, impacto em dados existentes. "Nenhuma" se não houver. -->

## Como testar

<!-- Totais do ./mvnw verify e os passos manuais (Postman / SQL de docs/postman). -->

## Riscos

<!-- Segurança, LGPD, contrato com o front, outros módulos afetados. -->

## Checklist (NORMAS §18)

- [ ] Branch `<TIPO>_<4_PALAVRAS>` e commits em Conventional Commits
- [ ] `./mvnw verify` verde: Checkstyle, ErrorProne, testes, ArchUnit e cobertura
- [ ] Javadoc único em cada tipo novo, sem `else`, ternário ou setters no domínio
- [ ] Mudança de esquema só por migration nova
- [ ] Endpoints novos protegidos e com teste de acesso negado
- [ ] Nenhum segredo, token ou dado pessoal no código, nos logs ou no PR
- [ ] README, histórias e Postman atualizados quando o comportamento mudou
