package br.com.ticketshow.contract;

import br.com.ticketshow.commons.enums.ErrorCode;
import br.com.ticketshow.support.PostgresTestSupport;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.json.JsonMapper;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;
import java.util.stream.StreamSupport;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * O contrato real da API (RNF-04), como em dev: publicado sem login em /v1/openapi.json, com o catálogo de erros,
 * autenticação Bearer e toda rota com exemplos e erros. Grava target/openapi.json, que o CI publica como artefato.
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 16/12/2026
 */
@SpringBootTest(properties = {"springdoc.api-docs.enabled=true", "springdoc.swagger-ui.enabled=true"})
@AutoConfigureMockMvc
class OpenApiDocumentTest extends PostgresTestSupport {

	private static final JsonMapper JSON = JsonMapper.builder().build();

	@Autowired
	private MockMvc mvc;

	@Test
	void theContractIsPublishedWithoutLoginAndSavedForTheCi() throws Exception {
		String document = mvc.perform(get("/v1/openapi.json"))
				.andExpect(status().isOk())
				.andReturn().getResponse().getContentAsString(StandardCharsets.UTF_8);

		Files.writeString(Path.of("target/openapi.json"), document, StandardCharsets.UTF_8);
		JsonNode openApi = JSON.readTree(document);
		assertThat(openApi.path("info").path("title").asString()).isEqualTo("Ticket Show API");
		assertThat(openApi.path("components").path("securitySchemes").path("bearer").path("scheme").asString()).isEqualTo("bearer");
	}

	@Test
	void theErrorBodyPublishesTheWholeCatalogAsAnEnum() throws Exception {
		JsonNode problem = openApi().path("components").path("schemas").path("ApiProblem");
		List<String> published = StreamSupport.stream(problem.path("properties").path("code").path("enum").spliterator(), false)
				.map(JsonNode::asString)
				.toList();

		assertThat(published).containsExactlyElementsOf(Arrays.stream(ErrorCode.values()).map(Enum::name).toList());
		assertThat(problem.path("properties").properties()).extracting(property -> property.getKey())
				.containsExactly("type", "title", "status", "detail", "instance", "code", "fields", "traceId");
	}

	@Test
	void everyRouteHasRequestAndResponseExamplesAndTheStandardErrors() throws Exception {
		assertThat(ContractRules.violations(openApi())).isEmpty();
	}

	@Test
	void theInteractiveDocumentationOpensWithoutLogin() throws Exception {
		mvc.perform(get("/v1/docs")).andExpect(status().is3xxRedirection());
	}

	@Test
	void everyOtherRouteStillRequiresLogin() throws Exception {
		mvc.perform(get("/v1/me")).andExpect(status().isUnauthorized());
	}

	private JsonNode openApi() throws Exception {
		return JSON.readTree(mvc.perform(get("/v1/openapi.json")).andReturn().getResponse().getContentAsString(StandardCharsets.UTF_8));
	}

}
