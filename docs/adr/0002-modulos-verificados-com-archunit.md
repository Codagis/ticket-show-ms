# ADR-0002: módulos verificados com ArchUnit, não Spring Modulith

- **Data:** 16/12/2026
- **Situação:** Aceito
- **Card:** RNF-01 (P2)

## Contexto
O RNF-01 pede que o build falhe quando um módulo usa classe interna de outro e sugere Spring Modulith. As normas
definem a estrutura de cada módulo (`entity`, `service`, `repository`…), que o Modulith trataria toda como interna.

## Decisão
Pacote base `br.com.ticketshow`, um subpacote por módulo, nomes em inglês. `ModularArchitectureTest` (ArchUnit, só
nos testes) falha o build se um módulo usar `repository`, `controller`, `config` ou `job` de outro, se o `commons`
depender de um módulo ou se surgir pacote fora dos módulos declarados.

## Consequências
Regras sob medida para as normas, sem runtime extra. Não há tabela de eventos publicados do Modulith: se a
comunicação por eventos de domínio for necessária, decidir num ADR novo.
