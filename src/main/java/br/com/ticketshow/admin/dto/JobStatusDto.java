package br.com.ticketshow.admin.dto;

import br.com.ticketshow.admin.enums.JobRunStatus;
import lombok.Data;

import java.time.Instant;

/**
 * Linha do painel de jobs: a última execução de um job e quando ele terminou bem pela última vez.
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 20/12/2026
 */
@Data
public class JobStatusDto {

	private String jobName;

	private JobRunStatus status;

	private Instant startedAt;

	private Instant finishedAt;

	private Long durationMs;

	private int processedCount;

	private String errorMessage;

	private Instant lastSucceededAt;

}
