package br.com.ticketshow.organizer.enums;

import br.com.ticketshow.commons.enums.DomainEnum;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.Set;

/**
 * Papel de quem trabalha numa conta de organizador e as áreas que ele libera (REGRAS §3.1). OWNER é o dono da conta (organizer.owner_user_id); os outros vêm de organizer_member.role.
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 19/12/2026
 */
@Getter
@RequiredArgsConstructor
public enum TeamRole implements DomainEnum {

	OWNER("Proprietário", "Dono da conta do organizador.",
			Set.of(OrganizerArea.DASHBOARD, OrganizerArea.EVENTS, OrganizerArea.VENUES, OrganizerArea.PARTICIPANTS, OrganizerArea.COUPONS, OrganizerArea.CHECKIN, OrganizerArea.FINANCE, OrganizerArea.SETTINGS)),

	ADMINISTRATOR("Administrador", "Acesso a todas as áreas.",
			Set.of(OrganizerArea.DASHBOARD, OrganizerArea.EVENTS, OrganizerArea.VENUES, OrganizerArea.PARTICIPANTS, OrganizerArea.COUPONS, OrganizerArea.CHECKIN, OrganizerArea.FINANCE, OrganizerArea.SETTINGS)),

	EDITOR("Editor", "Eventos, locais, participantes, cupons e check-in.",
			Set.of(OrganizerArea.DASHBOARD, OrganizerArea.EVENTS, OrganizerArea.VENUES, OrganizerArea.PARTICIPANTS, OrganizerArea.COUPONS, OrganizerArea.CHECKIN)),

	FINANCE("Financeiro", "Dashboard e financeiro.", Set.of(OrganizerArea.DASHBOARD, OrganizerArea.FINANCE)),

	CHECKIN_ONLY("Somente check-in", "Só a área de check-in.", Set.of(OrganizerArea.CHECKIN));

	private final String label;

	private final String description;

	private final Set<OrganizerArea> areas;

	public boolean allows(OrganizerArea area) {
		return areas.contains(area);
	}

}
