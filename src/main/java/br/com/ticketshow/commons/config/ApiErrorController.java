package br.com.ticketshow.commons.config;

import br.com.ticketshow.commons.dto.ApiProblem;
import br.com.ticketshow.commons.enums.ErrorCode;
import br.com.ticketshow.commons.service.ErrorMetrics;
import br.com.ticketshow.commons.vo.TraceId;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.MDC;
import org.springframework.boot.webmvc.error.ErrorController;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

/**
 * Substitui o /error padrão do Spring Boot: o erro que acontece fora dos controllers (num filtro, no servidor) também sai como ApiProblem com o traceId da requisição, e o 5xx é registrado no log com esse traceId; cada erro é contado por código (ErrorMetrics, RNF-32).
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 20/12/2026
 */
@Slf4j
@RestController
@RequiredArgsConstructor
public class ApiErrorController implements ErrorController {

	private static final int INTERNAL_ERROR = 500;

	private final ErrorMetrics errorMetrics;

	@RequestMapping("/error")
	public ResponseEntity<ApiProblem> error(HttpServletRequest request) {
		int status = Optional.ofNullable(request.getAttribute(RequestDispatcher.ERROR_STATUS_CODE))
				.filter(Integer.class::isInstance)
				.map(Integer.class::cast)
				.orElse(INTERNAL_ERROR);
		String path = Optional.ofNullable(request.getAttribute(RequestDispatcher.ERROR_REQUEST_URI))
				.map(Object::toString)
				.orElse(request.getRequestURI());
		String traceId = TraceId.from(request).value();
		ErrorCode code = ErrorCode.forStatus(status);
		if (code == ErrorCode.ERRO_INTERNO) {
			logInternalError(request, path, traceId);
		}
		errorMetrics.count(code, status);
		ApiProblem problem = new ApiProblem("about:blank", code.getLabel(), status, detailFor(code), path, code, null, traceId);
		return ResponseEntity.status(status).header(TraceId.HEADER, traceId).contentType(MediaType.APPLICATION_PROBLEM_JSON).body(problem);
	}

	private static void logInternalError(HttpServletRequest request, String path, String traceId) {
		MDC.put(TraceId.MDC_KEY, traceId);
		try {
			log.error("Erro fora dos controllers em {}", path, (Throwable) request.getAttribute(RequestDispatcher.ERROR_EXCEPTION));
		}
		finally {
			MDC.remove(TraceId.MDC_KEY);
		}
	}

	private static String detailFor(ErrorCode code) {
		if (code == ErrorCode.ERRO_INTERNO) {
			return "Algo deu errado do nosso lado. Tente de novo em instantes; se continuar, informe o código de rastreio ao suporte.";
		}
		if (code == ErrorCode.RECURSO_NAO_ENCONTRADO) {
			return "Não encontramos o que você procurou.";
		}
		return "A requisição não pôde ser atendida.";
	}

}
