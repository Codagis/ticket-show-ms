package br.com.ticketshow.security.vo;

import br.com.ticketshow.organizer.enums.OrganizerArea;
import br.com.ticketshow.organizer.enums.TeamRole;

import java.util.UUID;

/**
 * Organizador em que o usuário da requisição trabalha e o papel dele na equipe. Toda consulta de dados do organizador filtra por organizerId daqui.
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 19/12/2026
 */
public record OrganizerContext(UUID userId, UUID organizerId, TeamRole role) {

	public boolean allows(OrganizerArea area) {
		return role.allows(area);
	}

}
