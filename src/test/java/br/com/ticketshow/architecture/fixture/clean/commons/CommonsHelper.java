package br.com.ticketshow.architecture.fixture.clean.commons;

/**
 * Exemplo para o teste de arquitetura: commons sem dependência de módulos.
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 16/12/2026
 */
public final class CommonsHelper {

	private CommonsHelper() {
	}

	public static String trim(String value) {
		return value.trim();
	}

}
