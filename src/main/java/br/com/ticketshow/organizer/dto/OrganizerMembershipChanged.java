package br.com.ticketshow.organizer.dto;

import java.util.UUID;

/**
 * Evento publicado quando muda o vínculo de um usuário com um organizador (convite aceito, papel trocado, membro removido, dono trocado), para quem guarda o acesso em cache recarregar.
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 19/12/2026
 */
public record OrganizerMembershipChanged(UUID userId) {

}
