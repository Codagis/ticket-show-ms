package br.com.ticketshow.admin.enums;

import br.com.ticketshow.commons.enums.DomainEnum;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * Situação de uma execução de job agendado (scheduled_job_run.status).
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 20/12/2026
 */
@Getter
@RequiredArgsConstructor
public enum JobRunStatus implements DomainEnum {

	RUNNING("Em execução", "O job começou e ainda não terminou."),

	SUCCEEDED("Concluído", "O job terminou sem erro."),

	FAILED("Falhou", "O job parou com erro; roda de novo no próximo ciclo.");

	private final String label;

	private final String description;

}
