package br.com.ticketshow.security.vo;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;

import java.util.Collection;
import java.util.Optional;
import java.util.UUID;

/**
 * Usuário autenticado por token do Keycloak, com os papéis lidos do banco. userId vazio = primeiro acesso, perfil ainda não criado (T-01.01).
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 19/12/2026
 */
public final class ApiAuthentication extends JwtAuthenticationToken {

	private static final long serialVersionUID = 1L;

	private final UUID userId;

	public ApiAuthentication(Jwt jwt, Collection<? extends GrantedAuthority> authorities, UUID userId) {
		super(jwt, authorities, jwt.getSubject());
		this.userId = userId;
	}

	public Optional<UUID> userId() {
		return Optional.ofNullable(userId);
	}

}
