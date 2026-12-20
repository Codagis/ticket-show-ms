package br.com.ticketshow.identity.enums;

import br.com.ticketshow.commons.enums.DomainEnum;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * Estado da conta (REGRAS §6.1): ativa ou encerrada (pedido de exclusão LGPD).
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 19/12/2026
 */
@Getter
@RequiredArgsConstructor
public enum UserStatus implements DomainEnum {

	ACTIVE("Ativa", "Conta em uso."),

	CLOSED("Encerrada", "Conta encerrada e anonimizada; não entra mais.");

	private final String label;

	private final String description;

}
