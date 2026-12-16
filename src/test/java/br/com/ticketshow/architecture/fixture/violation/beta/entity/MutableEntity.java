package br.com.ticketshow.architecture.fixture.violation.beta.entity;

/**
 * Exemplo para o teste de regras de código: entidade com setter (proibido).
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 16/12/2026
 */
public class MutableEntity {

	private String name;

	public void setName(String name) {
		this.name = name;
	}

	public String name() {
		return name;
	}

}
