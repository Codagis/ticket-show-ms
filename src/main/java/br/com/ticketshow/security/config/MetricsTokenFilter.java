package br.com.ticketshow.security.config;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Optional;

/**
 * Autentica o coletor de métricas em /actuator/** (RNF-32) pelo token fixo de ticket-show.metrics.scrape-token, enviado em Authorization: Bearer e comparado em tempo constante. Token do Keycloak não vale aqui. Sem token configurado ninguém entra.
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 26/12/2026
 */
@RequiredArgsConstructor
public class MetricsTokenFilter extends OncePerRequestFilter {

	public static final String ROLE = "METRICS";

	private static final String BEARER = "Bearer ";

	private final MetricsProperties properties;

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
			throws ServletException, IOException {
		Optional<String> expected = Optional.ofNullable(properties.scrapeToken()).filter(token -> !token.isBlank());
		Optional<String> sent = Optional.ofNullable(request.getHeader("Authorization"))
				.filter(header -> header.startsWith(BEARER))
				.map(header -> header.substring(BEARER.length()).trim());
		if (expected.isPresent() && sent.isPresent() && sameToken(expected.get(), sent.get())) {
			SecurityContextHolder.getContext().setAuthentication(UsernamePasswordAuthenticationToken.authenticated(
					"metrics-scraper", null, AuthorityUtils.createAuthorityList("ROLE_" + ROLE)));
		}
		chain.doFilter(request, response);
	}

	private static boolean sameToken(String expected, String sent) {
		return MessageDigest.isEqual(expected.getBytes(StandardCharsets.UTF_8), sent.getBytes(StandardCharsets.UTF_8));
	}

}
