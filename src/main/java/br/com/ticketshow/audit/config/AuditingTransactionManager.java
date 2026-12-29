package br.com.ticketshow.audit.config;

import br.com.ticketshow.audit.vo.AuditActor;
import br.com.ticketshow.commons.vo.TraceId;
import jakarta.persistence.EntityManagerFactory;
import org.hibernate.Session;
import org.slf4j.MDC;
import org.springframework.orm.jpa.EntityManagerHolder;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.transaction.TransactionDefinition;
import org.springframework.transaction.support.TransactionSynchronizationManager;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Objects;

/**
 * Gerenciador de transações JPA que, no início de cada transação, passa ao banco quem está agindo e o traceId da requisição (app.actor_id, app.actor_name e app.request_id, locais à transação). Os gatilhos de audit_change_log usam esses valores para atribuir cada INSERT, UPDATE e DELETE (NORMAS §13).
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 24/12/2026
 */
public class AuditingTransactionManager extends JpaTransactionManager {

	private static final long serialVersionUID = 1L;

	private static final String BIND_AUDIT_CONTEXT = "select set_config('app.actor_id', ?, true), set_config('app.actor_name', ?, true), set_config('app.request_id', ?, true)";

	public AuditingTransactionManager(EntityManagerFactory entityManagerFactory) {
		super(entityManagerFactory);
	}

	@Override
	protected void doBegin(Object transaction, TransactionDefinition definition) {
		super.doBegin(transaction, definition);
		EntityManagerHolder holder = (EntityManagerHolder) TransactionSynchronizationManager.getResource(obtainEntityManagerFactory());
		holder.getEntityManager().unwrap(Session.class).doWork(AuditingTransactionManager::bindAuditContext);
	}

	private static void bindAuditContext(Connection connection) throws SQLException {
		AuditActor actor = AuditActor.current();
		try (PreparedStatement statement = connection.prepareStatement(BIND_AUDIT_CONTEXT)) {
			statement.setString(1, actor.idText());
			statement.setString(2, actor.nameText());
			statement.setString(3, Objects.requireNonNullElse(MDC.get(TraceId.MDC_KEY), ""));
			statement.execute();
		}
	}

}
