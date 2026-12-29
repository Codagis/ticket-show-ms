package br.com.ticketshow.audit.vo;

import br.com.ticketshow.commons.exception.DomainRuleViolationException;
import br.com.ticketshow.security.vo.ApiAuthentication;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.jwt.Jwt;

import java.util.Arrays;
import java.util.List;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * Quem a auditoria registra como autor: nome do token com fallback, papel de plataforma mais alto, primeiro acesso sem conta, outros tipos de login e o limite do nome.
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 24/12/2026
 */
class AuditActorTest {

	@AfterEach
	void clearContext() {
		SecurityContextHolder.clearContext();
	}

	private static void signIn(Jwt token, UUID userId, String... roles) {
		List<SimpleGrantedAuthority> authorities = Arrays.stream(roles).map(SimpleGrantedAuthority::new).toList();
		SecurityContextHolder.getContext().setAuthentication(new ApiAuthentication(token, authorities, userId));
	}

	private static Jwt.Builder token(String subject) {
		return Jwt.withTokenValue("token").header("alg", "none").subject(subject);
	}

	@Test
	void platformRoleWinsOverOrganizerAndParticipant() {
		UUID userId = UUID.randomUUID();
		signIn(token("sub-1").claim("preferred_username", "ana@demo.com").build(), userId,
				"ROLE_PARTICIPANT", "ROLE_ORGANIZER", "ROLE_PLATFORM_FINANCE");

		AuditActor actor = AuditActor.current();

		assertThat(actor.id()).isEqualTo(userId);
		assertThat(actor.name()).isEqualTo("ana@demo.com");
		assertThat(actor.role()).isEqualTo("PLATFORM_FINANCE");
		assertThat(actor.organizerId()).isNull();
	}

	@Test
	void firstAccessWithoutAccountKeepsOnlyTheSubject() {
		signIn(token("sub-novo").build(), null);

		AuditActor actor = AuditActor.current();

		assertThat(actor.id()).isNull();
		assertThat(actor.name()).isEqualTo("sub-novo");
		assertThat(actor.role()).isNull();
		assertThat(actor.idText()).isEmpty();
	}

	@Test
	void otherAuthenticationsAreTheSystem() {
		SecurityContextHolder.getContext().setAuthentication(new UsernamePasswordAuthenticationToken("x", "y", List.of()));

		assertThat(AuditActor.current()).isEqualTo(AuditActor.SYSTEM);
		assertThat(AuditActor.SYSTEM.nameText()).isEmpty();
	}

	@Test
	void longNamesAreCutToTheColumnSize() {
		AuditActor actor = AuditActor.of(null, "N".repeat(200), null, null);

		assertThat(actor.name()).hasSize(150);
		assertThatThrownBy(() -> new AuditActor(null, null, "R".repeat(31), null)).isInstanceOf(DomainRuleViolationException.class);
	}

}
