package br.com.ticketshow.security.config;

import br.com.ticketshow.checkin.dto.StaffAccessDto;
import br.com.ticketshow.checkin.enums.StaffStatus;
import br.com.ticketshow.checkin.service.StaffAccessService;
import br.com.ticketshow.commons.enums.ErrorCode;
import br.com.ticketshow.security.vo.StaffAuthentication;
import br.com.ticketshow.security.vo.StaffPrincipal;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Optional;

/**
 * Autentica o staff de portaria em /v1/checkin/** pelo token do aparelho (Authorization: Bearer). Token do Keycloak não vale aqui. Pausado → 403 STAFF_PAUSADO; aparelho ou convite ainda sem aprovação → 403 STAFF_AGUARDANDO; token inexistente, revogado ou vencido → 401.
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 19/12/2026
 */
@RequiredArgsConstructor
public class StaffTokenFilter extends OncePerRequestFilter {

	private static final String BEARER = "Bearer ";

	private final StaffAccessService staffAccessService;

	private final ProblemResponses problems;

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
			throws ServletException, IOException {
		String header = request.getHeader("Authorization");
		if (header == null || !header.startsWith(BEARER)) {
			chain.doFilter(request, response);
			return;
		}
		Optional<StaffAccessDto> staff = staffAccessService.findByToken(header.substring(BEARER.length()).trim());
		if (staff.isEmpty()) {
			problems.write(request, response, ErrorCode.AUTH_NAO_AUTENTICADO, "Acesso do aparelho inválido ou vencido. Peça um novo link ao organizador.");
			return;
		}
		if (staff.get().getStatus() == StaffStatus.PAUSED) {
			problems.write(request, response, ErrorCode.STAFF_PAUSADO, "Seu acesso foi pausado pelo organizador.");
			return;
		}
		if (staff.get().getStatus() != StaffStatus.ACTIVE || !staff.get().isApproved()) {
			problems.write(request, response, ErrorCode.STAFF_AGUARDANDO, "Aguardando o organizador aprovar este aparelho.");
			return;
		}
		StaffAccessDto access = staff.get();
		StaffPrincipal principal = new StaffPrincipal(access.getStaffId(), access.getTokenId(), access.getOrganizerId(),
				access.getEventId(), access.getRole(), access.getScope(), access.getGate());
		SecurityContextHolder.getContext().setAuthentication(new StaffAuthentication(principal));
		chain.doFilter(request, response);
	}

}
