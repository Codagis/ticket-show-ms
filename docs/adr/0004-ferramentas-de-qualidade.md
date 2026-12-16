# ADR-0004: Checkstyle, ErrorProne, JaCoCo e PostgreSQL embutido

- **Data:** 16/12/2026
- **Situação:** Aceito
- **Card:** RNF-02

## Contexto
O RNF-02 pede Spotless com Google Java Format, Checkstyle, ErrorProne, Testcontainers e cobertura mínima de 70%
nas regras. O Google Java Format indenta com 2 espaços e não verifica as regras das normas (sem `else`, sem
ternário, só o Javadoc do tipo); as normas usam tabulação e PostgreSQL embutido (zonky) nos testes.

## Decisão
- **Checkstyle** configurado com as regras das normas (`config/checkstyle/checkstyle.xml`), na fase `validate`,
  no código principal e nos testes. Sem Spotless/Google Java Format.
- **ArchUnit** para o que o Checkstyle não enxerga: sem `@Autowired` em campo e sem setters em entidades.
- **ErrorProne** no compilador (flags do javac em `.mvn/jvm.config`).
- **JaCoCo**: no mínimo 70% de linhas cobertas nas classes de `entity`, `vo` e `service` (`./mvnw verify`).
- **PostgreSQL 17 embutido** nos testes, não Testcontainers: não exige Docker no computador nem no CI.
- **CI** em GitHub Actions (`.github/workflows/ci.yml`) rodando `./mvnw verify` em cada PR.

## Consequências
O build local e o CI barram as mesmas violações. Para o merge ficar bloqueado, o job `verify` precisa ser marcado
como obrigatório na proteção da branch no GitHub. O pipeline completo (imagem, deploy) é o RNF-31.
