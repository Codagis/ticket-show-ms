package br.com.ticketshow.audit.repository;

import br.com.ticketshow.audit.dto.AuditEventRow;
import br.com.ticketshow.commons.annotation.CrossOrganizerQuery;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.Types;

/**
 * SQL de audit_event: só INSERT, com o antes e depois em jsonb e o IP em inet.
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 24/12/2026
 */
@Repository
@RequiredArgsConstructor
@CrossOrganizerQuery("A auditoria grava ações de qualquer organizador e da plataforma; o organizer_id é dado do registro, não filtro.")
public class AuditEventRepositoryImpl implements AuditEventCustomRepository {

	private final NamedParameterJdbcTemplate namedParameterJdbcTemplate;

	@Override
	public long insert(AuditEventRow row) {

		MapSqlParameterSource params = new MapSqlParameterSource()
				.addValue("autorId", row.actorId(), Types.OTHER)
				.addValue("autorNome", row.actorName(), Types.VARCHAR)
				.addValue("autorPapel", row.actorRole(), Types.VARCHAR)
				.addValue("organizerId", row.organizerId(), Types.OTHER)
				.addValue("acao", row.action())
				.addValue("tipoAlvo", row.targetType())
				.addValue("alvoId", row.targetId(), Types.VARCHAR)
				.addValue("dadosAntes", row.beforeData(), Types.VARCHAR)
				.addValue("dadosDepois", row.afterData(), Types.VARCHAR)
				.addValue("enderecoIp", row.ipAddress(), Types.VARCHAR)
				.addValue("requisicaoId", row.requestId(), Types.VARCHAR);

		String sql = """
				INSERT INTO audit_event (actor_id, actor_name, actor_role, organizer_id, action, target_type, target_id,
					before_data, after_data, ip_address, request_id)
				VALUES (:autorId, :autorNome, :autorPapel, :organizerId, :acao, :tipoAlvo, :alvoId,
					CAST(:dadosAntes AS jsonb), CAST(:dadosDepois AS jsonb), CAST(:enderecoIp AS inet), :requisicaoId)
				RETURNING id
				""";

		return namedParameterJdbcTemplate.queryForObject(sql, params, Long.class);
	}

}
