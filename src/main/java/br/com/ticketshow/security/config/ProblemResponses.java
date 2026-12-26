package br.com.ticketshow.security.config;

import br.com.ticketshow.commons.dto.ApiProblem;
import br.com.ticketshow.commons.enums.ErrorCode;
import br.com.ticketshow.commons.service.ErrorMetrics;
import br.com.ticketshow.commons.vo.TraceId;
import br.com.ticketshow.security.vo.AccessDenial;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authorization.AuthorizationDeniedException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.stereotype.Component;
import tools.jackson.databind.json.JsonMapper;

import java.io.IOException;

/**
 * Respostas 401 e 403 da segurança no formato ApiProblem (REGRAS §5.2): AUTH_NAO_AUTENTICADO sem token ou com token inválido; AUTH_SEM_PERMISSAO ou EQUIPE_PAPEL_SEM_ACESSO quando a regra nega. Cada resposta é contada por código (ErrorMetrics, RNF-32).
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 19/12/2026
 */
@Component
@RequiredArgsConstructor
public class ProblemResponses implements AuthenticationEntryPoint, AccessDeniedHandler {

	private final JsonMapper jsonMapper;

	private final ErrorMetrics errorMetrics;

	@Override
	public void commence(HttpServletRequest request, HttpServletResponse response, AuthenticationException exception) throws IOException {
		response.setHeader("WWW-Authenticate", "Bearer");
		write(request, response, ErrorCode.AUTH_NAO_AUTENTICADO, "Faça login para continuar.");
	}

	@Override
	public void handle(HttpServletRequest request, HttpServletResponse response, AccessDeniedException exception) throws IOException {
		if (exception instanceof AuthorizationDeniedException denied && denied.getAuthorizationResult() instanceof AccessDenial denial) {
			write(request, response, denial.code(), denial.detail());
			return;
		}
		write(request, response, ErrorCode.AUTH_SEM_PERMISSAO, "Você não tem permissão para esta ação.");
	}

	public void write(HttpServletRequest request, HttpServletResponse response, ErrorCode code, String detail) throws IOException {
		errorMetrics.count(code, code.getHttpStatus());
		ApiProblem problem = ApiProblem.of(code, detail, request.getRequestURI(), TraceId.from(request).value());
		response.setStatus(code.getHttpStatus());
		response.setContentType(MediaType.APPLICATION_PROBLEM_JSON_VALUE);
		response.setCharacterEncoding("UTF-8");
		jsonMapper.writeValue(response.getOutputStream(), problem);
	}

}
