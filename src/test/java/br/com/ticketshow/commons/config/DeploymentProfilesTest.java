package br.com.ticketshow.commons.config;

import br.com.ticketshow.commons.annotation.SandboxOnly;
import br.com.ticketshow.commons.enums.DeploymentEnvironment;
import org.junit.jupiter.api.Test;
import org.springframework.boot.Banner;
import org.springframework.boot.WebApplicationType;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.logging.LoggingSystem;
import org.springframework.boot.test.context.runner.ApplicationContextRunner;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.ConfigurableEnvironment;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * Perfis de ambiente do RNF-29: dev, staging e prod com o ambiente e o sandbox certos; staging e prod sem padrões locais (variável obrigatória); prod vence o dev ligado por engano; sandbox em produção impede a subida; @SandboxOnly some sem a flag.
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 24/12/2026
 */
class DeploymentProfilesTest {

	private static ConfigurableApplicationContext start(String[] profiles, String... arguments) {
		System.setProperty(LoggingSystem.SYSTEM_PROPERTY, LoggingSystem.NONE);
		try {
			return new SpringApplicationBuilder(DeploymentConfig.class)
					.web(WebApplicationType.NONE)
					.bannerMode(Banner.Mode.OFF)
					.logStartupInfo(false)
					.profiles(profiles)
					.run(arguments);
		}
		finally {
			System.clearProperty(LoggingSystem.SYSTEM_PROPERTY);
		}
	}

	private static DeploymentProperties deployment(String... profiles) {
		try (ConfigurableApplicationContext context = start(profiles)) {
			return context.getBean(DeploymentProperties.class);
		}
	}

	private static ConfigurableEnvironment environment(String... profiles) {
		try (ConfigurableApplicationContext context = start(profiles)) {
			return context.getEnvironment();
		}
	}

	@Test
	void eachProfileRunsInItsEnvironment() {
		assertThat(deployment("dev")).isEqualTo(new DeploymentProperties(DeploymentEnvironment.LOCAL, true));
		assertThat(deployment("staging")).isEqualTo(new DeploymentProperties(DeploymentEnvironment.STAGING, true));
		assertThat(deployment("prod")).isEqualTo(new DeploymentProperties(DeploymentEnvironment.PRODUCTION, false));
	}

	@Test
	void stagingAndProductionTakeEverythingFromEnvironmentVariables() {
		ConfigurableEnvironment production = environment("prod");

		assertThatThrownBy(() -> production.getProperty("spring.datasource.url")).hasMessageContaining("DB_URL");
		assertThatThrownBy(() -> production.getProperty("ticket-show.security.issuer")).hasMessageContaining("KEYCLOAK_ISSUER");
		assertThat(production.getProperty("server.forward-headers-strategy")).isEqualTo("framework");
		assertThatThrownBy(() -> environment("staging").getProperty("spring.datasource.password")).hasMessageContaining("DB_PASSWORD");
		assertThat(environment("dev").getProperty("server.forward-headers-strategy")).isNull();
	}

	@Test
	void productionWinsWhenDevIsTurnedOnByMistake() {
		ConfigurableEnvironment mixed = environment("dev", "prod");

		assertThat(mixed.getProperty("spring.flyway.locations")).isEqualTo("classpath:db/migration");
		assertThat(mixed.getProperty("springdoc.api-docs.enabled")).isEqualTo("false");
		assertThat(mixed.getProperty("ticket-show.environment.sandbox-enabled")).isEqualTo("false");
		assertThat(mixed.getProperty("ticket-show.environment.name")).isEqualTo("PRODUCTION");
	}

	@Test
	void productionDoesNotStartWithTheSandboxOn() {
		assertThatThrownBy(() -> start(new String[] {"prod"}, "--ticket-show.environment.sandbox-enabled=true").close())
				.hasStackTraceContaining("As rotas de sandbox não podem ficar ligadas em produção.");
	}

	@Test
	void sandboxOnlyBeansExistOnlyWithTheFlag() {
		ApplicationContextRunner runner = new ApplicationContextRunner().withUserConfiguration(SimulatedPayment.class);

		runner.withPropertyValues("ticket-show.environment.sandbox-enabled=true")
				.run(context -> assertThat(context).hasSingleBean(SimulatedPayment.class));
		runner.withPropertyValues("ticket-show.environment.sandbox-enabled=false")
				.run(context -> assertThat(context).doesNotHaveBean(SimulatedPayment.class));
		runner.run(context -> assertThat(context).doesNotHaveBean(SimulatedPayment.class));
	}

	/**
	 * Rota de simulação de exemplo, só para o teste do @SandboxOnly.
	 *
	 * @author kauaferr0412
	 * @version 1.0.0
	 * @since 24/12/2026
	 */
	@SandboxOnly
	@Configuration(proxyBeanMethods = false)
	static class SimulatedPayment {

	}

}
