package br.com.ticketshow.admin.controller;

import br.com.ticketshow.admin.dto.JobStatusResponse;
import br.com.ticketshow.admin.service.ScheduledJobService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Painel de jobs do admin (RNF-26): última execução de cada job agendado, com duração, itens processados, erro e último sucesso. Só equipe da plataforma (P18 padrão: todos veem tudo até a subdivisão).
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 20/12/2026
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/v1/admin/jobs")
@Tag(name = "Admin · Jobs")
public class AdminJobController {

	private static final String EXAMPLE = """
			[{"job": "expirar-reservas", "status": "SUCCEEDED", "startedAt": "2026-12-20T13:00:00Z",
			"finishedAt": "2026-12-20T13:00:01.520Z", "durationMs": 1520, "processedCount": 42, "error": null,
			"lastSucceededAt": "2026-12-20T13:00:01.520Z"}]
			""";

	private final ScheduledJobService scheduledJobService;

	@GetMapping
	@PreAuthorize("hasAnyRole('PLATFORM_SUPER_ADMIN', 'PLATFORM_OPERATIONS', 'PLATFORM_FINANCE', 'PLATFORM_COMMERCIAL')")
	@Operation(summary = "Situação dos jobs agendados", description = "Última execução de cada job, em ordem de nome.")
	@ApiResponse(responseCode = "200", description = "Jobs", content = @Content(examples = @ExampleObject(value = EXAMPLE)))
	public List<JobStatusResponse> list() {
		return scheduledJobService.latestRuns().stream().map(JobStatusResponse::from).toList();
	}

}
