package br.com.ticketshow.security.service;

import br.com.ticketshow.commons.enums.ErrorCode;
import br.com.ticketshow.organizer.enums.OrganizerArea;
import br.com.ticketshow.security.vo.AccessDenial;
import br.com.ticketshow.security.vo.ApiAuthentication;
import br.com.ticketshow.security.vo.OrganizerContext;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authorization.AuthorizationDecision;
import org.springframework.security.authorization.AuthorizationResult;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

/**
 * Bean {@code acesso} das regras de autorização do painel do organizador (RNF-17, REGRAS §3.1): {@code @PreAuthorize("@acesso.area('financeiro')")} libera só quem trabalha num organizador com papel que dá acesso à área; context() entrega o organizador da requisição para os repositories filtrarem por organizer_id.
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 19/12/2026
 */
@Service("acesso")
@RequiredArgsConstructor
public class OrganizerAccessService {

	private static final AccessDenial NOT_IN_A_TEAM = new AccessDenial(ErrorCode.AUTH_SEM_PERMISSAO,
			"Esta área é só para quem trabalha numa conta de organizador.");

	private final OrganizerAccessCache cache;

	public AuthorizationResult area(String areaCode) {
		OrganizerArea area = OrganizerArea.fromCode(areaCode)
				.orElseThrow(() -> new IllegalArgumentException("Área desconhecida em @acesso.area: " + areaCode));
		Optional<OrganizerContext> context = currentContext();
		if (context.isEmpty()) {
			return NOT_IN_A_TEAM;
		}
		if (!context.get().allows(area)) {
			return new AccessDenial(ErrorCode.EQUIPE_PAPEL_SEM_ACESSO,
					"Seu papel na equipe (" + context.get().role().getLabel() + ") não dá acesso a esta área.");
		}
		return new AuthorizationDecision(true);
	}

	public OrganizerContext context() {
		return currentContext().orElseThrow(() -> new AccessDeniedException(NOT_IN_A_TEAM.detail()));
	}

	private Optional<OrganizerContext> currentContext() {
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		if (!(authentication instanceof ApiAuthentication api) || api.userId().isEmpty()) {
			return Optional.empty();
		}
		UUID userId = api.userId().get();
		return cache.membershipOf(userId).map(membership -> new OrganizerContext(userId, membership.getOrganizerId(), membership.getRole()));
	}

}
