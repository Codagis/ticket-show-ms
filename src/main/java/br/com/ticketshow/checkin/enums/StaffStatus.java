package br.com.ticketshow.checkin.enums;

import br.com.ticketshow.commons.enums.DomainEnum;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * Estado do membro do staff de portaria (REGRAS §6.17).
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 19/12/2026
 */
@Getter
@RequiredArgsConstructor
public enum StaffStatus implements DomainEnum {

	INVITED("Convidado", "Recebeu o convite e ainda não entrou."),

	REQUESTED("Aguardando aprovação", "Pediu acesso de um aparelho; o organizador ainda não aprovou."),

	ACTIVE("Ativo", "Pode ler ingressos."),

	PAUSED("Pausado", "O organizador pausou o acesso.");

	private final String label;

	private final String description;

}
