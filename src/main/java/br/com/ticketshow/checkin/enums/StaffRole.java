package br.com.ticketshow.checkin.enums;

import br.com.ticketshow.commons.enums.DomainEnum;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * Papel do staff de portaria (REGRAS §6.17).
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 19/12/2026
 */
@Getter
@RequiredArgsConstructor
public enum StaffRole implements DomainEnum {

	GATE("Portaria", "Lê ingressos no portão."),

	SUPERVISOR("Supervisor", "Lê ingressos e resolve exceções.");

	private final String label;

	private final String description;

}
