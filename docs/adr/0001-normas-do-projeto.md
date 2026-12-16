# ADR-0001: as NORMAS de desenvolvimento são o padrão do back-end

- **Data:** 16/12/2026
- **Situação:** Aceito
- **Card:** RNF-02 (P1)

## Contexto
Os cards trazem um «Como implementar» genérico (Spring Boot 3.x, Spring Modulith, `br.com.ticketeira`,
Testcontainers, Google Java Format) e a P1 perguntava onde estavam as normas da empresa.

## Decisão
`docs/NORMAS_DE_DESENVOLVIMENTO.md` é o padrão obrigatório e prevalece sobre o «Como implementar» dos cards. O que
os cards pedem e as normas contrariam é decidido caso a caso e registrado num ADR.

## Consequências
Cada card é implementado contra as normas; divergências viram ADR. O documento de segurança citado na P1
(`SEGURANCA_BACKEND_REFERENCIA.md`) ainda não existe: até chegar, valem as seções de segurança das normas.
