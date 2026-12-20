package br.com.ticketshow.security.config;

import br.com.ticketshow.identity.dto.UserAccessDto;
import br.com.ticketshow.identity.enums.UserStatus;
import br.com.ticketshow.identity.service.UserAccessService;
import br.com.ticketshow.security.vo.ApiAuthentication;
import lombok.RequiredArgsConstructor;
import org.springframework.core.convert.converter.Converter;
import org.springframework.security.authentication.AbstractAuthenticationToken;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

/**
 * Transforma o token já validado no usuário da API: carrega a conta pelo sub e usa os papéis do banco (ROLE_PARTICIPANT, ROLE_ORGANIZER, ROLE_PLATFORM_*), nunca os do token. Conta encerrada não entra (401); conta que ainda não existe entra sem papéis, para o primeiro GET /me criar o perfil (T-01.01).
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 19/12/2026
 */
@Component
@RequiredArgsConstructor
public class UserAuthenticationConverter implements Converter<Jwt, AbstractAuthenticationToken> {

	private static final String ROLE_PREFIX = "ROLE_";

	private final UserAccessService userAccessService;

	@Override
	public AbstractAuthenticationToken convert(Jwt jwt) {
		Optional<UserAccessDto> user = userAccessService.findBySubject(jwt.getSubject());
		if (user.isEmpty()) {
			return new ApiAuthentication(jwt, List.of(), null);
		}
		if (user.get().getStatus() != UserStatus.ACTIVE) {
			throw new DisabledException("Conta encerrada.");
		}
		List<GrantedAuthority> authorities = user.get().getRoles().stream()
				.<GrantedAuthority>map(role -> new SimpleGrantedAuthority(ROLE_PREFIX + role.name()))
				.toList();
		return new ApiAuthentication(jwt, authorities, user.get().getId());
	}

}
