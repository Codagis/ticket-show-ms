package br.com.ticketshow.identity.service;

import br.com.ticketshow.identity.dto.UserAccessDto;
import br.com.ticketshow.identity.repository.UserCustomRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

/**
 * Carrega a conta pelo sub do token do Keycloak para a segurança decidir o acesso (o banco é a fonte de verdade dos papéis e do estado).
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 19/12/2026
 */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class UserAccessService {

	private final UserCustomRepository userRepository;

	public Optional<UserAccessDto> findBySubject(String externalSubject) {
		return userRepository.findAccessBySubject(externalSubject);
	}

}
