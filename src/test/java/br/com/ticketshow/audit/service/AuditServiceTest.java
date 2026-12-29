package br.com.ticketshow.audit.service;

import br.com.ticketshow.audit.dto.AuditEntry;
import br.com.ticketshow.audit.enums.AuditAction;
import br.com.ticketshow.audit.enums.AuditTargetType;
import br.com.ticketshow.checkin.enums.StaffRole;
import br.com.ticketshow.commons.vo.TraceId;
import br.com.ticketshow.security.vo.ApiAuthentication;
import br.com.ticketshow.security.vo.StaffAuthentication;
import br.com.ticketshow.security.vo.StaffPrincipal;
import br.com.ticketshow.support.PostgresTestSupport;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.slf4j.MDC;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.transaction.IllegalTransactionStateException;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.support.TransactionTemplate;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * Auditoria de negócio (RNF-27): quem agiu, papel, organizador, IP, traceId e antes → depois em audit_event; gravação presa à transação da ação; leitura sensível em transação só de leitura; registro imutável; e o audit_change_log atribuído a quem agiu.
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 24/12/2026
 */
@SpringBootTest(properties = "ticket-show.jobs.enabled=false")
class AuditServiceTest extends PostgresTestSupport {

	@Autowired
	private AuditService auditService;

	@Autowired
	private JdbcTemplate jdbc;

	@Autowired
	private PlatformTransactionManager transactionManager;

	@BeforeEach
	@AfterEach
	void clearContext() {
		SecurityContextHolder.clearContext();
		RequestContextHolder.resetRequestAttributes();
		MDC.remove(TraceId.MDC_KEY);
	}

	private static UUID signInAsPlatformOperator() {
		UUID userId = UUID.randomUUID();
		Jwt token = Jwt.withTokenValue("token").header("alg", "none").subject(userId.toString()).claim("name", "Bruna Operações").build();
		SecurityContextHolder.getContext().setAuthentication(new ApiAuthentication(token,
				List.of(new SimpleGrantedAuthority("ROLE_PARTICIPANT"), new SimpleGrantedAuthority("ROLE_PLATFORM_OPERATIONS")), userId));
		return userId;
	}

	private static void requestFrom(String ip, String traceId) {
		MockHttpServletRequest request = new MockHttpServletRequest();
		request.setRemoteAddr(ip);
		RequestContextHolder.setRequestAttributes(new ServletRequestAttributes(request));
		MDC.put(TraceId.MDC_KEY, traceId);
	}

	private Map<String, Object> event(long id) {
		return jdbc.queryForMap("""
				select actor_id, actor_name, actor_role, organizer_id, action, target_type, target_id,
					before_data ->> 'status' before_status, after_data ->> 'status' after_status, host(ip_address) ip, request_id
				from audit_event where id = ?
				""", id);
	}

	private long countEvents(String targetId) {
		return jdbc.queryForObject("select count(*) from audit_event where target_id = ?", Long.class, targetId);
	}

	@Test
	void sensitiveActionIsRecordedWithWhoWhereAndBeforeAfter() {
		UUID userId = signInAsPlatformOperator();
		requestFrom("203.0.113.7", "trace-moderacao-1");
		UUID organizerId = UUID.randomUUID();
		UUID moderationId = UUID.randomUUID();
		AuditEntry entry = AuditEntry.of(AuditAction.MODERATION_DECIDED, AuditTargetType.EVENT_MODERATION, moderationId)
				.organizer(organizerId)
				.change(Map.of("status", "PENDING"), Map.of("status", "APPROVED"));

		long id = new TransactionTemplate(transactionManager).execute(status -> auditService.record(entry));

		Map<String, Object> row = event(id);
		assertThat(row.get("actor_id")).isEqualTo(userId);
		assertThat(row.get("actor_name")).isEqualTo("Bruna Operações");
		assertThat(row.get("actor_role")).isEqualTo("PLATFORM_OPERATIONS");
		assertThat(row.get("organizer_id")).isEqualTo(organizerId);
		assertThat(row.get("action")).isEqualTo("MODERATION_DECIDED");
		assertThat(row.get("target_type")).isEqualTo("EVENT_MODERATION");
		assertThat(row.get("target_id")).isEqualTo(moderationId.toString());
		assertThat(row.get("before_status")).isEqualTo("PENDING");
		assertThat(row.get("after_status")).isEqualTo("APPROVED");
		assertThat(row.get("ip")).isEqualTo("203.0.113.7");
		assertThat(row.get("request_id")).isEqualTo("trace-moderacao-1");
	}

	@Test
	void recordOutsideATransactionIsRefused() {
		AuditEntry entry = AuditEntry.of(AuditAction.REFUND_APPROVED, AuditTargetType.REFUND, UUID.randomUUID());

		assertThatThrownBy(() -> auditService.record(entry)).isInstanceOf(IllegalTransactionStateException.class);
	}

	@Test
	void recordDisappearsWhenTheActionFails() {
		String refundId = UUID.randomUUID().toString();
		AuditEntry entry = AuditEntry.of(AuditAction.REFUND_APPROVED, AuditTargetType.REFUND, refundId);

		assertThatThrownBy(() -> new TransactionTemplate(transactionManager).executeWithoutResult(status -> {
			auditService.record(entry);
			throw new IllegalStateException("PSP recusou o estorno");
		})).isInstanceOf(IllegalStateException.class);

		assertThat(countEvents(refundId)).isZero();
	}

	@Test
	void sensitiveReadIsRecordedEvenInsideAReadOnlyTransaction() {
		UUID organizerId = UUID.randomUUID();
		UUID staffId = UUID.randomUUID();
		SecurityContextHolder.getContext().setAuthentication(new StaffAuthentication(
				new StaffPrincipal(staffId, UUID.randomUUID(), organizerId, UUID.randomUUID(), StaffRole.SUPERVISOR, "EVENT", "A")));
		String ticketId = UUID.randomUUID().toString();
		TransactionTemplate readOnly = new TransactionTemplate(transactionManager);
		readOnly.setReadOnly(true);

		long id = readOnly.execute(status -> auditService.recordAccess(AuditEntry.of(AuditAction.DOCUMENT_VIEWED, AuditTargetType.TICKET, ticketId)));

		Map<String, Object> row = event(id);
		assertThat(row.get("actor_id")).isEqualTo(staffId);
		assertThat(row.get("actor_name")).isNull();
		assertThat(row.get("actor_role")).isEqualTo("STAFF_SUPERVISOR");
		assertThat(row.get("organizer_id")).isEqualTo(organizerId);
		assertThat(row.get("before_status")).isNull();
		assertThat(row.get("after_status")).isNull();
	}

	@Test
	void actionWithoutLoginIsAttributedToTheSystem() {
		long id = auditService.recordAccess(AuditEntry.of(AuditAction.PERSONAL_DATA_EXPORTED, AuditTargetType.EXPORT_JOB, UUID.randomUUID()));

		Map<String, Object> row = event(id);
		assertThat(row.get("actor_id")).isNull();
		assertThat(row.get("actor_role")).isNull();
		assertThat(row.get("ip")).isNull();
		assertThat(row.get("request_id")).isNull();
	}

	@Test
	void auditEventsCannotBeChangedOrRemoved() {
		long id = auditService.recordAccess(AuditEntry.of(AuditAction.BANK_ACCOUNT_CHANGED, AuditTargetType.BANK_ACCOUNT, UUID.randomUUID()));

		assertThatThrownBy(() -> jdbc.update("update audit_event set action = 'REFUND_DENIED' where id = ?", id))
				.isInstanceOf(DataAccessException.class).hasMessageContaining("só de inserção");
		assertThatThrownBy(() -> jdbc.update("delete from audit_event where id = ?", id))
				.isInstanceOf(DataAccessException.class).hasMessageContaining("só de inserção");
	}

	@Test
	void everyActionAndTargetTypeIsAcceptedByTheDatabase() {
		Arrays.stream(AuditAction.values()).forEach(action ->
				auditService.recordAccess(AuditEntry.of(action, AuditTargetType.USER, "catalogo-" + action.name())));
		Arrays.stream(AuditTargetType.values()).forEach(target ->
				auditService.recordAccess(AuditEntry.of(AuditAction.DOCUMENT_VIEWED, target, "catalogo-" + target.name())));

		assertThat(jdbc.queryForObject("select count(*) from audit_event where target_id like 'catalogo-%'", Long.class))
				.isEqualTo(AuditAction.values().length + AuditTargetType.values().length);
	}

	@Test
	void actionOutsideTheCatalogIsRejectedByTheDatabase() {
		assertThatThrownBy(() -> jdbc.update("insert into audit_event (action, target_type) values ('APAGAR_TUDO', 'USER')"))
				.isInstanceOf(DataAccessException.class).hasMessageContaining("ck_audit_event_action");
	}

	@Test
	void changeLogIsAttributedToWhoActedAndToTheRequest() {
		UUID actorId = signInAsPlatformOperator();
		requestFrom("198.51.100.20", "trace-change-log-1");
		UUID userId = UUID.randomUUID();

		new TransactionTemplate(transactionManager).executeWithoutResult(status -> jdbc.update(
				"insert into \"user\" (id, external_subject, name, email) values (?, ?, 'Caio Lima', ?)",
				userId, userId.toString(), "caio-" + userId + "@demo.com"));

		Map<String, Object> change = jdbc.queryForMap(
				"select actor_id, actor_name, request_id from audit_change_log where table_name = 'user' and operation = 'INSERT' and row_id = ?",
				userId.toString());
		assertThat(change.get("actor_id")).isEqualTo(actorId);
		assertThat(change.get("actor_name")).isEqualTo("Bruna Operações");
		assertThat(change.get("request_id")).isEqualTo("trace-change-log-1");
	}

}
