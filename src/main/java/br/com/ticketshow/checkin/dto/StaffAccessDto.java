package br.com.ticketshow.checkin.dto;

import br.com.ticketshow.checkin.enums.StaffRole;
import br.com.ticketshow.checkin.enums.StaffStatus;
import lombok.Data;

import java.util.UUID;

/**
 * Quem é o staff dono de um token de aparelho válido e o que ele pode ler.
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 19/12/2026
 */
@Data
public class StaffAccessDto {

	private UUID staffId;

	private UUID tokenId;

	private UUID organizerId;

	private UUID eventId;

	private StaffRole role;

	private String scope;

	private String gate;

	private StaffStatus status;

	private boolean approved;

}
