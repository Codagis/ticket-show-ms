package br.com.ticketshow.security.vo;

import br.com.ticketshow.checkin.enums.StaffRole;

import java.util.UUID;

/**
 * Staff de portaria autenticado pelo token do aparelho: o que ele pode ler (evento ou todos os eventos do organizador) e em que portão.
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 19/12/2026
 */
public record StaffPrincipal(UUID staffId, UUID tokenId, UUID organizerId, UUID eventId, StaffRole role, String scope, String gate) {

}
