package br.com.ticketshow.admin.repository;

import br.com.ticketshow.admin.dto.JobStatusDto;
import br.com.ticketshow.admin.enums.JobRunStatus;
import br.com.ticketshow.commons.annotation.CrossOrganizerQuery;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * SQL do registro de execuções: abre a execução como RUNNING, fecha com o resultado e lista a última de cada job com o último sucesso.
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 20/12/2026
 */
@Repository
@RequiredArgsConstructor
@CrossOrganizerQuery("Execuções de jobs da plataforma, sem organizador.")
public class ScheduledJobRunRepositoryImpl implements ScheduledJobRunCustomRepository {

	private final NamedParameterJdbcTemplate namedParameterJdbcTemplate;

	@Override
	public long start(String jobName) {

		MapSqlParameterSource params = new MapSqlParameterSource()
				.addValue("nomeDoJob", jobName);

		String sql = """
				INSERT INTO scheduled_job_run (job_name)
				VALUES (:nomeDoJob)
				RETURNING id
				""";

		return namedParameterJdbcTemplate.queryForObject(sql, params, Long.class);
	}

	@Override
	public void finish(long runId, JobRunStatus status, int processedCount, String errorMessage) {

		MapSqlParameterSource params = new MapSqlParameterSource()
				.addValue("execucaoId", runId)
				.addValue("situacao", status.name())
				.addValue("processados", processedCount)
				.addValue("erro", errorMessage);

		String sql = """
				UPDATE scheduled_job_run
				SET status = :situacao, processed_count = :processados, error_message = :erro, finished_at = clock_timestamp()
				WHERE id = :execucaoId
				""";

		namedParameterJdbcTemplate.update(sql, params);
	}

	@Override
	public List<JobStatusDto> findLatestPerJob() {

		String situacaoConcluida = JobRunStatus.SUCCEEDED.name();

		MapSqlParameterSource params = new MapSqlParameterSource()
				.addValue("situacaoConcluida", situacaoConcluida);

		String sql = """
				SELECT ult.job_name jobName, ult.status status, ult.started_at startedAt, ult.finished_at finishedAt,
					CAST(EXTRACT(EPOCH FROM (ult.finished_at - ult.started_at)) * 1000 AS bigint) durationMs,
					ult.processed_count processedCount, ult.error_message errorMessage,
					(SELECT MAX(suc.finished_at) FROM scheduled_job_run suc
						WHERE suc.job_name = ult.job_name AND suc.status = :situacaoConcluida) lastSucceededAt
				FROM (
					SELECT DISTINCT ON (run.job_name) run.job_name, run.status, run.started_at, run.finished_at,
						run.processed_count, run.error_message
					FROM scheduled_job_run run
					ORDER BY run.job_name, run.started_at DESC, run.id DESC
				) ult
				ORDER BY ult.job_name
				""";

		return namedParameterJdbcTemplate.query(sql, params, new BeanPropertyRowMapper<>(JobStatusDto.class));
	}

}
