package br.com.ticketshow.contract;

import br.com.ticketshow.support.PostgresTestSupport;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.env.YamlPropertySourceLoader;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.env.PropertySource;
import org.springframework.core.io.ClassPathResource;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

import java.io.IOException;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * Fora de dev e staging (produção) a documentação fica fechada: as rotas do OpenAPI e do Swagger UI não existem.
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 16/12/2026
 */
@SpringBootTest
@AutoConfigureMockMvc
class OpenApiDisabledTest extends PostgresTestSupport {

	@Autowired
	private MockMvc mvc;

	@Test
	void theContractIsNotPublishedOutsideDevAndStaging() throws Exception {
		mvc.perform(get("/v1/openapi.json")).andExpect(status().isNotFound());
	}

	@Test
	void theInteractiveDocumentationIsNotPublishedOutsideDevAndStaging() throws Exception {
		mvc.perform(get("/v1/docs")).andExpect(status().isNotFound());
	}

	@Test
	void onlyDevAndStagingTurnTheDocumentationOn() throws IOException {
		List<PropertySource<?>> documents = new YamlPropertySourceLoader().load("application", new ClassPathResource("application.yml"));
		List<String> enabledBy = documents.stream()
				.filter(document -> document.containsProperty("springdoc.api-docs.enabled"))
				.map(document -> document.getProperty("spring.config.activate.on-profile") + "=" + document.getProperty("springdoc.api-docs.enabled"))
				.toList();

		assertThat(enabledBy).containsExactly("null=false", "dev | staging=true", "prod=false");
	}

}
