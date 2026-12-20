package br.com.ticketshow.organizer.service;

import br.com.ticketshow.organizer.dto.OrganizerMembershipDto;
import br.com.ticketshow.organizer.repository.OrganizerMemberCustomRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.UUID;

/**
 * Diz em que conta de organizador um usuário trabalha e com que papel (dono ou membro ativo da equipe).
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 19/12/2026
 */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class OrganizerMembershipService {

	private final OrganizerMemberCustomRepository organizerMemberRepository;

	public Optional<OrganizerMembershipDto> findByUserId(UUID userId) {
		return organizerMemberRepository.findMembershipByUserId(userId);
	}

}
