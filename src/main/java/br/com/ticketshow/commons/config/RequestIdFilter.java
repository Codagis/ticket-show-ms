package br.com.ticketshow.commons.config;

import br.com.ticketshow.commons.vo.TraceId;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.MDC;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

/**
 * Primeiro filtro de toda requisição (antes da segurança): escolhe o traceId (X-Request-Id recebido ou novo), devolve-o no cabeçalho X-Request-Id e põe-no no MDC, para cada linha de log da requisição e cada ApiProblem levarem o mesmo valor.
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 20/12/2026
 */
@Component
@Order(Ordered.HIGHEST_PRECEDENCE)
public class RequestIdFilter extends OncePerRequestFilter {

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
			throws ServletException, IOException {
		TraceId traceId = TraceId.from(request);
		request.setAttribute(TraceId.ATTRIBUTE, traceId);
		response.setHeader(TraceId.HEADER, traceId.value());
		MDC.put(TraceId.MDC_KEY, traceId.value());
		try {
			chain.doFilter(request, response);
		}
		finally {
			MDC.remove(TraceId.MDC_KEY);
		}
	}

}
