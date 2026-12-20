package br.com.ticketshow.checkin.service;

import br.com.ticketshow.checkin.repository.CheckinStaffTokenCustomRepository;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

/**
 * O token do aparelho só é procurado pelo SHA-256; token vazio nem chega ao banco.
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 19/12/2026
 */
class StaffAccessServiceTest {

	private final CheckinStaffTokenCustomRepository repository = mock(CheckinStaffTokenCustomRepository.class);

	private final StaffAccessService service = new StaffAccessService(repository);

	@Test
	void blankTokenIsNotLookedUp() {
		assertThat(service.findByToken(null)).isEmpty();
		assertThat(service.findByToken("  ")).isEmpty();
		verifyNoInteractions(repository);
	}

	@Test
	void tokenIsLookedUpByItsSha256() {
		String hashDeAbc = "ba7816bf8f01cfea414140de5dae2223b00361a396177a9cb410ff61f20015ad";
		when(repository.findAccessByTokenHash(hashDeAbc)).thenReturn(Optional.empty());

		assertThat(service.findByToken("abc")).isEmpty();
		verify(repository).findAccessByTokenHash(hashDeAbc);
	}

}
