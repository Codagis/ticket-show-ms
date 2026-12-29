package br.com.ticketshow.audit.repository;

import br.com.ticketshow.audit.dto.AuditEventRow;

/**
 * Gravação em audit_event, que é só de inserção: não há método de alteração nem de remoção.
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 24/12/2026
 */
public interface AuditEventCustomRepository {

	long insert(AuditEventRow row);

}
