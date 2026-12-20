package br.com.ticketshow.security.vo;

import org.springframework.security.authentication.AbstractAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import java.util.List;

/**
 * Autenticação do staff de portaria em /v1/checkin/**: separada do login do Keycloak (RNF-17), com ROLE_STAFF e, para supervisor, ROLE_STAFF_SUPERVISOR.
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 19/12/2026
 */
public final class StaffAuthentication extends AbstractAuthenticationToken {

	private static final long serialVersionUID = 1L;

	private final transient StaffPrincipal staff;

	public StaffAuthentication(StaffPrincipal staff) {
		super(List.of(new SimpleGrantedAuthority("ROLE_STAFF"), new SimpleGrantedAuthority("ROLE_STAFF_" + staff.role().name())));
		this.staff = staff;
		setAuthenticated(true);
	}

	@Override
	public Object getCredentials() {
		return "";
	}

	@Override
	public StaffPrincipal getPrincipal() {
		return staff;
	}

}
