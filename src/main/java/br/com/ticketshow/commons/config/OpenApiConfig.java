package br.com.ticketshow.commons.config;

import br.com.ticketshow.commons.dto.ApiProblem;
import br.com.ticketshow.commons.enums.ErrorCode;
import io.swagger.v3.core.converter.ModelConverters;
import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.Operation;
import io.swagger.v3.oas.models.PathItem;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.media.Content;
import io.swagger.v3.oas.models.media.MediaType;
import io.swagger.v3.oas.models.media.Schema;
import io.swagger.v3.oas.models.responses.ApiResponse;
import io.swagger.v3.oas.models.responses.ApiResponses;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springdoc.core.customizers.OpenApiCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;
import java.util.SequencedMap;

/**
 * Contrato OpenAPI da API (RNF-04): metadados, autenticação por token Bearer (JWT do Keycloak), o schema
 * {@link ApiProblem} com o catálogo {@link ErrorCode} e as respostas de erro padrão acrescentadas a toda rota, cada uma
 * com exemplo. Exemplos de pedido e de resposta de sucesso são responsabilidade de cada endpoint.
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 16/12/2026
 */
@Configuration
public class OpenApiConfig {

	public static final String PROBLEM_MEDIA_TYPE = "application/problem+json";

	public static final SequencedMap<String, ErrorCode> STANDARD_ERRORS = standardErrors();

	private static final String BEARER = "bearer";

	private static final String PROBLEM_REFERENCE = "#/components/schemas/ApiProblem";

	private static final String EXAMPLE_TRACE_ID = "4bf92f3577b34da6";

	@Bean
	public OpenAPI ticketShowOpenApi() {
		Components components = new Components()
				.addSecuritySchemes(BEARER, new SecurityScheme()
						.type(SecurityScheme.Type.HTTP)
						.scheme(BEARER)
						.bearerFormat("JWT")
						.description("Token de acesso emitido pelo Keycloak."));
		ModelConverters.getInstance().readAll(ApiProblem.class).forEach(components::addSchemas);
		return new OpenAPI()
				.info(new Info()
						.title("Ticket Show API")
						.version("v1")
						.description("API da Ticket Show. Erros seguem o RFC 9457 com o código estável em code (REGRAS §5.2)."))
				.components(components)
				.addSecurityItem(new SecurityRequirement().addList(BEARER));
	}

	@Bean
	public OpenApiCustomizer standardErrorResponses() {
		return openApi -> Optional.ofNullable(openApi.getPaths())
				.ifPresent(paths -> paths.values().stream()
						.map(PathItem::readOperations)
						.forEach(operations -> operations.forEach(OpenApiConfig::addStandardErrors)));
	}

	private static void addStandardErrors(Operation operation) {
		ApiResponses responses = Optional.ofNullable(operation.getResponses()).orElseGet(ApiResponses::new);
		STANDARD_ERRORS.forEach((status, code) -> responses.putIfAbsent(status, problemResponse(code)));
		operation.setResponses(responses);
	}

	private static ApiResponse problemResponse(ErrorCode code) {
		MediaType problem = new MediaType()
				.schema(new Schema<ApiProblem>().$ref(PROBLEM_REFERENCE))
				.example(exampleOf(code));
		return new ApiResponse()
				.description(code.getLabel())
				.content(new Content().addMediaType(PROBLEM_MEDIA_TYPE, problem));
	}

	private static Map<String, Object> exampleOf(ErrorCode code) {
		Map<String, Object> example = new LinkedHashMap<>();
		example.put("type", "about:blank");
		example.put("title", code.getLabel());
		example.put("status", code.getHttpStatus());
		example.put("detail", code.getDescription());
		example.put("instance", "/v1/pedidos");
		example.put("code", code.name());
		Optional.of(code)
				.filter(ErrorCode.VALIDACAO::equals)
				.ifPresent(validation -> example.put("fields", Map.of("comprador.email", "Informe um e-mail válido.")));
		example.put("traceId", EXAMPLE_TRACE_ID);
		return example;
	}

	private static SequencedMap<String, ErrorCode> standardErrors() {
		SequencedMap<String, ErrorCode> errors = new LinkedHashMap<>();
		errors.put("400", ErrorCode.VALIDACAO);
		errors.put("401", ErrorCode.AUTH_NAO_AUTENTICADO);
		errors.put("403", ErrorCode.AUTH_SEM_PERMISSAO);
		errors.put("404", ErrorCode.RECURSO_NAO_ENCONTRADO);
		errors.put("409", ErrorCode.ESTADO_INVALIDO);
		errors.put("422", ErrorCode.KYC_PENDENTE);
		errors.put("429", ErrorCode.LIMITE_REQUISICOES);
		errors.put("500", ErrorCode.ERRO_INTERNO);
		return Collections.unmodifiableSequencedMap(errors);
	}

}
