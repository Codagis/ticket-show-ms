package br.com.ticketshow.migration;

import br.com.ticketshow.support.PostgresTestSupport;
import org.flywaydb.core.Flyway;
import org.flywaydb.core.api.output.MigrateResult;
import org.junit.jupiter.api.AfterEach;
import org.postgresql.Driver;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.env.YamlPropertySourceLoader;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.env.PropertySource;
import org.springframework.core.io.ClassPathResource;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.SimpleDriverDataSource;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Sobe um banco vazio até a última versão com os dados de demonstração, como faz o perfil dev (RNF-03), e garante
 * que o seed é idempotente e que só o perfil dev o carrega.
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 16/12/2026
 */
@SpringBootTest
class DemoSeedTest extends PostgresTestSupport {

	private static final String EMPTY_DATABASE = "ticket_show_seed_check";

	private static final String[] DEV_LOCATIONS = {"classpath:db/migration", "classpath:db/seed"};

	@Autowired
	private JdbcTemplate jdbc;

	@Value("${spring.datasource.url}")
	private String applicationUrl;

	private JdbcTemplate emptyDatabase;

	@BeforeEach
	void createEmptyDatabase() {
		jdbc.execute("drop database if exists " + EMPTY_DATABASE + " with (force)");
		jdbc.execute("create database " + EMPTY_DATABASE);
		emptyDatabase = new JdbcTemplate(new SimpleDriverDataSource(new Driver(), emptyDatabaseUrl(), "postgres", "postgres"));
	}

	@AfterEach
	void dropEmptyDatabase() {
		jdbc.execute("drop database if exists " + EMPTY_DATABASE + " with (force)");
	}

	@Test
	void anEmptyDatabaseMigratesToTheLatestVersionWithTheDemoAccounts() throws IOException {
		MigrateResult result = devFlyway().migrate();

		List<Integer> versions = MigrationConventionTest.versionsOf(MigrationConventionTest.fileNames(Path.of("src/main/resources/db/migration")));
		assertThat(result.success).isTrue();
		assertThat(result.targetSchemaVersion).isEqualTo(String.valueOf(versions.getLast()));
		assertThat(emails()).containsExactly(
				"admin@demo.com", "ana@demo.com", "aprender@demo.com", "correr@demo.com", "editor@demo.com",
				"noite@demo.com", "org@demo.com", "palco@demo.com");
		assertThat(count("select count(*) from user_role where user_id = '01940000-0000-7000-8000-000000000001' and role = 'PLATFORM_SUPER_ADMIN'")).isEqualTo(1);
		assertThat(count("select count(*) from organizer")).isEqualTo(5);
		assertThat(count("select count(*) from organizer where status = 'VERIFIED' and verified_at is not null")).isEqualTo(3);
		assertThat(count("select count(*) from bank_account")).isEqualTo(5);
		assertThat(count("select count(*) from organizer_member where email = 'editor@demo.com' and status = 'ACTIVE' and role = 'EDITOR'")).isEqualTo(1);
	}

	@Test
	void runningTheSeedAgainNeitherDuplicatesNorOverwritesData() throws IOException {
		devFlyway().migrate();
		emptyDatabase.update("update organizer set public_name = 'Nome alterado na tela' where id = '01940000-0000-7000-8000-000000000011'");

		MigrateResult secondRun = devFlyway().migrate();
		emptyDatabase.execute(Files.readString(Path.of("src/main/resources/db/seed/R__demo_accounts.sql"), StandardCharsets.UTF_8));

		assertThat(secondRun.migrationsExecuted).isZero();
		assertThat(count("select count(*) from \"user\"")).isEqualTo(8);
		assertThat(count("select count(*) from organizer_member")).isEqualTo(2);
		assertThat(emptyDatabase.queryForObject("select public_name from organizer where id = '01940000-0000-7000-8000-000000000011'", String.class))
				.isEqualTo("Nome alterado na tela");
	}

	@Test
	void onlyTheDevProfileLoadsTheDemoData() throws IOException {
		List<PropertySource<?>> documents = new YamlPropertySourceLoader().load("application", new ClassPathResource("application.yml"));

		List<Object> seedLocations = documents.stream()
				.filter(document -> document.containsProperty("spring.flyway.locations"))
				.map(document -> document.getProperty("spring.config.activate.on-profile") + "=" + document.getProperty("spring.flyway.locations"))
				.map(Object.class::cast)
				.toList();

		assertThat(seedLocations).containsExactly("null=classpath:db/migration", "dev=" + String.join(",", DEV_LOCATIONS), "prod=classpath:db/migration");
		assertThat(jdbc.queryForObject("select count(*) from flyway_schema_history where script like 'R\\_\\_%'", Integer.class)).isZero();
	}

	private Flyway devFlyway() {
		return Flyway.configure()
				.dataSource(emptyDatabaseUrl(), "postgres", "postgres")
				.locations(DEV_LOCATIONS)
				.load();
	}

	private String emptyDatabaseUrl() {
		return applicationUrl.replaceFirst("/postgres(?=\\?|$)", "/" + EMPTY_DATABASE);
	}

	private List<String> emails() {
		return emptyDatabase.queryForList("select email from \"user\" order by email", String.class);
	}

	private Integer count(String sql) {
		return emptyDatabase.queryForObject(sql, Integer.class);
	}

}
