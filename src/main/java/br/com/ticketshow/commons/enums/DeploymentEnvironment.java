package br.com.ticketshow.commons.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * Ambiente em que a API roda (RNF-29): local (perfil dev), staging (perfil staging) e produção (perfil prod). Só fora de produção as rotas de sandbox podem existir.
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 24/12/2026
 */
@Getter
@RequiredArgsConstructor
public enum DeploymentEnvironment implements DomainEnum {

	LOCAL("Local", "Computador de quem desenvolve, com Docker Compose e dados de demonstração.", true),

	STAGING("Staging", "Homologação com PSP sandbox, e-mail para o Mailpit e dados fictícios.", true),

	PRODUCTION("Produção", "Clientes reais; sem rotas de sandbox.", false);

	private final String label;

	private final String description;

	private final boolean sandboxAllowed;

}
