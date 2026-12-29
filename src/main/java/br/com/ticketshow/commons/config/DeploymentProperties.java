package br.com.ticketshow.commons.config;

import br.com.ticketshow.commons.enums.DeploymentEnvironment;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotNull;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

/**
 * Ambiente da instância (ticket-show.environment): qual é e se as rotas de sandbox estão ligadas. A aplicação não sobe com sandbox ligado em produção.
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 24/12/2026
 */
@Validated
@ConfigurationProperties("ticket-show.environment")
public record DeploymentProperties(@NotNull DeploymentEnvironment name, boolean sandboxEnabled) {

	@AssertTrue(message = "As rotas de sandbox não podem ficar ligadas em produção.")
	public boolean isSandboxAllowed() {
		return !sandboxEnabled || name == null || name.isSandboxAllowed();
	}

}
