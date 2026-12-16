package br.com.ticketshow.architecture.fixture.violation.beta.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;

/**
 * Exemplo para o teste de regras de código: injeção por campo (proibida).
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 16/12/2026
 */
public class FieldInjectedService {

	@Autowired
	private Environment environment;

	public String profile() {
		return environment.getActiveProfiles()[0];
	}

}
