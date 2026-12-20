package br.com.ticketshow.commons.dto;

import br.com.ticketshow.commons.enums.ErrorCode;
import io.swagger.v3.oas.annotations.media.Schema;

import java.util.Map;

/**
 * Corpo de toda resposta de erro da API (REGRAS §5.2): RFC 9457 com as extensões code, fields e traceId. Serve de
 * schema no OpenAPI; quem monta a resposta é o tratamento global de erros.
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 16/12/2026
 */
@Schema(name = "ApiProblem", description = "Erro no formato RFC 9457 (application/problem+json) com o código estável do catálogo.")
public record ApiProblem(

		@Schema(description = "URI do tipo do problema.", example = "about:blank")
		String type,

		@Schema(description = "Resumo do erro, para o usuário.", example = "Lugar ocupado")
		String title,

		@Schema(description = "Status HTTP.", example = "409")
		int status,

		@Schema(description = "Mensagem em pt-BR pronta para mostrar ao usuário.", example = "O lugar C105 acabou de ser ocupado. Escolha outro.")
		String detail,

		@Schema(description = "Rota que gerou o erro.", example = "/v1/pedidos")
		String instance,

		@Schema(description = "Código estável do catálogo; o front decide pelo código, nunca pelo texto.", requiredMode = Schema.RequiredMode.REQUIRED)
		ErrorCode code,

		@Schema(description = "Erros por campo (só em VALIDACAO): caminho do campo e mensagem.", example = "{\"itens[0].lugar\": \"Lugar ocupado\"}")
		Map<String, String> fields,

		@Schema(description = "Identificador para achar a requisição no log.", example = "4bf92f3577b34da6", requiredMode = Schema.RequiredMode.REQUIRED)
		String traceId) {

	public static ApiProblem of(ErrorCode code, String detail, String instance, String traceId) {
		return new ApiProblem("about:blank", code.getLabel(), code.getHttpStatus(), detail, instance, code, null, traceId);
	}

}
