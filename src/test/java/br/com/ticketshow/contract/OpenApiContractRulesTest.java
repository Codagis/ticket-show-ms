package br.com.ticketshow.contract;

import br.com.ticketshow.support.PostgresTestSupport;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.annotation.Import;
import org.springframework.http.HttpStatus;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.json.JsonMapper;

import java.nio.charset.StandardCharsets;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;

/**
 * Prova as regras do contrato com rotas de exemplo: a rota documentada passa, a rota sem exemplos é apontada, e
 * toda rota recebe as respostas de erro padrão no formato {@code application/problem+json}.
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 16/12/2026
 */
@SpringBootTest(properties = "springdoc.api-docs.enabled=true")
@AutoConfigureMockMvc
@Import(OpenApiContractRulesTest.SampleController.class)
class OpenApiContractRulesTest extends PostgresTestSupport {

	private static final JsonMapper JSON = JsonMapper.builder().build();

	@Autowired
	private MockMvc mvc;

	@Test
	void aDocumentedRoutePassesAndARouteWithoutExamplesIsReported() throws Exception {
		assertThat(ContractRules.violations(openApi())).containsExactly(
				"GET /v1/contract-sample/undocumented: resposta 200 sem exemplo");
	}

	@Test
	void everyRouteReceivesTheStandardErrorsWithTheProblemBody() throws Exception {
		JsonNode responses = openApi().path("paths").path("/v1/contract-sample").path("post").path("responses");

		assertThat(responses.properties()).extracting(response -> response.getKey())
				.contains("201", "400", "401", "403", "404", "409", "422", "429", "500");
		JsonNode businessRule = responses.path("422").path("content").path("application/problem+json");
		assertThat(businessRule.path("schema").path("$ref").asString()).isEqualTo("#/components/schemas/ApiProblem");
		assertThat(businessRule.path("example").path("code").asString()).isEqualTo("KYC_PENDENTE");
		assertThat(responses.path("400").path("content").path("application/problem+json").path("example").path("fields").isObject()).isTrue();
	}

	private JsonNode openApi() throws Exception {
		return JSON.readTree(mvc.perform(get("/v1/openapi.json")).andReturn().getResponse().getContentAsString(StandardCharsets.UTF_8));
	}

	/**
	 * Rotas de exemplo, só para este teste: uma com exemplos de pedido e resposta, outra sem.
	 *
	 * @author kauaferr0412
	 * @version 1.0.0
	 * @since 16/12/2026
	 */
	@RestController
	static class SampleController {

		@PostMapping("/v1/contract-sample")
		@ResponseStatus(HttpStatus.CREATED)
		@io.swagger.v3.oas.annotations.parameters.RequestBody(content = @Content(examples = @ExampleObject(value = "{\"name\": \"Festival de Jazz\"}")))
		@ApiResponse(responseCode = "201", description = "Criado", content = @Content(examples = @ExampleObject(value = "{\"name\": \"Festival de Jazz\"}")))
		SampleBody create(@RequestBody SampleBody body) {
			return body;
		}

		@GetMapping("/v1/contract-sample/undocumented")
		SampleBody undocumented() {
			return new SampleBody("sem exemplo");
		}

	}

	/**
	 * Corpo das rotas de exemplo.
	 *
	 * @author kauaferr0412
	 * @version 1.0.0
	 * @since 16/12/2026
	 */
	record SampleBody(String name) {
	}

}
