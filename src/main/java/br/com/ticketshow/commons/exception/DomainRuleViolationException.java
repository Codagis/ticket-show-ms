package br.com.ticketshow.commons.exception;

import br.com.ticketshow.commons.enums.ErrorCode;

/**
 * Regra de negócio violada: o pedido é bem formado, mas a ação não é possível. Sem código próprio vira 422 REGRA_NEGOCIO; com código do catálogo (CUPOM_EXPIRADO, KYC_PENDENTE...), usa o status dele.
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 20/12/2026
 */
public class DomainRuleViolationException extends ApiException {

	private static final long serialVersionUID = 1L;

	public DomainRuleViolationException(String message) {
		this(ErrorCode.REGRA_NEGOCIO, message);
	}

	public DomainRuleViolationException(ErrorCode code, String message) {
		super(code, message);
	}

}
