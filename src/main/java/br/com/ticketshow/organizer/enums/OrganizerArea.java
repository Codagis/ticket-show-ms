package br.com.ticketshow.organizer.enums;

import br.com.ticketshow.commons.enums.DomainEnum;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.Arrays;
import java.util.Optional;

/**
 * Áreas do painel do organizador (REGRAS §3.1). O código é o nome usado em {@code @acesso.area('financeiro')} e no front.
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 19/12/2026
 */
@Getter
@RequiredArgsConstructor
public enum OrganizerArea implements DomainEnum {

	DASHBOARD("dashboard", "Dashboard", "Resumo de vendas e eventos."),

	EVENTS("eventos", "Eventos", "Criar, editar, enviar e pausar eventos."),

	VENUES("locais", "Locais", "Enviar planta e montar o mapa."),

	PARTICIPANTS("participantes", "Participantes", "Lista, edição de titulares e comunicados."),

	COUPONS("cupons", "Cupons", "Criar e gerenciar cupons."),

	CHECKIN("checkin", "Check-in", "Check-in e equipe de portaria."),

	FINANCE("financeiro", "Financeiro", "Saldo, saque e conta bancária."),

	SETTINGS("configuracoes", "Configurações", "Dados da produtora, verificação e equipe.");

	private final String code;

	private final String label;

	private final String description;

	public static Optional<OrganizerArea> fromCode(String code) {
		return Arrays.stream(values()).filter(area -> area.code.equals(code)).findFirst();
	}

}
