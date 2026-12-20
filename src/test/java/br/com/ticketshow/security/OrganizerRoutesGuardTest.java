package br.com.ticketshow.security;

import br.com.ticketshow.organizer.enums.OrganizerArea;
import br.com.ticketshow.support.PostgresTestSupport;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.mvc.method.annotation.RequestMappingHandlerMapping;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Garante o critério do RNF-17: toda rota /v1/org/** exige uma área válida da equipe com
 * {@code @PreAuthorize("@acesso.area('...')")}. Rota nova do painel sem essa regra quebra o build.
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 19/12/2026
 */
@SpringBootTest
class OrganizerRoutesGuardTest extends PostgresTestSupport {

	private static final Pattern AREA_RULE = Pattern.compile("@acesso\\.area\\('([a-z]+)'\\)");

	@Autowired
	@Qualifier("requestMappingHandlerMapping")
	private RequestMappingHandlerMapping mappings;

	static Optional<String> violation(String path, Method method) {
		if (!path.startsWith("/v1/org/") && !"/v1/org".equals(path)) {
			return Optional.empty();
		}
		PreAuthorize rule = method.getAnnotation(PreAuthorize.class);
		if (rule == null) {
			rule = method.getDeclaringClass().getAnnotation(PreAuthorize.class);
		}
		if (rule == null) {
			return Optional.of(path + " sem @PreAuthorize(\"@acesso.area('...')\")");
		}
		Matcher matcher = AREA_RULE.matcher(rule.value());
		if (!matcher.find()) {
			return Optional.of(path + " com @PreAuthorize sem @acesso.area: " + rule.value());
		}
		if (OrganizerArea.fromCode(matcher.group(1)).isEmpty()) {
			return Optional.of(path + " com área desconhecida: " + matcher.group(1));
		}
		return Optional.empty();
	}

	@Test
	void everyOrganizerRouteRequiresAValidTeamArea() {
		List<String> violations = new ArrayList<>();
		for (Map.Entry<?, HandlerMethod> entry : mappings.getHandlerMethods().entrySet()) {
			HandlerMethod handler = entry.getValue();
			org.springframework.web.servlet.mvc.method.RequestMappingInfo info =
					(org.springframework.web.servlet.mvc.method.RequestMappingInfo) entry.getKey();
			for (String path : info.getPatternValues()) {
				violation(path, handler.getMethod()).ifPresent(violations::add);
			}
		}
		assertThat(violations).isEmpty();
	}

	@Test
	void theCheckCatchesMissingWrongAndUnknownRules() throws NoSuchMethodException {
		assertThat(violation("/v1/org/eventos", Samples.class.getDeclaredMethod("guarded"))).isEmpty();
		assertThat(violation("/v1/me", Samples.class.getDeclaredMethod("open"))).isEmpty();
		assertThat(violation("/v1/org/eventos", Samples.class.getDeclaredMethod("open"))).isPresent();
		assertThat(violation("/v1/org/eventos", Samples.class.getDeclaredMethod("roleOnly"))).isPresent();
		assertThat(violation("/v1/org/eventos", Samples.class.getDeclaredMethod("unknownArea"))).isPresent();
		assertThat(Arrays.stream(OrganizerArea.values()).map(OrganizerArea::getCode))
				.containsExactly("dashboard", "eventos", "locais", "participantes", "cupons", "checkin", "financeiro", "configuracoes");
	}

	/**
	 * Métodos de exemplo para conferir a própria verificação.
	 *
	 * @author kauaferr0412
	 * @version 1.0.0
	 * @since 19/12/2026
	 */
	static class Samples {

		@PreAuthorize("@acesso.area('eventos')")
		@GetMapping
		void guarded() {
		}

		@GetMapping
		void open() {
		}

		@PreAuthorize("hasRole('ORGANIZER')")
		@GetMapping
		void roleOnly() {
		}

		@PreAuthorize("@acesso.area('vendas')")
		@GetMapping
		void unknownArea() {
		}

	}

}
