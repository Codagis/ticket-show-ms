package br.com.ticketshow.commons.exception;

import br.com.ticketshow.commons.enums.ErrorCode;

/**
 * Falha que já sabe o código do catálogo e a mensagem em pt-BR que o usuário deve ver. O tratamento global de erros usa os dois tal como vêm.
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 20/12/2026
 */
public interface CodedFailure {

	ErrorCode code();

	String detail();

}
