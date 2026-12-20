package br.com.ticketshow.security.config;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

import java.time.Duration;
import java.util.List;

/**
 * Configuração do resource server (ticket-show.security): emissor e chaves do realm ticket-show, audiência da API, clientes do Keycloak aceitos e o tempo do cache de acesso ao organizador.
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 19/12/2026
 */
@Validated
@ConfigurationProperties("ticket-show.security")
public record SecurityProperties(
		@NotBlank String issuer,
		@NotBlank String jwkSetUri,
		@NotBlank String audience,
		@NotEmpty List<String> authorizedClients,
		@NotNull Duration accessCacheTtl) {

}
