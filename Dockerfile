# Imagem da API (docker compose --profile app up). Build em duas etapas: compila com o JDK e roda só com o JRE,
# como usuário sem privilégios. Testes e Checkstyle rodam no CI (./mvnw verify), não aqui.
FROM eclipse-temurin:25-jdk AS build
WORKDIR /workspace
COPY mvnw pom.xml ./
COPY .mvn .mvn
COPY config config
COPY src src
RUN --mount=type=cache,target=/root/.m2 ./mvnw -B -q -DskipTests -Dcheckstyle.skip -Djacoco.skip package

FROM eclipse-temurin:25-jre
RUN useradd --system --uid 10001 --no-create-home ticketshow
WORKDIR /app
COPY --from=build /workspace/target/ticket-show-ms-*.jar app.jar
USER ticketshow
EXPOSE 8080
ENTRYPOINT ["java", "-XX:MaxRAMPercentage=75", "-jar", "/app/app.jar"]
