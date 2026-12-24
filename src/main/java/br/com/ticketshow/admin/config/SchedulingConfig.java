package br.com.ticketshow.admin.config;

import net.javacrumbs.shedlock.core.LockProvider;
import net.javacrumbs.shedlock.provider.jdbctemplate.JdbcTemplateLockProvider;
import net.javacrumbs.shedlock.spring.annotation.EnableSchedulerLock;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.scheduling.annotation.EnableScheduling;

import javax.sql.DataSource;
import java.time.ZoneOffset;
import java.util.TimeZone;

/**
 * Liga os jobs agendados (RNF-26): @Scheduled do Spring com lock do ShedLock na tabela shedlock, para cada job rodar uma vez por ciclo mesmo com várias instâncias da API. Os horários vão em UTC para a coluna timestamptz, com o relógio da instância (as instâncias precisam de NTP); o modo usingDbTime do ShedLock compara horário sem fuso com timestamptz e erra pelo fuso da sessão. Lock máximo padrão de 30 min, se a instância morrer no meio do job. ticket-show.jobs.enabled=false desliga o agendamento (o lock continua valendo).
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 20/12/2026
 */
@Configuration
@EnableSchedulerLock(defaultLockAtMostFor = "PT30M")
public class SchedulingConfig {

	@Bean
	public LockProvider lockProvider(DataSource dataSource) {
		return new JdbcTemplateLockProvider(JdbcTemplateLockProvider.Configuration.builder()
				.withJdbcTemplate(new JdbcTemplate(dataSource))
				.withTableName("shedlock")
				.withTimeZone(TimeZone.getTimeZone(ZoneOffset.UTC))
				.build());
	}

	/**
	 * Agendamento ligado, a não ser que ticket-show.jobs.enabled seja false.
	 *
	 * @author kauaferr0412
	 * @version 1.0.0
	 * @since 20/12/2026
	 */
	@Configuration
	@EnableScheduling
	@ConditionalOnProperty(name = "ticket-show.jobs.enabled", havingValue = "true", matchIfMissing = true)
	static class EnabledScheduling {

	}

}
