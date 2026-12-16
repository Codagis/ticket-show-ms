package br.com.ticketshow.architecture.fixture.clean.alpha.service;

import br.com.ticketshow.architecture.fixture.clean.alpha.repository.AlphaRecords;
import br.com.ticketshow.architecture.fixture.clean.commons.CommonsHelper;

/**
 * Exemplo para o teste de arquitetura: service público do módulo alpha, que usa o próprio repository.
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 16/12/2026
 */
public class AlphaService {

	private final AlphaRecords records = new AlphaRecords();

	public String describe() {
		return CommonsHelper.trim(records.find());
	}

}
