package br.com.ticketshow.audit.enums;

import br.com.ticketshow.commons.enums.DomainEnum;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * Tipo do alvo de uma ação auditada, com o nome da tabela em maiúsculas; o id do alvo é o id da linha. Constante nova entra também no ck_audit_event_target_type por migration.
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 24/12/2026
 */
@Getter
@RequiredArgsConstructor
public enum AuditTargetType implements DomainEnum {

	EVENT_MODERATION("Moderação", "Item de moderação de um evento."),

	ORGANIZER("Organizador", "Conta de organizador."),

	ORGANIZER_DOCUMENT("Documento do organizador", "Documento de verificação (KYC)."),

	VENUE_MAP_REQUEST("Pedido de mapa", "Pedido de mapa de lugares de um local."),

	REFUND("Reembolso", "Reembolso de pedido ou ingresso."),

	CHARGEBACK("Chargeback", "Contestação de pagamento."),

	BLOCKED_BUYER("Comprador bloqueado", "Bloqueio de comprador."),

	TICKET("Ingresso", "Ingresso emitido."),

	BANK_ACCOUNT("Conta bancária", "Conta de repasse do organizador."),

	PAYOUT("Saque", "Saque do saldo do organizador."),

	ORGANIZER_MEMBER("Membro da equipe", "Vínculo de um usuário com um organizador."),

	USER("Usuário", "Conta de usuário."),

	CHECKIN_STAFF("Staff de portaria", "Pessoa de portaria de um evento ou organizador."),

	EVENT("Evento", "Evento, por exemplo na exportação de participantes."),

	EXPORT_JOB("Exportação", "Exportação feita em segundo plano."),

	DATA_SUBJECT_REQUEST("Pedido do titular", "Pedido LGPD de exportação ou exclusão de dados."),

	STORED_FILE("Arquivo", "Arquivo guardado no storage privado.");

	private final String label;

	private final String description;

}
