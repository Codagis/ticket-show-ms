package br.com.ticketshow.identity.repository;

import br.com.ticketshow.identity.dto.UserAccessDto;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * SQL das contas de usuário: acesso pelo sub do token, com os papéis agregados numa só linha.
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 19/12/2026
 */
@Repository
@RequiredArgsConstructor
public class UserRepositoryImpl implements UserCustomRepository {

	private final NamedParameterJdbcTemplate namedParameterJdbcTemplate;

	@Override
	public Optional<UserAccessDto> findAccessBySubject(String externalSubject) {

		String separadorDePapeis = ",";

		MapSqlParameterSource params = new MapSqlParameterSource()
				.addValue("subject", externalSubject)
				.addValue("separadorDePapeis", separadorDePapeis);

		String sql = """
				SELECT usr.id id, usr.status status, COALESCE(STRING_AGG(rol.role, :separadorDePapeis ORDER BY rol.role), '') roles
				FROM "user" usr
				LEFT JOIN user_role rol ON rol.user_id = usr.id
				WHERE usr.external_subject = :subject
				GROUP BY usr.id, usr.status
				""";

		return namedParameterJdbcTemplate.query(sql, params, new BeanPropertyRowMapper<>(UserAccessDto.class))
				.stream()
				.findFirst();
	}

}
