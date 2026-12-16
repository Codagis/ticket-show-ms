package br.com.ticketshow.architecture.fixture.violation.commons;

import br.com.ticketshow.architecture.fixture.violation.beta.service.IntruderService;

/**
 * Exemplo para o teste de arquitetura: commons dependendo de um módulo (proibido).
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 16/12/2026
 */
public final class CommonsHelper {

	private CommonsHelper() {
	}

	public static String describe() {
		return new IntruderService().describe();
	}

}
