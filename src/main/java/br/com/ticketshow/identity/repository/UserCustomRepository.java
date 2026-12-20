package br.com.ticketshow.identity.repository;

import br.com.ticketshow.identity.dto.UserAccessDto;

import java.util.Optional;

/**
 * Consultas das contas de usuário.
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 19/12/2026
 */
public interface UserCustomRepository {

	Optional<UserAccessDto> findAccessBySubject(String externalSubject);

}
