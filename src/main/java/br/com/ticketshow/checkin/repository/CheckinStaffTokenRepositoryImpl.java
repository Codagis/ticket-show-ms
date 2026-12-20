package br.com.ticketshow.checkin.repository;

import br.com.ticketshow.checkin.dto.StaffAccessDto;
import br.com.ticketshow.commons.annotation.CrossOrganizerQuery;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * SQL dos tokens de aparelho do staff: só token não revogado e dentro da validade conta.
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 19/12/2026
 */
@Repository
@RequiredArgsConstructor
@CrossOrganizerQuery("Reconhece o staff pelo token do aparelho, antes de existir um organizador no contexto.")
public class CheckinStaffTokenRepositoryImpl implements CheckinStaffTokenCustomRepository {

	private final NamedParameterJdbcTemplate namedParameterJdbcTemplate;

	@Override
	public Optional<StaffAccessDto> findAccessByTokenHash(String tokenHash) {

		MapSqlParameterSource params = new MapSqlParameterSource()
				.addValue("hashDoToken", tokenHash);

		String sql = """
				SELECT stf.id staffId, tok.id tokenId, stf.organizer_id organizerId, stf.event_id eventId, stf.role role,
					stf.scope scope, stf.gate gate, stf.status status, tok.approved_at IS NOT NULL approved
				FROM checkin_staff_token tok
				INNER JOIN checkin_staff stf ON stf.id = tok.staff_id
				WHERE tok.token_hash = :hashDoToken
				AND tok.revoked_at IS NULL
				AND (tok.expires_at IS NULL OR tok.expires_at > now())
				""";

		return namedParameterJdbcTemplate.query(sql, params, new BeanPropertyRowMapper<>(StaffAccessDto.class))
				.stream()
				.findFirst();
	}

}
