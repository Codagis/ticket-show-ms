package br.com.ticketshow.security.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpStatus;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.HttpStatusEntryPoint;

/**
 * Regras de acesso HTTP da API. Por enquanto só a documentação OpenAPI é pública (RNF-04: aberta em dev e staging;
 * em produção as rotas da documentação não existem e respondem 404); todo o resto exige autenticação e responde 401
 * sem ela. A autenticação por JWT do Keycloak e as regras por papel chegam com os RNF-16 e RNF-17.
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 16/12/2026
 */
@Configuration
public class SecurityConfig {

	private static final String[] PUBLIC_DOCUMENTATION = {
			"/v1/openapi.json", "/v1/openapi.json/**", "/v1/docs", "/v1/docs/**", "/swagger-ui/**"};

	@Bean
	public SecurityFilterChain apiSecurityFilterChain(HttpSecurity http) throws Exception {
		return http
				.authorizeHttpRequests(requests -> requests
						.requestMatchers(PUBLIC_DOCUMENTATION).permitAll()
						.requestMatchers("/error").permitAll()
						.anyRequest().authenticated())
				.exceptionHandling(exceptions -> exceptions.authenticationEntryPoint(new HttpStatusEntryPoint(HttpStatus.UNAUTHORIZED)))
				.build();
	}

}
