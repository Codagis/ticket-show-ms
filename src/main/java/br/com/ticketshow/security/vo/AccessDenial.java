package br.com.ticketshow.security.vo;

import br.com.ticketshow.commons.enums.ErrorCode;
import org.springframework.security.authorization.AuthorizationDecision;

/**
 * Decisão de acesso negada com o código de erro que o front deve receber (AUTH_SEM_PERMISSAO ou EQUIPE_PAPEL_SEM_ACESSO).
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 19/12/2026
 */
public final class AccessDenial extends AuthorizationDecision {

	private static final long serialVersionUID = 1L;

	private final ErrorCode code;

	private final String detail;

	public AccessDenial(ErrorCode code, String detail) {
		super(false);
		this.code = code;
		this.detail = detail;
	}

	public ErrorCode code() {
		return code;
	}

	public String detail() {
		return detail;
	}

}
