package br.com.ticketshow.identity.dto;

import br.com.ticketshow.identity.enums.UserRole;
import br.com.ticketshow.identity.enums.UserStatus;
import lombok.Data;

import java.util.List;
import java.util.UUID;

/**
 * O que a segurança precisa saber de uma conta a cada requisição: id, estado e papéis.
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 19/12/2026
 */
@Data
public class UserAccessDto {

	private UUID id;

	private UserStatus status;

	private List<UserRole> roles;

}
