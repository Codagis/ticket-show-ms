package br.com.ticketshow.commons.config;

import br.com.ticketshow.commons.enums.ErrorCode;
import br.com.ticketshow.commons.exception.DomainGuard;
import br.com.ticketshow.commons.exception.DomainRuleViolationException;
import br.com.ticketshow.commons.exception.ResourceConflictException;
import br.com.ticketshow.support.SecurityTestSupport;
import jakarta.servlet.RequestDispatcher;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.system.CapturedOutput;
import org.springframework.boot.test.system.OutputCaptureExtension;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.not;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * Contrato de erros do RNF-19 (REGRAS §5.2): toda falha sai como ApiProblem em application/problem+json, com código
 * do catálogo, mensagem em pt-BR, fields em validação e o traceId que aparece no cabeçalho X-Request-Id e no log.
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 20/12/2026
 */
@SpringBootTest
@AutoConfigureMockMvc
@ExtendWith(OutputCaptureExtension.class)
@Import(ApiErrorContractTest.SampleRoutes.class)
class ApiErrorContractTest extends SecurityTestSupport {

	private static final String BASE = "/v1/exemplo-erros";

	@Autowired
	private MockMvc mvc;

	private ResultActions call(MockHttpServletRequestBuilder request) throws Exception {
		return mvc.perform(request.header("Authorization", bearer(UUID.randomUUID().toString())));
	}

	private static MockHttpServletRequestBuilder json(String path, String body) {
		return post(BASE + path).contentType(MediaType.APPLICATION_JSON).content(body);
	}

	private static void problem(ResultActions result, int status, ErrorCode code) throws Exception {
		MvcResult response = result
				.andExpect(status().is(status))
				.andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_PROBLEM_JSON))
				.andExpect(jsonPath("$.status").value(status))
				.andExpect(jsonPath("$.code").value(code.name()))
				.andExpect(jsonPath("$.title").value(code.getLabel()))
				.andExpect(jsonPath("$.detail").isNotEmpty())
				.andExpect(jsonPath("$.traceId").isNotEmpty())
				.andReturn();
		assertThat(response.getResponse().getContentAsString()).contains(response.getResponse().getHeader("X-Request-Id"));
	}

	@Test
	void validationReturnsEveryFieldErrorAtOnceInPortuguese() throws Exception {
		ResultActions result = call(json("/compradores", "{\"nome\":\" \",\"email\":\"sem-arroba\",\"quantidade\":9}"));

		problem(result, 400, ErrorCode.VALIDACAO);
		result.andExpect(jsonPath("$.detail").value("Confira os campos destacados."))
				.andExpect(jsonPath("$.fields.nome").value("não deve estar em branco"))
				.andExpect(jsonPath("$.fields.email").value("deve ser um endereço de e-mail bem formado"))
				.andExpect(jsonPath("$.fields.quantidade").value("deve ser menor que ou igual à 6"))
				.andExpect(jsonPath("$.fields.length()").value(3));
	}

	@Test
	void nestedFieldsKeepTheirPath() throws Exception {
		call(json("/pedidos", "{\"itens\":[{\"lugar\":\"A1\"},{\"lugar\":\"\"}]}"))
				.andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.fields['itens[1].lugar']").value("não deve estar em branco"));
	}

	@Test
	void wrongTypeInsideTheBodyPointsToTheField() throws Exception {
		ResultActions result = call(json("/compradores", "{\"nome\":\"Ana\",\"email\":\"ana@demo.com\",\"quantidade\":\"dois\"}"));

		problem(result, 400, ErrorCode.VALIDACAO);
		result.andExpect(jsonPath("$.fields.quantidade").value("Valor inválido."));
	}

	@Test
	void bodyThatIsNotJsonIsAnInvalidRequest() throws Exception {
		ResultActions result = call(json("/compradores", "{nome:"));

		problem(result, 400, ErrorCode.REQUISICAO_INVALIDA);
		result.andExpect(jsonPath("$.detail").value("O corpo da requisição não é um JSON válido."))
				.andExpect(jsonPath("$.fields").doesNotExist());
	}

	@Test
	void parametersAndHeadersAreValidatedToo() throws Exception {
		problem(call(get(BASE + "/lista").param("pagina", "abc")), 400, ErrorCode.VALIDACAO);
		call(get(BASE + "/lista").param("pagina", "abc")).andExpect(jsonPath("$.fields.pagina").value("Valor inválido."));
		call(get(BASE + "/lista")).andExpect(jsonPath("$.fields.pagina").value("Obrigatório."));
		call(get(BASE + "/lista").param("pagina", "0")).andExpect(jsonPath("$.fields.pagina").value("deve ser maior que ou igual à 1"));
		call(get(BASE + "/lista").param("pagina", "1")).andExpect(status().isOk());
		call(post(BASE + "/pagamentos")).andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.fields['Idempotency-Key']").value("Obrigatório."));
		call(get(BASE + "/itens/nao-e-uuid")).andExpect(jsonPath("$.fields.id").value("Valor inválido."));
	}

	@Test
	void businessRuleAndConflictUseTheCatalogStatus() throws Exception {
		ResultActions rule = call(post(BASE + "/regra"));
		problem(rule, 422, ErrorCode.REGRA_NEGOCIO);
		rule.andExpect(jsonPath("$.detail").value("O motivo deve ter no máximo 5 caracteres."));

		ResultActions coupon = call(post(BASE + "/cupom"));
		problem(coupon, 422, ErrorCode.CUPOM_EXPIRADO);
		coupon.andExpect(jsonPath("$.detail").value("Este cupom expirou."));

		problem(call(post(BASE + "/lugar")), 409, ErrorCode.PEDIDO_LUGAR_OCUPADO);
		problem(call(post(BASE + "/estado")), 409, ErrorCode.ESTADO_INVALIDO);
	}

	@Test
	void unknownRouteWrongMethodAndWrongContentType() throws Exception {
		problem(call(get("/v1/nao-existe")), 404, ErrorCode.RECURSO_NAO_ENCONTRADO);

		ResultActions method = call(delete(BASE + "/lista"));
		problem(method, 405, ErrorCode.REQUISICAO_INVALIDA);
		method.andExpect(header().string("Allow", containsString("GET")));

		problem(call(post(BASE + "/compradores").contentType(MediaType.TEXT_PLAIN).content("oi")), 415, ErrorCode.REQUISICAO_INVALIDA);
	}

	@Test
	void unexpectedErrorHidesDetailsButLogsThemWithTheTraceId(CapturedOutput output) throws Exception {
		ResultActions result = mvc.perform(get(BASE + "/falha")
				.header("Authorization", bearer(UUID.randomUUID().toString()))
				.header("X-Request-Id", "rastreio-500-abc"));

		problem(result, 500, ErrorCode.ERRO_INTERNO);
		result.andExpect(jsonPath("$.traceId").value("rastreio-500-abc"))
				.andExpect(header().string("X-Request-Id", "rastreio-500-abc"))
				.andExpect(content().string(not(containsString("segredo-do-banco"))))
				.andExpect(content().string(not(containsString("IllegalStateException"))));
		assertThat(output.getAll()).contains("[rastreio-500-abc]").contains("segredo-do-banco");
	}

	@Test
	void unsafeRequestIdIsReplaced() throws Exception {
		mvc.perform(get(BASE + "/lista").header("X-Request-Id", "<script>"))
				.andExpect(status().isUnauthorized())
				.andExpect(header().string("X-Request-Id", org.hamcrest.Matchers.matchesPattern("[0-9a-f]{32}")))
				.andExpect(jsonPath("$.traceId").value(org.hamcrest.Matchers.matchesPattern("[0-9a-f]{32}")));
	}

	@Test
	void successfulResponsesAlsoCarryTheRequestId() throws Exception {
		call(get(BASE + "/lista").param("pagina", "1")).andExpect(header().exists("X-Request-Id"));
	}

	@Test
	void errorsOutsideControllersAlsoBecomeApiProblem(CapturedOutput output) throws Exception {
		mvc.perform(get("/error")
						.requestAttr(RequestDispatcher.ERROR_STATUS_CODE, 500)
						.requestAttr(RequestDispatcher.ERROR_REQUEST_URI, "/v1/checkin/ler")
						.requestAttr(RequestDispatcher.ERROR_EXCEPTION, new IllegalStateException("falha-no-filtro"))
						.header("X-Request-Id", "rastreio-filtro-1"))
				.andExpect(status().isInternalServerError())
				.andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_PROBLEM_JSON))
				.andExpect(jsonPath("$.code").value("ERRO_INTERNO"))
				.andExpect(jsonPath("$.instance").value("/v1/checkin/ler"))
				.andExpect(jsonPath("$.traceId").value("rastreio-filtro-1"))
				.andExpect(content().string(not(containsString("falha-no-filtro"))));
		assertThat(output.getAll()).contains("[rastreio-filtro-1]").contains("falha-no-filtro");

		mvc.perform(get("/error").requestAttr(RequestDispatcher.ERROR_STATUS_CODE, 404))
				.andExpect(status().isNotFound())
				.andExpect(jsonPath("$.code").value("RECURSO_NAO_ENCONTRADO"));
		mvc.perform(get("/error").requestAttr(RequestDispatcher.ERROR_STATUS_CODE, 400))
				.andExpect(jsonPath("$.code").value("REQUISICAO_INVALIDA"));
	}

	@Test
	void everyHttpStatusMapsToACatalogCode() {
		assertThat(ErrorCode.forStatus(401)).isEqualTo(ErrorCode.AUTH_NAO_AUTENTICADO);
		assertThat(ErrorCode.forStatus(403)).isEqualTo(ErrorCode.AUTH_SEM_PERMISSAO);
		assertThat(ErrorCode.forStatus(404)).isEqualTo(ErrorCode.RECURSO_NAO_ENCONTRADO);
		assertThat(ErrorCode.forStatus(429)).isEqualTo(ErrorCode.LIMITE_REQUISICOES);
		assertThat(ErrorCode.forStatus(503)).isEqualTo(ErrorCode.ERRO_INTERNO);
		assertThat(ErrorCode.forStatus(405)).isEqualTo(ErrorCode.REQUISICAO_INVALIDA);
	}

	/**
	 * Pedido de exemplo com validação.
	 *
	 * @author kauaferr0412
	 * @version 1.0.0
	 * @since 20/12/2026
	 */
	record BuyerRequest(@NotBlank String nome, @NotBlank @Email String email, @NotNull @Min(1) @Max(6) Integer quantidade) {

	}

	/**
	 * Item de exemplo dentro de uma lista.
	 *
	 * @author kauaferr0412
	 * @version 1.0.0
	 * @since 20/12/2026
	 */
	record ItemRequest(@NotBlank String lugar) {

	}

	/**
	 * Pedido de exemplo com lista aninhada.
	 *
	 * @author kauaferr0412
	 * @version 1.0.0
	 * @since 20/12/2026
	 */
	record OrderRequest(@NotNull List<@Valid ItemRequest> itens) {

	}

	/**
	 * Rotas de exemplo, só deste teste, que provocam cada tipo de erro.
	 *
	 * @author kauaferr0412
	 * @version 1.0.0
	 * @since 20/12/2026
	 */
	@Validated
	@RestController
	static class SampleRoutes {

		@PostMapping(BASE + "/compradores")
		Map<String, String> buyer(@Valid @RequestBody BuyerRequest request) {
			return Map.of("nome", request.nome());
		}

		@PostMapping(BASE + "/pedidos")
		Map<String, Integer> order(@Valid @RequestBody OrderRequest request) {
			return Map.of("itens", request.itens().size());
		}

		@GetMapping(BASE + "/lista")
		Map<String, Integer> list(@RequestParam @Min(1) int pagina) {
			return Map.of("pagina", pagina);
		}

		@GetMapping(BASE + "/itens/{id}")
		Map<String, UUID> item(@PathVariable UUID id) {
			return Map.of("id", id);
		}

		@PostMapping(BASE + "/pagamentos")
		Map<String, String> payment(@RequestHeader("Idempotency-Key") String key) {
			return Map.of("chave", key);
		}

		@PostMapping(BASE + "/regra")
		void rule() {
			DomainGuard.maxLength("comprido", 5, "O motivo");
		}

		@PostMapping(BASE + "/cupom")
		void coupon() {
			throw new DomainRuleViolationException(ErrorCode.CUPOM_EXPIRADO, "Este cupom expirou.");
		}

		@PostMapping(BASE + "/lugar")
		void seat() {
			throw new ResourceConflictException(ErrorCode.PEDIDO_LUGAR_OCUPADO, "O lugar C105 acabou de ser ocupado. Escolha outro.");
		}

		@PostMapping(BASE + "/estado")
		void state() {
			throw new ResourceConflictException("Não é possível apagar um evento publicado.");
		}

		@GetMapping(BASE + "/falha")
		void failure() {
			throw new IllegalStateException("segredo-do-banco");
		}

	}

}
