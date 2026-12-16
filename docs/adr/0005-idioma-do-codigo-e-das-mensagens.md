# ADR-0005: código em inglês, mensagens em pt-BR

- **Data:** 16/12/2026
- **Situação:** Aceito
- **Card:** RNF-01, RNF-02

## Contexto
O RNF-02 sugere nomes do domínio em português; as normas pedem código em inglês e as tabelas já foram criadas em
inglês. As normas copiadas falavam em português europeu.

## Decisão
Classes, métodos, variáveis, pacotes, tabelas e colunas em inglês. Mensagens exibidas ao usuário (erros da API,
e-mails) em **português do Brasil**.

## Consequências
Os cards usam termos em português (pedido, ingresso, lote): o mapa termo → nome no código está no README (módulos)
e no `docs/MODELO_DE_DADOS.md` (tabelas).
