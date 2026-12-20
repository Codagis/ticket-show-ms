package br.com.ticketshow.organizer.repository;

import br.com.ticketshow.organizer.dto.OrganizerMembershipDto;

import java.util.Optional;
import java.util.UUID;

/**
 * Consultas do vínculo entre usuários e contas de organizador.
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 19/12/2026
 */
public interface OrganizerMemberCustomRepository {

	Optional<OrganizerMembershipDto> findMembershipByUserId(UUID userId);

}
