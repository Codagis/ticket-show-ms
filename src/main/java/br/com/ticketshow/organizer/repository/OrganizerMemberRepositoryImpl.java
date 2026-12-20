package br.com.ticketshow.organizer.repository;

import br.com.ticketshow.organizer.dto.OrganizerMembershipDto;
import br.com.ticketshow.organizer.enums.TeamRole;
import br.com.ticketshow.commons.annotation.CrossOrganizerQuery;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

/**
 * SQL do vínculo com o organizador: o dono pela tabela organizer e a equipe ativa por organizer_member. Um e-mail pertence a uma só conta (REGRAS §3.1), então há no máximo um vínculo.
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 19/12/2026
 */
@Repository
@RequiredArgsConstructor
@CrossOrganizerQuery("Resolve em que organizador o usuário trabalha, antes de existir um organizador no contexto.")
public class OrganizerMemberRepositoryImpl implements OrganizerMemberCustomRepository {

	private final NamedParameterJdbcTemplate namedParameterJdbcTemplate;

	@Override
	public Optional<OrganizerMembershipDto> findMembershipByUserId(UUID userId) {

		String papelDoDono = TeamRole.OWNER.name();
		String statusDoMembroAtivo = "ACTIVE";
		Integer prioridadeDoDono = 1;
		Integer prioridadeDoMembro = 2;
		Integer apenasUmVinculo = 1;

		MapSqlParameterSource params = new MapSqlParameterSource()
				.addValue("usuarioId", userId)
				.addValue("papelDoDono", papelDoDono)
				.addValue("statusDoMembroAtivo", statusDoMembroAtivo)
				.addValue("prioridadeDoDono", prioridadeDoDono)
				.addValue("prioridadeDoMembro", prioridadeDoMembro)
				.addValue("apenasUmVinculo", apenasUmVinculo);

		String sql = """
				SELECT vin.organizer_id organizerId, vin.role role
				FROM (
					SELECT org.id organizer_id, :papelDoDono role, :prioridadeDoDono prioridade
					FROM organizer org
					WHERE org.owner_user_id = :usuarioId
					UNION ALL
					SELECT mem.organizer_id organizer_id, mem.role role, :prioridadeDoMembro prioridade
					FROM organizer_member mem
					WHERE mem.user_id = :usuarioId
					AND mem.status = :statusDoMembroAtivo
				) vin
				ORDER BY vin.prioridade
				LIMIT :apenasUmVinculo
				""";

		return namedParameterJdbcTemplate.query(sql, params, new BeanPropertyRowMapper<>(OrganizerMembershipDto.class))
				.stream()
				.findFirst();
	}

}
