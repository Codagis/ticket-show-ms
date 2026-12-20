package br.com.ticketshow.commons.config;

import br.com.ticketshow.commons.dto.ApiProblem;
import br.com.ticketshow.commons.enums.ErrorCode;
import br.com.ticketshow.commons.exception.ResourceNotFoundException;
import br.com.ticketshow.commons.vo.TraceId;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * Converte as exceções da aplicação em ApiProblem (REGRAS §5.2). Por enquanto trata o recurso inexistente ou de outro dono (RNF-17); o catálogo completo de erros chega com o RNF-19.
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 19/12/2026
 */
@RestControllerAdvice
public class ApiExceptionHandler {

	private static final MediaType PROBLEM_JSON = MediaType.APPLICATION_PROBLEM_JSON;

	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<ApiProblem> notFound(ResourceNotFoundException exception, HttpServletRequest request) {
		ErrorCode code = ErrorCode.RECURSO_NAO_ENCONTRADO;
		ApiProblem problem = ApiProblem.of(code, exception.getMessage(), request.getRequestURI(), TraceId.from(request).value());
		return ResponseEntity.status(code.getHttpStatus()).contentType(PROBLEM_JSON).body(problem);
	}

}
