package br.com.ticketshow.admin.repository;

import br.com.ticketshow.admin.dto.JobStatusDto;
import br.com.ticketshow.admin.enums.JobRunStatus;

import java.util.List;

/**
 * Registro das execuções dos jobs agendados (scheduled_job_run).
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 20/12/2026
 */
public interface ScheduledJobRunCustomRepository {

	long start(String jobName);

	void finish(long runId, JobRunStatus status, int processedCount, String errorMessage);

	List<JobStatusDto> findLatestPerJob();

}
