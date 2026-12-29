package br.com.ticketshow.admin.service;

import br.com.ticketshow.admin.dto.JobStatusDto;
import br.com.ticketshow.admin.enums.JobRunStatus;
import br.com.ticketshow.support.PostgresTestSupport;
import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.core.instrument.Timer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.IntStream;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Registro das execuções no scheduled_job_run, erro que não derruba o agendador, lotes com cursor e a métrica ticketshow.jobs.runs por job e resultado.
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 20/12/2026
 */
@SpringBootTest(properties = "ticket-show.jobs.enabled=false")
class ScheduledJobServiceTest extends PostgresTestSupport {

	@Autowired
	private ScheduledJobService service;

	@Autowired
	private JdbcTemplate jdbc;

	@Autowired
	private MeterRegistry registry;

	@BeforeEach
	void clearRuns() {
		jdbc.update("DELETE FROM scheduled_job_run");
	}

	private JobStatusDto latest(String job) {
		return service.latestRuns().stream().filter(run -> run.getJobName().equals(job)).findFirst().orElseThrow();
	}

	@Test
	void successfulRunIsRecordedWithItsCount() {
		assertThat(service.run("expirar-reservas", () -> 42)).isEqualTo(JobRunStatus.SUCCEEDED);

		JobStatusDto run = latest("expirar-reservas");
		assertThat(run.getStatus()).isEqualTo(JobRunStatus.SUCCEEDED);
		assertThat(run.getProcessedCount()).isEqualTo(42);
		assertThat(run.getFinishedAt()).isAfterOrEqualTo(run.getStartedAt());
		assertThat(run.getDurationMs()).isNotNegative();
		assertThat(run.getLastSucceededAt()).isEqualTo(run.getFinishedAt());
		assertThat(run.getErrorMessage()).isNull();
	}

	@Test
	void failureIsRecordedAndDoesNotPropagate() {
		service.run("repasse", () -> 3);
		JobRunStatus status = service.run("repasse", () -> {
			throw new IllegalStateException("PSP fora do ar " + "x".repeat(3000));
		});

		assertThat(status).isEqualTo(JobRunStatus.FAILED);
		JobStatusDto run = latest("repasse");
		assertThat(run.getStatus()).isEqualTo(JobRunStatus.FAILED);
		assertThat(run.getErrorMessage()).startsWith("IllegalStateException: PSP fora do ar").hasSize(2000);
		assertThat(run.getLastSucceededAt()).isNotNull().isBefore(run.getStartedAt().plusSeconds(1));
	}

	@Test
	void batchesFollowTheCursorUntilTheLastPartialBatch() {
		List<Integer> ids = IntStream.rangeClosed(1, 7).boxed().toList();
		List<Optional<Integer>> cursors = new ArrayList<>();
		List<Integer> handled = new ArrayList<>();

		JobRunStatus status = service.<Integer>runInBatches("limpar", 3, (last, limit) -> {
			cursors.add(last);
			int after = last.orElse(0);
			return ids.stream().filter(id -> id > after).limit(limit).toList();
		}, handled::add);

		assertThat(status).isEqualTo(JobRunStatus.SUCCEEDED);
		assertThat(handled).containsExactlyElementsOf(ids);
		assertThat(cursors).containsExactly(Optional.empty(), Optional.of(3), Optional.of(6));
		assertThat(latest("limpar").getProcessedCount()).isEqualTo(7);
	}

	@Test
	void exactMultipleStopsOnTheEmptyBatch() {
		List<Integer> handled = new ArrayList<>();
		service.<Integer>runInBatches("exato", 2, (last, limit) -> {
			int after = last.orElse(0);
			return IntStream.rangeClosed(1, 4).boxed().filter(id -> id > after).limit(limit).toList();
		}, handled::add);

		assertThat(handled).containsExactly(1, 2, 3, 4);
	}

	@Test
	void failingItemMarksTheRunFailedWithWhatWasProcessed() {
		JobRunStatus status = service.<Integer>runInBatches("quebra", 10, (last, limit) -> last.map(item -> List.<Integer>of()).orElse(List.of(1, 2, 3)), (Integer item) -> {
			if (item == 3) {
				throw new IllegalArgumentException("item 3 inválido");
			}
		});

		assertThat(status).isEqualTo(JobRunStatus.FAILED);
		assertThat(latest("quebra").getProcessedCount()).isEqualTo(2);
		assertThat(latest("quebra").getLastSucceededAt()).isNull();
	}

	@Test
	void everyRunIsMeasuredByJobAndResult() {
		service.run("metrica", () -> 1);
		service.run("metrica", () -> {
			throw new IllegalStateException("falhou");
		});
		service.<Integer>runInBatches("metrica-lotes", 5, (last, limit) -> List.of(), item -> { });

		assertThat(runs("metrica", JobRunStatus.SUCCEEDED).count()).isEqualTo(1);
		assertThat(runs("metrica", JobRunStatus.FAILED).count()).isEqualTo(1);
		assertThat(runs("metrica-lotes", JobRunStatus.SUCCEEDED).count()).isEqualTo(1);
	}

	private Timer runs(String job, JobRunStatus status) {
		return registry.get(ScheduledJobService.METRIC).tag("job", job).tag("status", status.name()).timer();
	}

}
