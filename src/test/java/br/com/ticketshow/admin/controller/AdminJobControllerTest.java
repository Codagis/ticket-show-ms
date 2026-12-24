package br.com.ticketshow.admin.controller;

import br.com.ticketshow.admin.service.ScheduledJobService;
import br.com.ticketshow.support.SecurityTestSupport;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

import java.util.UUID;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * Painel de jobs: só a equipe da plataforma vê; mostra a última execução de cada job.
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 20/12/2026
 */
@SpringBootTest(properties = "ticket-show.jobs.enabled=false")
@AutoConfigureMockMvc
class AdminJobControllerTest extends SecurityTestSupport {

	@Autowired
	private MockMvc mvc;

	@Autowired
	private ScheduledJobService service;

	@BeforeEach
	void clearRuns() {
		jdbc.update("DELETE FROM scheduled_job_run");
	}

	@Test
	void platformTeamSeesTheLatestRunOfEachJob() throws Exception {
		service.run("expirar-reservas", () -> 5);
		service.run("expirar-reservas", () -> {
			throw new IllegalStateException("banco indisponível");
		});
		service.run("lembrete-evento", () -> 12);
		String operations = UUID.randomUUID().toString();
		user(operations, "PLATFORM_OPERATIONS");

		mvc.perform(get("/v1/admin/jobs").header("Authorization", bearer(operations)))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.length()").value(2))
				.andExpect(jsonPath("$[0].job").value("expirar-reservas"))
				.andExpect(jsonPath("$[0].status").value("FAILED"))
				.andExpect(jsonPath("$[0].error").value("IllegalStateException: banco indisponível"))
				.andExpect(jsonPath("$[0].lastSucceededAt").isNotEmpty())
				.andExpect(jsonPath("$[1].job").value("lembrete-evento"))
				.andExpect(jsonPath("$[1].status").value("SUCCEEDED"))
				.andExpect(jsonPath("$[1].processedCount").value(12))
				.andExpect(jsonPath("$[1].durationMs").isNumber());
	}

	@Test
	void othersAreRefused() throws Exception {
		mvc.perform(get("/v1/admin/jobs")).andExpect(status().isUnauthorized());

		String organizer = UUID.randomUUID().toString();
		user(organizer, "ORGANIZER", "PARTICIPANT");
		mvc.perform(get("/v1/admin/jobs").header("Authorization", bearer(organizer)))
				.andExpect(status().isForbidden())
				.andExpect(jsonPath("$.code").value("AUTH_SEM_PERMISSAO"));
	}

}
