package br.com.ticketshow.admin.config;

import br.com.ticketshow.support.PostgresTestSupport;
import net.javacrumbs.shedlock.core.DefaultLockingTaskExecutor;
import net.javacrumbs.shedlock.core.LockConfiguration;
import net.javacrumbs.shedlock.core.LockingTaskExecutor;
import net.javacrumbs.shedlock.provider.jdbctemplate.JdbcTemplateLockProvider;
import net.javacrumbs.shedlock.spring.annotation.SchedulerLock;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.time.Instant;
import java.time.ZoneOffset;
import java.util.TimeZone;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Critério do RNF-26: com duas instâncias da API no mesmo banco, cada job roda uma vez por ciclo. Cada instância é
 * um LockProvider próprio (como em processos separados) sobre a tabela shedlock real.
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 20/12/2026
 */
@SpringBootTest(properties = "ticket-show.jobs.enabled=false")
@Import(SchedulerLockTest.SampleJob.class)
class SchedulerLockTest extends PostgresTestSupport {

	@Autowired
	private JdbcTemplate jdbc;

	@Autowired
	private SampleJob sampleJob;

	@BeforeEach
	void clearLocks() {
		jdbc.update("DELETE FROM shedlock");
		sampleJob.runs().set(0);
	}

	private LockingTaskExecutor instance(String host) {
		return new DefaultLockingTaskExecutor(new JdbcTemplateLockProvider(JdbcTemplateLockProvider.Configuration.builder()
				.withJdbcTemplate(jdbc)
				.withTableName("shedlock")
				.withTimeZone(TimeZone.getTimeZone(ZoneOffset.UTC))
				.withLockedByValue(host)
				.build()));
	}

	@Test
	void twoInstancesRunTheJobOncePerCycle() throws Exception {
		AtomicInteger runs = new AtomicInteger();
		CountDownLatch start = new CountDownLatch(1);
		LockConfiguration cycle = new LockConfiguration(Instant.now(), "lembrete-evento", Duration.ofMinutes(5), Duration.ofSeconds(2));
		ExecutorService pool = Executors.newFixedThreadPool(2);
		for (String host : new String[] {"api-1", "api-2"}) {
			LockingTaskExecutor executor = instance(host);
			pool.submit(() -> {
				start.await();
				executor.executeWithLock((Runnable) runs::incrementAndGet, cycle);
				return null;
			});
		}
		start.countDown();
		pool.shutdown();
		assertThat(pool.awaitTermination(10, TimeUnit.SECONDS)).isTrue();

		assertThat(runs).hasValue(1);
		assertThat(jdbc.queryForObject("SELECT locked_by FROM shedlock WHERE name = 'lembrete-evento'", String.class))
				.isIn("api-1", "api-2");
		assertThat(jdbc.queryForObject(
				"SELECT lock_until BETWEEN now() AND now() + interval '6 minutes' FROM shedlock WHERE name = 'lembrete-evento'", Boolean.class))
				.isTrue();
	}

	@Test
	void theNextCycleRunsAgainAfterTheLockIsReleased() {
		AtomicInteger runs = new AtomicInteger();
		LockingTaskExecutor first = instance("api-1");
		LockingTaskExecutor second = instance("api-2");
		LockConfiguration cycleOne = new LockConfiguration(Instant.now(), "repasse", Duration.ofMinutes(5), Duration.ZERO);

		first.executeWithLock((Runnable) runs::incrementAndGet, cycleOne);
		second.executeWithLock((Runnable) runs::incrementAndGet,
				new LockConfiguration(Instant.now(), "repasse", Duration.ofMinutes(5), Duration.ZERO));

		assertThat(runs).hasValue(2);
	}

	@Test
	void annotatedJobSkipsWhileAnotherInstanceHoldsTheLock() {
		jdbc.update("INSERT INTO shedlock (name, lock_until, locked_at, locked_by) VALUES ('job-exemplo', now() + interval '1 hour', now(), 'outra-instancia')");
		sampleJob.execute();
		assertThat(sampleJob.runs()).hasValue(0);

		jdbc.update("UPDATE shedlock SET lock_until = now() - interval '1 second' WHERE name = 'job-exemplo'");
		sampleJob.execute();
		assertThat(sampleJob.runs()).hasValue(1);
	}

	/**
	 * Job de exemplo com a mesma anotação dos jobs reais.
	 *
	 * @author kauaferr0412
	 * @version 1.0.0
	 * @since 20/12/2026
	 */
	@Component
	static class SampleJob {

		private final AtomicInteger runs = new AtomicInteger();

		public AtomicInteger runs() {
			return runs;
		}

		@SchedulerLock(name = "job-exemplo", lockAtMostFor = "PT1M")
		public void execute() {
			runs.incrementAndGet();
		}

	}

}
