package br.com.ticketshow.audit.dto;

import br.com.ticketshow.audit.enums.AuditAction;
import br.com.ticketshow.audit.enums.AuditTargetType;
import br.com.ticketshow.commons.exception.DomainGuard;

import java.util.Objects;
import java.util.UUID;

/**
 * O que o service conta à auditoria: a ação, o alvo (tipo e id da linha), o organizador dono do dado e o estado antes e depois (qualquer objeto, gravado como JSON; vazio na leitura de dado sensível). Quem agiu, IP e requisição a auditoria descobre sozinha.
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 24/12/2026
 */
public record AuditEntry(AuditAction action, AuditTargetType targetType, String targetId, UUID organizerId, Object before, Object after) {

	private static final int TARGET_ID_MAX_LENGTH = 64;

	public AuditEntry {
		DomainGuard.notNull(action, "action");
		DomainGuard.notNull(targetType, "targetType");
		DomainGuard.maxLength(targetId, TARGET_ID_MAX_LENGTH, "targetId");
	}

	public static AuditEntry of(AuditAction action, AuditTargetType targetType, Object targetId) {
		return new AuditEntry(action, targetType, Objects.toString(targetId, null), null, null, null);
	}

	public AuditEntry organizer(UUID owner) {
		return new AuditEntry(action, targetType, targetId, owner, before, after);
	}

	public AuditEntry change(Object previous, Object current) {
		return new AuditEntry(action, targetType, targetId, organizerId, previous, current);
	}

}
