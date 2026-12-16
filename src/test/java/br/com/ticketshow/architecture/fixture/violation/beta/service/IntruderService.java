package br.com.ticketshow.architecture.fixture.violation.beta.service;

import br.com.ticketshow.architecture.fixture.violation.alpha.repository.AlphaRecords;

/**
 * Exemplo para o teste de arquitetura: módulo beta usando o repository de alpha (proibido).
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 16/12/2026
 */
public class IntruderService {

	private final AlphaRecords records = new AlphaRecords();

	public String describe() {
		return records.find();
	}

}
