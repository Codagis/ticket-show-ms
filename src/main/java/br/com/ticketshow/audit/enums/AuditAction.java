package br.com.ticketshow.audit.enums;

import br.com.ticketshow.commons.enums.DomainEnum;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * Ações sensíveis registradas em audit_event (REGRAS §5.6). O nome da constante é o valor gravado em action; constante nova entra também no ck_audit_event_action por migration.
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 24/12/2026
 */
@Getter
@RequiredArgsConstructor
public enum AuditAction implements DomainEnum {

	MODERATION_DECIDED("Moderação decidida", "Evento aprovado, recusado ou devolvido para ajustes."),

	ORGANIZER_VERIFICATION_DECIDED("Verificação de organizador", "Organizador verificado ou recusado (KYC)."),

	ORGANIZER_DOCUMENT_REVIEWED("Documento analisado", "Documento de verificação do organizador aceito ou recusado."),

	VENUE_MAP_REVIEWED("Mapa analisado", "Pedido de mapa de lugares aprovado ou recusado."),

	REFUND_APPROVED("Reembolso aprovado", "Reembolso de pedido ou ingresso aprovado."),

	REFUND_DENIED("Reembolso recusado", "Pedido de reembolso recusado."),

	CHARGEBACK_UPDATED("Chargeback", "Contestação aberta, respondida ou encerrada."),

	BUYER_BLOCKED("Comprador bloqueado", "Comprador impedido de comprar."),

	BUYER_UNBLOCKED("Comprador desbloqueado", "Bloqueio de comprador retirado."),

	TICKET_HOLDER_CHANGED("Troca de titular", "Ingresso transferido para outra pessoa."),

	BANK_ACCOUNT_CHANGED("Conta bancária alterada", "Conta de repasse do organizador cadastrada ou trocada."),

	PAYOUT_REQUESTED("Saque solicitado", "Saque do saldo do organizador."),

	TEAM_ROLE_CHANGED("Papel na equipe", "Membro da equipe convidado, com papel trocado ou removido."),

	PLATFORM_ROLE_CHANGED("Papel na plataforma", "Papel de plataforma de um usuário concedido ou retirado."),

	CHECKIN_STAFF_CHANGED("Staff de portaria", "Staff de portaria criado, alterado ou revogado."),

	PERSONAL_DATA_EXPORTED("Exportação de dados pessoais", "Exportação com dados pessoais (participantes, leads, CPF completo)."),

	DOCUMENT_VIEWED("Documento visualizado", "Leitura de documento sensível (KYC, comprovante de meia).");

	private final String label;

	private final String description;

}
