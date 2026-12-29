package br.com.ticketshow.audit.vo;

import br.com.ticketshow.commons.exception.DomainGuard;
import br.com.ticketshow.identity.enums.UserRole;
import br.com.ticketshow.security.vo.ApiAuthentication;
import br.com.ticketshow.security.vo.StaffAuthentication;
import br.com.ticketshow.security.vo.StaffPrincipal;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.jwt.Jwt;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * Quem está agindo, lido do contexto de segurança: o usuário logado (id da conta, nome do token e o papel de plataforma mais alto) ou o staff de portaria (id do staff, papel STAFF_* e o organizador dele). Sem autenticação, a ação fica atribuída ao sistema (tudo vazio).
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 24/12/2026
 */
public record AuditActor(UUID id, String name, String role, UUID organizerId) {

	public static final AuditActor SYSTEM = new AuditActor(null, null, null, null);

	private static final int NAME_MAX_LENGTH = 150;

	private static final int ROLE_MAX_LENGTH = 30;

	private static final String ROLE_PREFIX = "ROLE_";

	private static final String STAFF_ROLE_PREFIX = "STAFF_";

	private static final List<UserRole> ROLE_PRIORITY = List.of(
			UserRole.PLATFORM_SUPER_ADMIN, UserRole.PLATFORM_OPERATIONS, UserRole.PLATFORM_FINANCE,
			UserRole.PLATFORM_COMMERCIAL, UserRole.ORGANIZER, UserRole.PARTICIPANT);

	public AuditActor {
		DomainGuard.maxLength(name, NAME_MAX_LENGTH, "name");
		DomainGuard.maxLength(role, ROLE_MAX_LENGTH, "role");
	}

	public static AuditActor of(UUID id, String name, String role, UUID organizerId) {
		String shortName = Optional.ofNullable(name).map(value -> value.substring(0, Math.min(value.length(), NAME_MAX_LENGTH))).orElse(null);
		return new AuditActor(id, shortName, role, organizerId);
	}

	public static AuditActor current() {
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		if (authentication instanceof ApiAuthentication user) {
			return fromUser(user);
		}
		if (authentication instanceof StaffAuthentication staff) {
			return fromStaff(staff.getPrincipal());
		}
		return SYSTEM;
	}

	private static AuditActor fromUser(ApiAuthentication authentication) {
		Jwt token = authentication.getToken();
		String name = Optional.ofNullable(token.getClaimAsString("name"))
				.or(() -> Optional.ofNullable(token.getClaimAsString("preferred_username")))
				.orElse(token.getSubject());
		Set<String> granted = authentication.getAuthorities().stream().map(GrantedAuthority::getAuthority).collect(Collectors.toSet());
		String role = ROLE_PRIORITY.stream()
				.filter(candidate -> granted.contains(ROLE_PREFIX + candidate.name()))
				.map(UserRole::name)
				.findFirst()
				.orElse(null);
		return of(authentication.userId().orElse(null), name, role, null);
	}

	private static AuditActor fromStaff(StaffPrincipal staff) {
		return of(staff.staffId(), null, STAFF_ROLE_PREFIX + staff.role().name(), staff.organizerId());
	}

	public String idText() {
		return Objects.toString(id, "");
	}

	public String nameText() {
		return Objects.requireNonNullElse(name, "");
	}

}
