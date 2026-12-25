package br.com.ticketshow.security.config;

import br.com.ticketshow.security.vo.ApiAuthentication;
import br.com.ticketshow.security.vo.StaffAuthentication;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.MDC;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

/**
 * Põe no MDC quem fez a requisição (RNF-32): userId do usuário logado ou staffId do staff de portaria, ao lado do traceId do RequestIdFilter. Toda linha de log da requisição, inclusive a do erro tratado no ApiExceptionHandler, leva esses campos; nunca nome, e-mail ou CPF.
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 24/12/2026
 */
@Component
public class LogContextInterceptor implements HandlerInterceptor {

	public static final String USER_ID = "userId";

	public static final String STAFF_ID = "staffId";

	@Override
	public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		if (authentication instanceof ApiAuthentication user) {
			user.userId().ifPresent(id -> MDC.put(USER_ID, id.toString()));
		}
		if (authentication instanceof StaffAuthentication staff) {
			MDC.put(STAFF_ID, staff.getPrincipal().staffId().toString());
		}
		return true;
	}

	@Override
	public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception exception) {
		MDC.remove(USER_ID);
		MDC.remove(STAFF_ID);
	}

}
