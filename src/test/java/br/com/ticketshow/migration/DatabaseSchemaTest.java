package br.com.ticketshow.migration;

import br.com.ticketshow.support.PostgresTestSupport;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.jdbc.core.JdbcTemplate;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * Valida o esquema criado pelas migrations Flyway num PostgreSQL real: todas as migrations aplicadas, a
 * auditoria ligada às tabelas de negócio e as regras que o banco garante sozinho (lugar único, total do
 * pedido, livro-razão só de inserção).
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 16/12/2026
 */
@SpringBootTest
class DatabaseSchemaTest extends PostgresTestSupport {

	private static final Set<String> TABLES_WITHOUT_CHANGE_AUDIT = Set.of(
			"audit_change_log", "audit_event", "flyway_schema_history", "shedlock", "seat_hold",
			"idempotency_record", "checkin_scan", "event_showcase", "event_daily_stat", "platform_daily_stat",
			"scheduled_job_run");

	@Autowired
	private JdbcTemplate jdbc;

	@Test
	void everyMigrationIsAppliedSuccessfully() throws IOException {
		Integer failed = jdbc.queryForObject("select count(*) from flyway_schema_history where not success", Integer.class);
		Integer applied = jdbc.queryForObject("select count(*) from flyway_schema_history where version is not null", Integer.class);

		int migrationFiles = MigrationConventionTest.versionsOf(MigrationConventionTest.fileNames(Path.of("src/main/resources/db/migration"))).size();
		assertThat(failed).isZero();
		assertThat(applied).isEqualTo(migrationFiles);
	}

	@Test
	void everyBusinessTableIsAttachedToTheChangeAudit() {
		List<String> tables = jdbc.queryForList("""
				select c.relname
				from pg_class c
				join pg_namespace n on n.oid = c.relnamespace
				where n.nspname = current_schema() and c.relkind = 'r'
				""", String.class);
		List<String> audited = jdbc.queryForList("""
				select distinct c.relname
				from pg_trigger t
				join pg_class c on c.oid = t.tgrelid
				where t.tgname = 'trg_audit_change'
				""", String.class);

		assertThat(tables).hasSizeGreaterThan(40);
		assertThat(audited).doesNotContainAnyElementsOf(TABLES_WITHOUT_CHANGE_AUDIT);
		assertThat(audited).containsExactlyInAnyOrderElementsOf(
				tables.stream().filter(table -> !TABLES_WITHOUT_CHANGE_AUDIT.contains(table)).toList());
	}

	@Test
	void insertingARowIsRecordedInTheChangeAuditLog() {
		UUID userId = insertUser();

		Integer entries = jdbc.queryForObject(
				"select count(*) from audit_change_log where table_name = 'user' and operation = 'INSERT' and row_id = ?",
				Integer.class, userId.toString());

		assertThat(entries).isEqualTo(1);
	}

	@Test
	void theSameSeatCannotBeSoldTwiceInTheSameEvent() {
		Purchase purchase = insertPurchase();
		insertTicket(purchase, "plateia:C10");

		assertThatThrownBy(() -> insertTicket(purchase, "plateia:C10")).isInstanceOf(DuplicateKeyException.class);
	}

	@Test
	void aCancelledTicketReleasesItsSeat() {
		Purchase purchase = insertPurchase();
		UUID ticketId = insertTicket(purchase, "plateia:C11");
		jdbc.update("update ticket set status = 'CANCELLED' where id = ?", ticketId);

		insertTicket(purchase, "plateia:C11");

		Integer valid = jdbc.queryForObject(
				"select count(*) from ticket where event_id = ? and seat_key = 'plateia:C11' and status = 'VALID'",
				Integer.class, purchase.eventId());
		assertThat(valid).isEqualTo(1);
	}

	@Test
	void anOrderWhoseTotalDoesNotAddUpIsRejected() {
		Purchase purchase = insertPurchase();

		assertThatThrownBy(() -> insertOrder(purchase.eventId(), purchase.organizerId(), 30000, 3000, 2700, 30000))
				.isInstanceOf(DataIntegrityViolationException.class)
				.hasMessageContaining("ck_customer_order_amounts");
	}

	@Test
	void aSoldQuantityAboveTheTicketTypeQuantityIsRejected() {
		Purchase purchase = insertPurchase();

		assertThatThrownBy(() -> jdbc.update("update ticket_type set sold_quantity = quantity + 1 where id = ?", purchase.ticketTypeId()))
				.isInstanceOf(DataIntegrityViolationException.class)
				.hasMessageContaining("ck_ticket_type_quantity");
	}

	@Test
	void theLedgerIsAppendOnly() {
		Purchase purchase = insertPurchase();
		UUID entryId = UUID.randomUUID();
		jdbc.update("""
				insert into ledger_entry (id, organizer_id, event_id, order_id, type, amount_cents, source_reference)
				values (?, ?, ?, ?, 'SALE', 27000, ?)
				""", entryId, purchase.organizerId(), purchase.eventId(), purchase.orderId(), "order:" + purchase.orderId());

		assertThatThrownBy(() -> jdbc.update("update ledger_entry set amount_cents = 1 where id = ?", entryId))
				.isInstanceOf(DataIntegrityViolationException.class)
				.hasMessageContaining("ledger_entry é só de inserção");
	}

	@Test
	void theSameFinancialFactCannotBePostedTwice() {
		Purchase purchase = insertPurchase();
		String insertSale = """
				insert into ledger_entry (id, organizer_id, event_id, order_id, type, amount_cents, source_reference)
				values (?, ?, ?, ?, 'SALE', 27000, ?)
				""";
		jdbc.update(insertSale, UUID.randomUUID(), purchase.organizerId(), purchase.eventId(), purchase.orderId(), "order:" + purchase.orderId());

		assertThatThrownBy(() -> jdbc.update(insertSale, UUID.randomUUID(), purchase.organizerId(), purchase.eventId(), purchase.orderId(), "order:" + purchase.orderId()))
				.isInstanceOf(DuplicateKeyException.class);
	}

	@Test
	void anEventAcceptsOnlyOneOpenModerationItem() {
		Purchase purchase = insertPurchase();
		String openItem = "insert into event_moderation (id, event_id, type) values (?, ?, 'NEW')";
		jdbc.update(openItem, UUID.randomUUID(), purchase.eventId());

		assertThatThrownBy(() -> jdbc.update(openItem, UUID.randomUUID(), purchase.eventId()))
				.isInstanceOf(DuplicateKeyException.class);
	}

	@Test
	void theShowcaseSearchIgnoresAccents() {
		Purchase purchase = insertPurchase();
		jdbc.update("""
				insert into event_showcase (event_id, title, slug, starts_at, online, city, organizer_name, visible_until)
				values (?, 'Festival de Jazz ao Ar Livre', 'festival-de-jazz', now() + interval '10 days', false, 'São Paulo',
					'Produtora Exemplo', now() + interval '11 days')
				""", purchase.eventId());

		Integer found = jdbc.queryForObject("""
				select count(*) from event_showcase
				where event_id = ? and search_vector @@ websearch_to_tsquery('portuguese', immutable_unaccent('sao paulo jazz'))
				""", Integer.class, purchase.eventId());

		assertThat(found).isEqualTo(1);
	}

	private Purchase insertPurchase() {
		UUID ownerId = insertUser();
		UUID organizerId = UUID.randomUUID();
		jdbc.update("""
				insert into organizer (id, owner_user_id, public_name, document_type, document_number)
				values (?, ?, 'Produtora Exemplo', 'CNPJ', ?)
				""", organizerId, ownerId, randomDigits(14));
		UUID eventId = UUID.randomUUID();
		jdbc.update("""
				insert into event (id, organizer_id, title, slug, status, checkin_code, starts_at)
				values (?, ?, 'Workshop de Produção Musical', 'workshop-de-producao-musical', 'PUBLISHED', ?, now() + interval '10 days')
				""", eventId, organizerId, "WP-" + randomDigits(4));
		UUID ticketTypeId = UUID.randomUUID();
		jdbc.update("""
				insert into ticket_type (id, event_id, name, sector_key, price_cents, quantity, position)
				values (?, ?, 'Plateia', 'plateia', 12000, 100, 1)
				""", ticketTypeId, eventId);
		UUID orderId = insertOrder(eventId, organizerId, 30000, 3000, 2700, 29700);
		return new Purchase(organizerId, eventId, ticketTypeId, orderId);
	}

	private UUID insertOrder(UUID eventId, UUID organizerId, long subtotal, long discount, long fee, long total) {
		UUID orderId = UUID.randomUUID();
		jdbc.update("""
				insert into customer_order (id, code, access_key_hash, event_id, organizer_id, buyer_name, buyer_email, buyer_cpf,
					status, payment_method, installments, subtotal_cents, discount_cents, service_fee_cents,
					total_cents, service_fee_rate, service_fee_payer, refund_policy, refund_days, refund_policy_text, paid_at)
				values (?, ?, ?, ?, ?, 'Ana Souza', 'ana@demo.com', '52998224725', 'PAID', 'CREDIT_CARD', 3, ?, ?, ?, ?,
					10.00, 'BUYER', 'DAYS', 7, 'Reembolso até 7 dias após a compra.', now())
				""", orderId, randomOrderCode(), "a".repeat(64), eventId, organizerId, subtotal, discount, fee, total);
		return orderId;
	}

	private UUID insertTicket(Purchase purchase, String seatKey) {
		UUID ticketId = UUID.randomUUID();
		jdbc.update("""
				insert into ticket (id, order_id, event_id, ticket_type_id, code, modality, price_cents, seat_key, holder_name)
				values (?, ?, ?, ?, ?, 'FULL', 12000, ?, 'Ana Souza')
				""", ticketId, purchase.orderId(), purchase.eventId(), purchase.ticketTypeId(), randomOrderCode() + "-001", seatKey);
		return ticketId;
	}

	private UUID insertUser() {
		UUID userId = UUID.randomUUID();
		jdbc.update("""
				insert into "user" (id, external_subject, name, email) values (?, ?, 'Ana Souza', ?)
				""", userId, userId.toString(), "ana-" + userId + "@demo.com");
		return userId;
	}

	private static String randomOrderCode() {
		return randomDigits(4) + "-" + randomDigits(2);
	}

	private static String randomDigits(int length) {
		StringBuilder digits = new StringBuilder();
		ThreadLocalRandom random = ThreadLocalRandom.current();
		for (int position = 0; position < length; position++) {
			digits.append(random.nextInt(10));
		}
		return digits.toString();
	}

	/**
	 * Identificadores de uma compra de exemplo montada para os testes do esquema.
	 *
	 * @author kauaferr0412
	 * @version 1.0.0
	 * @since 16/12/2026
	 */
	private record Purchase(UUID organizerId, UUID eventId, UUID ticketTypeId, UUID orderId) {
	}

}
