package br.com.ticketshow.admin.service;

import br.com.ticketshow.admin.dto.JobStatusDto;
import br.com.ticketshow.admin.enums.JobRunStatus;
import br.com.ticketshow.admin.repository.ScheduledJobRunCustomRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.IntSupplier;

/**
 * Base dos jobs agendados (RNF-26). Um job de qualquer módulo é um método @Scheduled + @SchedulerLock(name = "<job>") que chama run ou runInBatches: a execução fica registrada em scheduled_job_run (início, fim, itens, erro) para o painel do admin. Um erro não derruba o agendador: a execução fica FAILED e o job roda de novo no próximo ciclo. Não abre transação: cada lote decide a sua.
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 20/12/2026
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class ScheduledJobService {

	private static final int MAX_ERROR_LENGTH = 2000;

	private final ScheduledJobRunCustomRepository runRepository;

	public JobRunStatus run(String jobName, IntSupplier work) {
		long runId = runRepository.start(jobName);
		try {
			int processed = work.getAsInt();
			runRepository.finish(runId, JobRunStatus.SUCCEEDED, processed, null);
			return JobRunStatus.SUCCEEDED;
		}
		catch (RuntimeException exception) {
			log.error("Job {} falhou", jobName, exception);
			runRepository.finish(runId, JobRunStatus.FAILED, 0, errorOf(exception));
			return JobRunStatus.FAILED;
		}
	}

	public <T> JobRunStatus runInBatches(String jobName, int batchSize, JobBatchSource<T> source, Consumer<T> handler) {
		long runId = runRepository.start(jobName);
		int processed = 0;
		try {
			Optional<T> last = Optional.empty();
			List<T> batch = source.next(last, batchSize);
			while (!batch.isEmpty()) {
				for (T item : batch) {
					handler.accept(item);
					processed++;
				}
				last = Optional.of(batch.getLast());
				batch = nextBatch(source, last, batchSize, batch.size());
			}
			runRepository.finish(runId, JobRunStatus.SUCCEEDED, processed, null);
			return JobRunStatus.SUCCEEDED;
		}
		catch (RuntimeException exception) {
			log.error("Job {} falhou depois de {} itens", jobName, processed, exception);
			runRepository.finish(runId, JobRunStatus.FAILED, processed, errorOf(exception));
			return JobRunStatus.FAILED;
		}
	}

	@Transactional(readOnly = true)
	public List<JobStatusDto> latestRuns() {
		return runRepository.findLatestPerJob();
	}

	private static <T> List<T> nextBatch(JobBatchSource<T> source, Optional<T> last, int batchSize, int previousSize) {
		if (previousSize < batchSize) {
			return List.of();
		}
		return source.next(last, batchSize);
	}

	private static String errorOf(RuntimeException exception) {
		String error = exception.getClass().getSimpleName() + ": " + exception.getMessage();
		if (error.length() > MAX_ERROR_LENGTH) {
			return error.substring(0, MAX_ERROR_LENGTH);
		}
		return error;
	}

}
