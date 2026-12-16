package br.com.ticketshow.contract;

import br.com.ticketshow.commons.config.OpenApiConfig;
import tools.jackson.databind.JsonNode;

import java.util.List;
import java.util.Set;
import java.util.stream.Stream;

/**
 * Regras do contrato OpenAPI (RNF-04): toda operação tem exemplo no corpo do pedido, exemplo em cada resposta de
 * sucesso com corpo e as respostas de erro padrão. Devolve a lista de violações, vazia quando o contrato está completo.
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 16/12/2026
 */
final class ContractRules {

	private static final Set<String> HTTP_METHODS = Set.of("get", "post", "put", "patch", "delete");

	private ContractRules() {
	}

	static List<String> violations(JsonNode openApi) {
		return openApi.path("paths").properties().stream()
				.flatMap(path -> path.getValue().properties().stream()
						.filter(method -> HTTP_METHODS.contains(method.getKey()))
						.flatMap(method -> violationsOf(method.getKey().toUpperCase() + " " + path.getKey(), method.getValue())))
				.toList();
	}

	private static Stream<String> violationsOf(String operation, JsonNode definition) {
		Stream<String> request = definition.path("requestBody").path("content").properties().stream()
				.filter(media -> withoutExample(media.getValue()))
				.map(media -> operation + ": pedido sem exemplo");
		Stream<String> success = definition.path("responses").properties().stream()
				.filter(response -> response.getKey().startsWith("2"))
				.flatMap(response -> response.getValue().path("content").properties().stream()
						.filter(media -> withoutExample(media.getValue()))
						.map(media -> operation + ": resposta " + response.getKey() + " sem exemplo"));
		Stream<String> errors = OpenApiConfig.STANDARD_ERRORS.keySet().stream()
				.filter(status -> definition.path("responses").path(status).isMissingNode())
				.map(status -> operation + ": sem a resposta de erro " + status);
		return Stream.of(request, success, errors).flatMap(violation -> violation);
	}

	private static boolean withoutExample(JsonNode media) {
		return media.path("example").isMissingNode() && media.path("examples").isEmpty();
	}

}
