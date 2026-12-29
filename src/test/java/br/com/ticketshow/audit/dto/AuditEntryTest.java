package br.com.ticketshow.audit.dto;

import br.com.ticketshow.audit.enums.AuditAction;
import br.com.ticketshow.audit.enums.AuditTargetType;
import br.com.ticketshow.commons.exception.DomainRuleViolationException;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * Entrada de auditoria: ação e tipo de alvo obrigatórios, id do alvo com até 64 caracteres e sem id quando não há alvo.
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 24/12/2026
 */
class AuditEntryTest {

	@Test
	void actionAndTargetTypeAreRequired() {
		assertThatThrownBy(() -> AuditEntry.of(null, AuditTargetType.USER, "1")).isInstanceOf(DomainRuleViolationException.class);
		assertThatThrownBy(() -> AuditEntry.of(AuditAction.BUYER_BLOCKED, null, "1")).isInstanceOf(DomainRuleViolationException.class);
	}

	@Test
	void targetIdIsLimitedToTheColumnSize() {
		assertThatThrownBy(() -> AuditEntry.of(AuditAction.BUYER_BLOCKED, AuditTargetType.BLOCKED_BUYER, "x".repeat(65)))
				.isInstanceOf(DomainRuleViolationException.class);
		assertThat(AuditEntry.of(AuditAction.PERSONAL_DATA_EXPORTED, AuditTargetType.EVENT, null).targetId()).isNull();
	}

}
