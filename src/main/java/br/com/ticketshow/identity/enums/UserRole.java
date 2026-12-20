package br.com.ticketshow.identity.enums;

import br.com.ticketshow.commons.enums.DomainEnum;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * Papéis de plataforma guardados em user_role, a fonte de verdade dos papéis (o token não decide). Os PLATFORM_* são a equipe da plataforma (subdivisão: P18).
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 19/12/2026
 */
@Getter
@RequiredArgsConstructor
public enum UserRole implements DomainEnum {

	PARTICIPANT("Participante", "Compra ingressos e vê os próprios pedidos."),

	ORGANIZER("Organizador", "Trabalha numa conta de organizador."),

	PLATFORM_SUPER_ADMIN("Admin da plataforma", "Equipe da plataforma com acesso total."),

	PLATFORM_OPERATIONS("Operações", "Equipe da plataforma: moderação e suporte."),

	PLATFORM_FINANCE("Financeiro da plataforma", "Equipe da plataforma: repasses e conciliação."),

	PLATFORM_COMMERCIAL("Comercial", "Equipe da plataforma: relacionamento com organizadores.");

	private final String label;

	private final String description;

}
