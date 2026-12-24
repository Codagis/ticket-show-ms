package br.com.ticketshow.admin.dto;

import br.com.ticketshow.admin.enums.JobRunStatus;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.Instant;

/**
 * Situação de um job no painel do admin (GET /v1/admin/jobs).
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 20/12/2026
 */
@Schema(name = "JobStatus")
public record JobStatusResponse(
		@Schema(description = "Nome do job.", example = "expirar-reservas") String job,
		@Schema(description = "Situação da última execução.") JobRunStatus status,
		@Schema(description = "Início da última execução.") Instant startedAt,
		@Schema(description = "Fim da última execução; vazio enquanto roda.") Instant finishedAt,
		@Schema(description = "Duração da última execução, em milissegundos.", example = "1520") Long durationMs,
		@Schema(description = "Itens processados na última execução.", example = "42") int processedCount,
		@Schema(description = "Erro da última execução, se falhou.") String error,
		@Schema(description = "Último fim sem erro; vazio se nunca terminou bem.") Instant lastSucceededAt) {

	public static JobStatusResponse from(JobStatusDto dto) {
		return new JobStatusResponse(dto.getJobName(), dto.getStatus(), dto.getStartedAt(), dto.getFinishedAt(),
				dto.getDurationMs(), dto.getProcessedCount(), dto.getErrorMessage(), dto.getLastSucceededAt());
	}

}
