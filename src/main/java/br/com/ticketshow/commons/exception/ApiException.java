package br.com.ticketshow.commons.exception;

import br.com.ticketshow.commons.enums.ErrorCode;

/**
 * Base das exceções da aplicação que viram ApiProblem: o código do catálogo dá o status HTTP e a mensagem vai para o usuário, por isso nunca leva dado sigiloso.
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 20/12/2026
 */
public abstract class ApiException extends RuntimeException implements CodedFailure {

	private static final long serialVersionUID = 1L;

	private final ErrorCode code;

	protected ApiException(ErrorCode code, String message) {
		super(message);
		this.code = code;
	}

	@Override
	public ErrorCode code() {
		return code;
	}

	@Override
	public String detail() {
		return getMessage();
	}

}
