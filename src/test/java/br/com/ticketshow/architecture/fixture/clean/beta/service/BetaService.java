package br.com.ticketshow.architecture.fixture.clean.beta.service;

import br.com.ticketshow.architecture.fixture.clean.alpha.service.AlphaService;

/**
 * Exemplo para o teste de arquitetura: módulo beta usando o service público de alpha (permitido).
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 16/12/2026
 */
public class BetaService {

	private final AlphaService alpha = new AlphaService();

	public String describe() {
		return alpha.describe();
	}

}
