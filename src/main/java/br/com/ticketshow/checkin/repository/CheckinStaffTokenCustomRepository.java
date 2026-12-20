package br.com.ticketshow.checkin.repository;

import br.com.ticketshow.checkin.dto.StaffAccessDto;

import java.util.Optional;

/**
 * Consultas dos tokens de aparelho do staff de portaria.
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 19/12/2026
 */
public interface CheckinStaffTokenCustomRepository {

	Optional<StaffAccessDto> findAccessByTokenHash(String tokenHash);

}
