package br.com.ticketshow.commons.exception;

import br.com.ticketshow.commons.enums.ErrorCode;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * As guard clauses devolvem o valor quando ele passa e lançam a regra violada, com mensagem em pt-BR, quando não.
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 20/12/2026
 */
class DomainGuardTest {

	@Test
	void validValuesPassThrough() {
		assertThat(DomainGuard.notNull(10, "A quantidade")).isEqualTo(10);
		assertThat(DomainGuard.notBlank("Show", "O nome")).isEqualTo("Show");
		assertThat(DomainGuard.maxLength("curto", 5, "O motivo")).isEqualTo("curto");
		assertThat(DomainGuard.maxLength(null, 5, "O motivo")).isNull();
		DomainGuard.require(true, "nunca lançado");
	}

	@Test
	void violationsCarryCodeAndMessage() {
		assertThatThrownBy(() -> DomainGuard.notNull(null, "A data"))
				.isInstanceOf(DomainRuleViolationException.class)
				.hasMessage("A data é obrigatório.")
				.extracting(failure -> ((DomainRuleViolationException) failure).code())
				.isEqualTo(ErrorCode.REGRA_NEGOCIO);
		assertThatThrownBy(() -> DomainGuard.notBlank("  ", "O nome")).hasMessage("O nome é obrigatório.");
		assertThatThrownBy(() -> DomainGuard.notBlank(null, "O nome")).hasMessage("O nome é obrigatório.");
		assertThatThrownBy(() -> DomainGuard.maxLength("comprido", 5, "O motivo")).hasMessage("O motivo deve ter no máximo 5 caracteres.");
		assertThatThrownBy(() -> DomainGuard.require(false, ErrorCode.KYC_PENDENTE, "Verifique a conta antes de sacar."))
				.extracting(failure -> ((DomainRuleViolationException) failure).code())
				.isEqualTo(ErrorCode.KYC_PENDENTE);
	}

	@Test
	void conflictDefaultsToInvalidState() {
		assertThat(new ResourceConflictException("Evento já publicado.").code()).isEqualTo(ErrorCode.ESTADO_INVALIDO);
		assertThat(new ResourceNotFoundException("Evento").detail()).isEqualTo("Evento não encontrado.");
	}

}
