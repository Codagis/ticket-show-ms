# ADR-0003: dinheiro em centavos (`bigint`)

- **Data:** 16/12/2026
- **Situação:** Aceito
- **Card:** modelagem de dados (REGRAS §5.4)

## Contexto
As normas copiadas previam `numeric`/`BigDecimal`. Os cálculos de taxa e repasse (REGRAS §8) arredondam por
centavo e o gateway trabalha em centavos.

## Decisão
Valores em centavos inteiros: `long` no Java, `bigint` no banco, colunas com sufixo `_cents` (R$ 120,00 = 12000).
Percentuais (taxa de serviço) em `numeric(5,2)`.

## Consequências
Sem erro de ponto flutuante e sem escala a configurar; a formatação para reais fica na borda (DTO/front).
