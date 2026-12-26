package br.com.ticketshow.security.config;

import br.com.ticketshow.commons.service.ErrorMetrics;
import br.com.ticketshow.support.SecurityTestSupport;
import io.micrometer.core.instrument.MeterRegistry;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.mock.web.MockFilterChain;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpServletResponse;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.test.web.servlet.MockMvc;

import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * Métricas e health do RNF-32: health público só com o status; /actuator/prometheus só com o token do coletor (nem anônimo, nem token errado, nem token do Keycloak); erros contados por código; demais endpoints do actuator fechados.
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 26/12/2026
 */
@SpringBootTest(properties = {"ticket-show.metrics.scrape-token=token-do-coletor", "ticket-show.jobs.enabled=false"})
@AutoConfigureMockMvc
class MetricsEndpointTest extends SecurityTestSupport {

	private static final String SCRAPER = "Bearer token-do-coletor";

	@Autowired
	private MockMvc mvc;

	@Autowired
	private MeterRegistry registry;

	@Test
	void healthIsPublicAndShowsOnlyTheStatus() throws Exception {
		mvc.perform(get("/actuator/health"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.status").value("UP"))
				.andExpect(jsonPath("$.components").doesNotExist());
		mvc.perform(get("/actuator/health/liveness")).andExpect(status().isOk());
	}

	@Test
	void scraperReadsPrometheusMetricsWithLatencyHistogramAndErrorsByCode() throws Exception {
		mvc.perform(get("/v1/rota-que-nao-existe").header("Authorization", bearer(UUID.randomUUID().toString())));
		mvc.perform(get("/v1/rota-que-nao-existe"));

		mvc.perform(get("/actuator/prometheus").header("Authorization", SCRAPER))
				.andExpect(status().isOk())
				.andExpect(content().string(containsString("http_server_requests_seconds_bucket")))
				.andExpect(content().string(containsString("ticketshow_api_errors_total")))
				.andExpect(content().string(containsString("code=\"AUTH_NAO_AUTENTICADO\"")))
				.andExpect(content().string(containsString("application=\"ticket-show-ms\"")));
	}

	@Test
	void prometheusWithoutTokenIsUnauthorized() throws Exception {
		mvc.perform(get("/actuator/prometheus"))
				.andExpect(status().isUnauthorized())
				.andExpect(jsonPath("$.code").value("AUTH_NAO_AUTENTICADO"));
	}

	@Test
	void prometheusWithWrongTokenIsUnauthorized() throws Exception {
		mvc.perform(get("/actuator/prometheus").header("Authorization", "Bearer outro-token"))
				.andExpect(status().isUnauthorized());
	}

	@Test
	void keycloakTokenDoesNotOpenTheMetrics() throws Exception {
		String subject = UUID.randomUUID().toString();
		user(subject, "PLATFORM_SUPER_ADMIN");

		mvc.perform(get("/actuator/prometheus").header("Authorization", bearer(subject)))
				.andExpect(status().isUnauthorized());
	}

	@Test
	void otherActuatorEndpointsAreClosedEvenForTheScraper() throws Exception {
		mvc.perform(get("/actuator/env").header("Authorization", SCRAPER))
				.andExpect(status().isForbidden())
				.andExpect(jsonPath("$.code").value("AUTH_SEM_PERMISSAO"));
		mvc.perform(get("/actuator/env")).andExpect(status().isUnauthorized());
	}

	@Test
	void everyErrorResponseIsCountedByCode() throws Exception {
		double before = errors("RECURSO_NAO_ENCONTRADO");
		String subject = UUID.randomUUID().toString();
		user(subject, "PARTICIPANT");

		mvc.perform(get("/v1/rota-que-nao-existe").header("Authorization", bearer(subject)))
				.andExpect(status().isNotFound());

		assertThat(errors("RECURSO_NAO_ENCONTRADO")).isEqualTo(before + 1);
	}

	@Test
	void withoutConfiguredTokenNobodyIsAuthenticated() throws Exception {
		MetricsTokenFilter filter = new MetricsTokenFilter(new MetricsProperties(""));
		MockHttpServletRequest request = new MockHttpServletRequest("GET", "/actuator/prometheus");
		request.addHeader("Authorization", "Bearer ");
		try {
			filter.doFilter(request, new MockHttpServletResponse(), new MockFilterChain());
			assertThat(SecurityContextHolder.getContext().getAuthentication()).isNull();
		}
		finally {
			SecurityContextHolder.clearContext();
		}
	}

	private double errors(String code) {
		return registry.find(ErrorMetrics.METRIC).tag("code", code).counters().stream()
				.mapToDouble(counter -> counter.count())
				.sum();
	}

}
