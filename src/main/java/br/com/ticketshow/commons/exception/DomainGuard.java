package br.com.ticketshow.commons.exception;

import br.com.ticketshow.commons.enums.ErrorCode;

/**
 * Guard clauses do domínio (NORMAS §4): conferem a pré-condição e lançam DomainRuleViolationException com a mensagem em pt-BR. O nome do campo vem com o artigo ("O motivo", "A data").
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 20/12/2026
 */
public final class DomainGuard {

	private DomainGuard() {
	}

	public static void require(boolean condition, String message) {
		require(condition, ErrorCode.REGRA_NEGOCIO, message);
	}

	public static void require(boolean condition, ErrorCode code, String message) {
		if (!condition) {
			throw new DomainRuleViolationException(code, message);
		}
	}

	public static <T> T notNull(T value, String field) {
		require(value != null, field + " é obrigatório.");
		return value;
	}

	public static String notBlank(String value, String field) {
		require(value != null && !value.isBlank(), field + " é obrigatório.");
		return value;
	}

	public static String maxLength(String value, int max, String field) {
		require(value == null || value.length() <= max, field + " deve ter no máximo " + max + " caracteres.");
		return value;
	}

}
