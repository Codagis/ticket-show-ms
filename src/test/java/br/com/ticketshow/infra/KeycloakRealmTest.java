package br.com.ticketshow.infra;

import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.json.JsonMapper;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Confere o realm versionado do Keycloak (RNF-16): clientes PKCE, papéis, tempos de sessão, senha, bloqueio, 2FA de
 * organizador e admin, e contas de demonstração com os mesmos ids e papéis do seed da API.
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 17/12/2026
 */
class KeycloakRealmTest {

	private static final Path REALM = Path.of("infra/keycloak/import/ticket-show-realm.json");

	private static final Path DEMO_USERS = Path.of("infra/keycloak/demo/ticket-show-users-0.json");

	private static final Path DEMO_SEED = Path.of("src/main/resources/db/seed/R__demo_accounts.sql");

	private static final List<String> PUBLIC_CLIENTS = List.of("ticket-show-cliente", "ticket-show-organizador",
			"ticket-show-admin", "ticket-show-app-cliente", "ticket-show-app-organizador");

	private static final Map<String, String> SEED_ROLE_TO_REALM_ROLE = Map.of("PARTICIPANT", "participante",
			"ORGANIZER", "organizador", "PLATFORM_SUPER_ADMIN", "admin");

	private final JsonMapper mapper = JsonMapper.builder().build();

	@Test
	void publicClientsUseAuthorizationCodeWithPkceOnly() throws IOException {
		JsonNode realm = read(REALM);

		for (String clientId : PUBLIC_CLIENTS) {
			JsonNode client = client(realm, clientId);
			assertThat(client.path("publicClient").asBoolean()).as(clientId).isTrue();
			assertThat(client.path("standardFlowEnabled").asBoolean()).as(clientId).isTrue();
			assertThat(client.path("implicitFlowEnabled").asBoolean()).as(clientId).isFalse();
			assertThat(client.path("directAccessGrantsEnabled").asBoolean()).as(clientId).isFalse();
			assertThat(client.path("attributes").path("pkce.code.challenge.method").asString()).as(clientId).isEqualTo("S256");
		}
	}

	@Test
	void apiClientIsConfidentialWithSecretFromEnvironment() throws IOException {
		JsonNode client = client(read(REALM), "ticket-show-ms");

		assertThat(client.path("publicClient").asBoolean()).isFalse();
		assertThat(client.path("serviceAccountsEnabled").asBoolean()).isTrue();
		assertThat(client.path("standardFlowEnabled").asBoolean()).isFalse();
		assertThat(client.path("secret").asString()).isEqualTo("${KC_TICKET_SHOW_MS_SECRET}");
	}

	@Test
	void sessionPasswordAndBruteForceFollowTheCard() throws IOException {
		JsonNode realm = read(REALM);

		assertThat(realm.path("realm").asString()).isEqualTo("ticket-show");
		assertThat(realm.path("accessTokenLifespan").asInt()).isEqualTo(300);
		assertThat(realm.path("ssoSessionIdleTimeout").asInt()).isEqualTo(1800);
		assertThat(client(realm, "ticket-show-admin").path("attributes").path("client.session.max.lifespan").asString())
				.isEqualTo("28800");
		assertThat(realm.path("passwordPolicy").asString()).contains("length(8)").contains("notEmail");
		assertThat(realm.path("bruteForceProtected").asBoolean()).isTrue();
		assertThat(realm.path("failureFactor").asInt()).isEqualTo(5);
		assertThat(realm.path("waitIncrementSeconds").asInt()).isEqualTo(900);
		assertThat(realm.path("actionTokenGeneratedByUserLifespan").asInt()).isEqualTo(3600);
		assertThat(realm.path("loginTheme").asString()).isEqualTo("ticket-show");
		assertThat(realm.path("defaultLocale").asString()).isEqualTo("pt-BR");
	}

	@Test
	void organizerAndAdminRequireSecondFactorAndParticipantIsDefault() throws IOException {
		JsonNode realm = read(REALM);
		JsonNode roles = realm.path("roles").path("realm");

		assertThat(compositesOf(roles, "organizador")).contains("segundo-fator");
		assertThat(compositesOf(roles, "admin")).contains("segundo-fator");
		assertThat(compositesOf(roles, "participante")).doesNotContain("segundo-fator");
		assertThat(compositesOf(roles, "default-roles-ticket-show")).contains("participante");
		assertThat(realm.path("browserFlow").asString()).isEqualTo("navegador ticket-show");
		assertThat(realm.path("authenticatorConfig").get(0).path("config").path("condUserRole").asString())
				.isEqualTo("segundo-fator");
	}

	@Test
	void demoUsersMatchTheApiSeed() throws IOException {
		Map<String, String> seedEmails = seedEmails();
		Map<String, String> seedRoles = seedRoles();
		Map<String, String> keycloakEmails = new HashMap<>();
		Set<String> defaultRoles = compositesOf(read(REALM).path("roles").path("realm"), "default-roles-ticket-show");

		for (JsonNode user : read(DEMO_USERS).path("users")) {
			String id = user.path("id").asString();
			keycloakEmails.put(id, user.path("email").asString());
			Set<String> roles = new HashSet<>(defaultRoles);
			user.path("realmRoles").forEach(role -> roles.add(role.asString()));
			String expected = SEED_ROLE_TO_REALM_ROLE.get(seedRoles.get(id));
			assertThat(roles).as(id).contains("default-roles-ticket-show", expected);
		}

		assertThat(keycloakEmails).isEqualTo(seedEmails);
	}

	private JsonNode read(Path file) throws IOException {
		return mapper.readTree(Files.readString(file, StandardCharsets.UTF_8));
	}

	private static JsonNode client(JsonNode realm, String clientId) {
		JsonNode found = null;
		for (JsonNode client : realm.path("clients")) {
			if (clientId.equals(client.path("clientId").asString())) {
				found = client;
			}
		}
		assertThat(found).as(clientId).isNotNull();
		return found;
	}

	private static Set<String> compositesOf(JsonNode roles, String name) {
		Set<String> composites = new HashSet<>();
		for (JsonNode role : roles) {
			if (name.equals(role.path("name").asString())) {
				role.path("composites").path("realm").forEach(child -> composites.add(child.asString()));
			}
		}
		return composites;
	}

	private static Map<String, String> seedEmails() throws IOException {
		return pairs(Pattern.compile("\\('([0-9a-f-]{36})', '[0-9a-f-]{36}', '[^']*', '([^']+@[^']+)'"));
	}

	private static Map<String, String> seedRoles() throws IOException {
		return pairs(Pattern.compile("\\('([0-9a-f-]{36})', '([A-Z_]+)'\\)"));
	}

	private static Map<String, String> pairs(Pattern pattern) throws IOException {
		Map<String, String> pairs = new HashMap<>();
		Matcher matcher = pattern.matcher(Files.readString(DEMO_SEED, StandardCharsets.UTF_8));
		while (matcher.find()) {
			pairs.put(matcher.group(1), matcher.group(2));
		}
		assertThat(pairs).isNotEmpty();
		return pairs;
	}
}
