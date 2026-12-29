# Registros de decisão de arquitetura (ADR)

Uma decisão por arquivo, numerada e nunca apagada: se mudar, cria-se um ADR novo que **substitui** o anterior
(e o antigo passa a «Substituído por ADR-NNNN»).

| ADR | Decisão | Situação |
|---|---|---|
| [0001](0001-normas-do-projeto.md) | As NORMAS de desenvolvimento são o padrão do back-end | Aceito |
| [0002](0002-modulos-verificados-com-archunit.md) | Módulos verificados com ArchUnit, não Spring Modulith | Aceito |
| [0003](0003-dinheiro-em-centavos.md) | Dinheiro em centavos (`bigint`) | Aceito |
| [0004](0004-ferramentas-de-qualidade.md) | Checkstyle, ErrorProne, JaCoCo e PostgreSQL embutido | Aceito |
| [0005](0005-idioma-do-codigo-e-das-mensagens.md) | Código em inglês, mensagens em pt-BR | Aceito |
| [0006](0006-ambientes-e-configuracao.md) | Perfis dev, staging e prod; sandbox só fora de produção | Aceito |

## Modelo

```markdown
# ADR-NNNN: título curto

- **Data:** dd/MM/aaaa
- **Situação:** Proposto | Aceito | Substituído por ADR-NNNN
- **Card:** RNF-NN / T-AA.NN

## Contexto
O problema e as restrições.

## Decisão
O que foi decidido.

## Consequências
O que fica mais fácil, o que fica mais difícil e o que precisa ser feito.
```
