package br.com.ticketshow.commons.exception;

/**
 * Recurso que não existe ou que pertence a outro dono (outro organizador, outro comprador). Vira 404 RECURSO_NAO_ENCONTRADO, sem dizer qual dos dois casos é (REGRAS §5.3).
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 19/12/2026
 */
public class ResourceNotFoundException extends RuntimeException {

	private static final long serialVersionUID = 1L;

	public ResourceNotFoundException(String resource) {
		super(resource + " não encontrado.");
	}

}
