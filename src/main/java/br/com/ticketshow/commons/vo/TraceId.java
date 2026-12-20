package br.com.ticketshow.commons.vo;

import jakarta.servlet.http.HttpServletRequest;

import java.util.UUID;
import java.util.regex.Pattern;

/**
 * Identificador da requisição devolvido em todo erro (REGRAS §5.2): o X-Request-Id que o front manda, se for seguro, ou um novo.
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 19/12/2026
 */
public record TraceId(String value) {

	public static final String HEADER = "X-Request-Id";

	private static final Pattern SAFE = Pattern.compile("^[A-Za-z0-9-]{8,64}$");

	public static TraceId from(HttpServletRequest request) {
		String received = request.getHeader(HEADER);
		if (received != null && SAFE.matcher(received).matches()) {
			return new TraceId(received);
		}
		return new TraceId(UUID.randomUUID().toString().replace("-", ""));
	}

}
