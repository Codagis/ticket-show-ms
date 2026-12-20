package br.com.ticketshow.commons.exception;

import br.com.ticketshow.commons.enums.ErrorCode;

/**
 * Conflito de estado ou de concorrência (409): ação que o estado atual não permite (ESTADO_INVALIDO) ou que outra pessoa acabou de mudar (PEDIDO_LUGAR_OCUPADO, LOTE_MUDOU).
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 20/12/2026
 */
public class ResourceConflictException extends ApiException {

	private static final long serialVersionUID = 1L;

	public ResourceConflictException(String message) {
		this(ErrorCode.ESTADO_INVALIDO, message);
	}

	public ResourceConflictException(ErrorCode code, String message) {
		super(code, message);
	}

}
