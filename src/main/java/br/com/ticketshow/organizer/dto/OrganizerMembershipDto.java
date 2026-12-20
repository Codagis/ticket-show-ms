package br.com.ticketshow.organizer.dto;

import br.com.ticketshow.organizer.enums.TeamRole;
import lombok.Data;

import java.util.UUID;

/**
 * Conta de organizador em que um usuário trabalha e o papel dele nela.
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 19/12/2026
 */
@Data
public class OrganizerMembershipDto {

	private UUID organizerId;

	private TeamRole role;

}
