package br.com.ticketshow.security;

import br.com.ticketshow.commons.exception.ResourceNotFoundException;
import br.com.ticketshow.organizer.dto.OrganizerMembershipChanged;
import br.com.ticketshow.security.service.OrganizerAccessService;
import br.com.ticketshow.security.vo.StaffPrincipal;
import br.com.ticketshow.support.SecurityTestSupport;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.annotation.Import;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

import static org.hamcrest.Matchers.matchesPattern;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * Regras de acesso do RNF-17 de ponta a ponta: token do Keycloak validado, papéis do banco, área da equipe (403),
 * recurso de outro organizador (404), cache invalidado na mudança e o login separado do staff em /v1/checkin/**.
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 19/12/2026
 */
@SpringBootTest
@AutoConfigureMockMvc
@Import(AuthorizationRulesTest.SampleRoutes.class)
class AuthorizationRulesTest extends SecurityTestSupport {

	@Autowired
	private MockMvc mvc;

	@Autowired
	private ApplicationEventPublisher events;

	private ResultActions call(String path, String authorization) throws Exception {
		return mvc.perform(get(path).header("Authorization", authorization));
	}

	private static String subject() {
		return UUID.randomUUID().toString();
	}

	@Test
	void requestWithoutTokenGetsProblem401WithTraceId() throws Exception {
		mvc.perform(get("/v1/org/exemplo/financeiro").header("X-Request-Id", "pedido-12345678"))
				.andExpect(status().isUnauthorized())
				.andExpect(content().contentTypeCompatibleWith("application/problem+json"))
				.andExpect(header().string("WWW-Authenticate", "Bearer"))
				.andExpect(jsonPath("$.code").value("AUTH_NAO_AUTENTICADO"))
				.andExpect(jsonPath("$.status").value(401))
				.andExpect(jsonPath("$.instance").value("/v1/org/exemplo/financeiro"))
				.andExpect(jsonPath("$.traceId").value("pedido-12345678"));
	}

	@Test
	void tokensThatFailAnyValidationAreRefused() throws Exception {
		String sub = subject();
		user(sub, "ORGANIZER");
		List<String> refused = List.of(
				bearerSignedByAnotherKey(sub),
				bearer(sub, claims -> claims.put("iss", "http://localhost:8181/realms/outro")),
				bearer(sub, claims -> claims.put("aud", List.of("account"))),
				bearer(sub, claims -> claims.put("azp", "cliente-desconhecido")),
				bearer(sub, claims -> claims.put("typ", "ID")),
				bearer(sub, claims -> claims.put("exp", java.util.Date.from(java.time.Instant.now().minusSeconds(120)))),
				"Bearer nao-e-um-jwt");
		for (String authorization : refused) {
			call("/v1/exemplo/eu", authorization)
					.andExpect(status().isUnauthorized())
					.andExpect(jsonPath("$.code").value("AUTH_NAO_AUTENTICADO"))
					.andExpect(jsonPath("$.traceId").value(matchesPattern("[0-9a-f]{32}")));
		}
	}

	@Test
	void closedAccountCannotEnter() throws Exception {
		String sub = subject();
		closeAccount(user(sub, "PARTICIPANT"));

		call("/v1/exemplo/eu", bearer(sub)).andExpect(status().isUnauthorized());
	}

	@Test
	void rolesComeFromTheDatabaseNotFromTheToken() throws Exception {
		String participant = subject();
		user(participant, "PARTICIPANT");
		String admin = subject();
		user(admin, "PLATFORM_SUPER_ADMIN");
		String claimsAdmin = "realm_access";

		call("/v1/exemplo/plataforma", bearer(participant, claims -> claims.put(claimsAdmin, Map.of("roles", List.of("admin")))))
				.andExpect(status().isForbidden())
				.andExpect(jsonPath("$.code").value("AUTH_SEM_PERMISSAO"));
		call("/v1/exemplo/plataforma", bearer(admin)).andExpect(status().isOk());
	}

	@Test
	void firstLoginWithoutProfileIsAuthenticatedButHasNoRoles() throws Exception {
		call("/v1/exemplo/eu", bearer(subject())).andExpect(status().isOk()).andExpect(jsonPath("$.roles").isEmpty());
	}

	@Test
	void ownerAndAdministratorReachEveryArea() throws Exception {
		String owner = subject();
		UUID organizerId = organizer(user(owner, "ORGANIZER"));
		String administrator = subject();
		member(organizerId, user(administrator, "ORGANIZER"), "ADMINISTRATOR", "ACTIVE");

		for (String sub : List.of(owner, administrator)) {
			call("/v1/org/exemplo/financeiro", bearer(sub))
					.andExpect(status().isOk())
					.andExpect(jsonPath("$.organizerId").value(organizerId.toString()));
			call("/v1/org/exemplo/configuracoes", bearer(sub)).andExpect(status().isOk());
		}
	}

	@Test
	void teamRoleWithoutTheAreaGets403WithTheTeamCode() throws Exception {
		UUID organizerId = organizer(user(subject(), "ORGANIZER"));
		String editor = subject();
		member(organizerId, user(editor, "ORGANIZER"), "EDITOR", "ACTIVE");
		String finance = subject();
		member(organizerId, user(finance, "ORGANIZER"), "FINANCE", "ACTIVE");
		String checkinOnly = subject();
		member(organizerId, user(checkinOnly, "ORGANIZER"), "CHECKIN_ONLY", "ACTIVE");

		call("/v1/org/exemplo/financeiro", bearer(editor))
				.andExpect(status().isForbidden())
				.andExpect(content().contentTypeCompatibleWith("application/problem+json"))
				.andExpect(jsonPath("$.code").value("EQUIPE_PAPEL_SEM_ACESSO"))
				.andExpect(jsonPath("$.detail").value("Seu papel na equipe (Editor) não dá acesso a esta área."));
		call("/v1/org/exemplo/financeiro", bearer(finance)).andExpect(status().isOk());
		call("/v1/org/exemplo/eventos/" + UUID.randomUUID(), bearer(finance))
				.andExpect(status().isForbidden())
				.andExpect(jsonPath("$.code").value("EQUIPE_PAPEL_SEM_ACESSO"));
		call("/v1/org/exemplo/configuracoes", bearer(checkinOnly)).andExpect(status().isForbidden());
		call("/v1/org/exemplo/checkin", bearer(checkinOnly)).andExpect(status().isOk());
	}

	@Test
	void whoIsNotInATeamGets403() throws Exception {
		UUID organizerId = organizer(user(subject(), "ORGANIZER"));
		String invited = subject();
		member(organizerId, user(invited, "ORGANIZER"), "ADMINISTRATOR", "INVITED");
		String participant = subject();
		user(participant, "PARTICIPANT");
		String admin = subject();
		user(admin, "PLATFORM_SUPER_ADMIN");

		for (String sub : List.of(invited, participant, admin, subject())) {
			call("/v1/org/exemplo/checkin", bearer(sub))
					.andExpect(status().isForbidden())
					.andExpect(jsonPath("$.code").value("AUTH_SEM_PERMISSAO"));
		}
	}

	@Test
	void resourceOfAnotherOrganizerAnswers404() throws Exception {
		String owner = subject();
		UUID mine = organizer(user(owner, "ORGANIZER"));
		UUID other = organizer(user(subject(), "ORGANIZER"));
		UUID myEvent = UUID.randomUUID();
		UUID otherEvent = UUID.randomUUID();
		SampleRoutes.EVENTS.put(myEvent, mine);
		SampleRoutes.EVENTS.put(otherEvent, other);

		call("/v1/org/exemplo/eventos/" + myEvent, bearer(owner)).andExpect(status().isOk());
		call("/v1/org/exemplo/eventos/" + otherEvent, bearer(owner))
				.andExpect(status().isNotFound())
				.andExpect(content().contentTypeCompatibleWith("application/problem+json"))
				.andExpect(jsonPath("$.code").value("RECURSO_NAO_ENCONTRADO"));
		call("/v1/org/exemplo/eventos/" + UUID.randomUUID(), bearer(owner)).andExpect(status().isNotFound());
	}

	@Test
	void roleChangeIsCachedUntilTheMembershipEventInvalidatesIt() throws Exception {
		UUID organizerId = organizer(user(subject(), "ORGANIZER"));
		String sub = subject();
		UUID userId = user(sub, "ORGANIZER");
		member(organizerId, userId, "EDITOR", "ACTIVE");
		call("/v1/org/exemplo/financeiro", bearer(sub)).andExpect(status().isForbidden());

		jdbc.update("UPDATE organizer_member SET role = 'FINANCE' WHERE user_id = ?", userId);
		call("/v1/org/exemplo/financeiro", bearer(sub)).andExpect(status().isForbidden());

		events.publishEvent(new OrganizerMembershipChanged(userId));
		call("/v1/org/exemplo/financeiro", bearer(sub)).andExpect(status().isOk());
	}

	@Test
	void staffUsesItsOwnDeviceTokenOnCheckinRoutes() throws Exception {
		String owner = subject();
		UUID organizerId = organizer(user(owner, "ORGANIZER"));
		UUID eventId = event(organizerId);

		String active = staffToken(organizerId, eventId, "ACTIVE", true, "1 day", false);
		call("/v1/checkin/exemplo", "Bearer " + active)
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.eventId").value(eventId.toString()))
				.andExpect(jsonPath("$.organizerId").value(organizerId.toString()));

		call("/v1/checkin/exemplo", "Bearer " + staffToken(organizerId, eventId, "PAUSED", true, "1 day", false))
				.andExpect(status().isForbidden())
				.andExpect(jsonPath("$.code").value("STAFF_PAUSADO"));
		call("/v1/checkin/exemplo", "Bearer " + staffToken(organizerId, eventId, "REQUESTED", false, "1 day", false))
				.andExpect(status().isForbidden())
				.andExpect(jsonPath("$.code").value("STAFF_AGUARDANDO"));
		call("/v1/checkin/exemplo", "Bearer " + staffToken(organizerId, eventId, "ACTIVE", false, "1 day", false))
				.andExpect(jsonPath("$.code").value("STAFF_AGUARDANDO"));
		for (String refused : List.of(
				"Bearer " + staffToken(organizerId, eventId, "ACTIVE", true, "-1 hour", false),
				"Bearer " + staffToken(organizerId, eventId, "ACTIVE", true, "1 day", true),
				"Bearer desconhecido",
				bearer(owner))) {
			call("/v1/checkin/exemplo", refused)
					.andExpect(status().isUnauthorized())
					.andExpect(jsonPath("$.code").value("AUTH_NAO_AUTENTICADO"));
		}
		mvc.perform(get("/v1/checkin/exemplo")).andExpect(status().isUnauthorized());
	}

	@Test
	void staffTokenIsNotAcceptedOutsideCheckin() throws Exception {
		UUID organizerId = organizer(user(subject(), "ORGANIZER"));
		String token = staffToken(organizerId, event(organizerId), "ACTIVE", true, "1 day", false);

		call("/v1/exemplo/eu", "Bearer " + token).andExpect(status().isUnauthorized());
	}

	/**
	 * Rotas de exemplo, só deste teste, com as anotações que as rotas reais do organizador usam.
	 *
	 * @author kauaferr0412
	 * @version 1.0.0
	 * @since 19/12/2026
	 */
	@RestController
	static class SampleRoutes {

		static final Map<UUID, UUID> EVENTS = new ConcurrentHashMap<>();

		private final OrganizerAccessService acesso;

		SampleRoutes(OrganizerAccessService acesso) {
			this.acesso = acesso;
		}

		@GetMapping("/v1/exemplo/eu")
		Map<String, Object> me(org.springframework.security.core.Authentication authentication) {
			return Map.of("sub", authentication.getName(), "roles", authentication.getAuthorities().stream().map(Object::toString).toList());
		}

		@PreAuthorize("hasRole('PLATFORM_SUPER_ADMIN')")
		@GetMapping("/v1/exemplo/plataforma")
		Map<String, String> platform() {
			return Map.of("ok", "sim");
		}

		@PreAuthorize("@acesso.area('financeiro')")
		@GetMapping("/v1/org/exemplo/financeiro")
		Map<String, UUID> finance() {
			return Map.of("organizerId", acesso.context().organizerId());
		}

		@PreAuthorize("@acesso.area('configuracoes')")
		@GetMapping("/v1/org/exemplo/configuracoes")
		Map<String, UUID> settings() {
			return Map.of("organizerId", acesso.context().organizerId());
		}

		@PreAuthorize("@acesso.area('checkin')")
		@GetMapping("/v1/org/exemplo/checkin")
		Map<String, UUID> checkin() {
			return Map.of("organizerId", acesso.context().organizerId());
		}

		@PreAuthorize("@acesso.area('eventos')")
		@GetMapping("/v1/org/exemplo/eventos/{id}")
		Map<String, UUID> event(@PathVariable UUID id) {
			UUID organizerId = acesso.context().organizerId();
			if (!organizerId.equals(EVENTS.get(id))) {
				throw new ResourceNotFoundException("Evento");
			}
			return Map.of("id", id);
		}

		@GetMapping("/v1/checkin/exemplo")
		StaffPrincipal staff(@AuthenticationPrincipal StaffPrincipal staff) {
			return staff;
		}

	}

}
