package br.com.ticketshow.audit.dto;

import java.util.UUID;

/**
 * Linha pronta para gravar em audit_event: a ação já com quem agiu, o organizador, o antes e depois em JSON, o IP e o traceId da requisição.
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 24/12/2026
 */
public record AuditEventRow(UUID actorId, String actorName, String actorRole, UUID organizerId, String action, String targetType,
		String targetId, String beforeData, String afterData, String ipAddress, String requestId) {

}
