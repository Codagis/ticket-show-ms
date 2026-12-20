package br.com.ticketshow.commons.vo;

import jakarta.servlet.http.HttpServletRequest;

import java.util.UUID;
import java.util.regex.Pattern;

/**
 * Identificador da requisição devolvido em todo erro (REGRAS §5.2) e gravado em toda linha de log da requisição: o X-Request-Id que o front manda, se for seguro, ou um novo. Uma vez escolhido, fica no atributo da requisição.
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 19/12/2026
 */
public record TraceId(String value) {

	public static final String HEADER = "X-Request-Id";

	public static final String ATTRIBUTE = TraceId.class.getName();

	public static final String MDC_KEY = "traceId";

	private static final Pattern SAFE = Pattern.compile("^[A-Za-z0-9-]{8,64}$");

	public static TraceId from(HttpServletRequest request) {
		if (request.getAttribute(ATTRIBUTE) instanceof TraceId current) {
			return current;
		}
		String received = request.getHeader(HEADER);
		if (received != null && SAFE.matcher(received).matches()) {
			return new TraceId(received);
		}
		return new TraceId(UUID.randomUUID().toString().replace("-", ""));
	}

}
