package br.com.ticketshow.security.config;

import br.com.ticketshow.checkin.service.StaffAccessService;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.oauth2.core.DelegatingOAuth2TokenValidator;
import org.springframework.security.oauth2.core.OAuth2TokenValidator;
import org.springframework.security.oauth2.jose.jws.SignatureAlgorithm;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.jwt.JwtClaimNames;
import org.springframework.security.oauth2.jwt.JwtClaimValidator;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.JwtValidators;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.access.intercept.AuthorizationFilter;

import java.util.List;

/**
 * Regras de acesso HTTP da API (RNF-17). Três cadeias: /actuator/** (RNF-32) tem o health público, só com o status, para o health check do deploy e a status page, e as métricas só com o token do coletor (MetricsTokenFilter); /v1/checkin/** só aceita o token do aparelho do staff; o resto aceita o token de acesso RS256 do realm ticket-show, validando assinatura, iss, aud (ticket-show-ms), azp (clientes do realm), typ Bearer, sub e validade. Papéis vêm do banco (UserAuthenticationConverter); regras por área com @PreAuthorize("@acesso.area('...')"). A documentação OpenAPI é pública onde existe (RNF-04). Stateless, sem sessão nem CSRF.
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 19/12/2026
 */
@Configuration
@EnableMethodSecurity
@EnableConfigurationProperties({SecurityProperties.class, MetricsProperties.class})
public class SecurityConfig {

	private static final String[] PUBLIC_DOCUMENTATION = {
			"/v1/openapi.json", "/v1/openapi.json/**", "/v1/docs", "/v1/docs/**", "/swagger-ui/**"};

	@Bean
	@Order(0)
	public SecurityFilterChain actuatorSecurityFilterChain(HttpSecurity http, MetricsProperties metrics,
			ProblemResponses problems) throws Exception {
		return stateless(http)
				.securityMatcher("/actuator/**")
				.addFilterBefore(new MetricsTokenFilter(metrics), AuthorizationFilter.class)
				.authorizeHttpRequests(requests -> requests
						.requestMatchers("/actuator/health", "/actuator/health/liveness", "/actuator/health/readiness").permitAll()
						.requestMatchers("/actuator/prometheus").hasRole(MetricsTokenFilter.ROLE)
						.anyRequest().denyAll())
				.exceptionHandling(exceptions -> exceptions.authenticationEntryPoint(problems).accessDeniedHandler(problems))
				.build();
	}

	@Bean
	@Order(1)
	public SecurityFilterChain staffSecurityFilterChain(HttpSecurity http, StaffAccessService staffAccessService,
			ProblemResponses problems) throws Exception {
		return stateless(http)
				.securityMatcher("/v1/checkin/**")
				.addFilterBefore(new StaffTokenFilter(staffAccessService, problems), AuthorizationFilter.class)
				.authorizeHttpRequests(requests -> requests.anyRequest().hasRole("STAFF"))
				.exceptionHandling(exceptions -> exceptions.authenticationEntryPoint(problems).accessDeniedHandler(problems))
				.build();
	}

	@Bean
	@Order(2)
	public SecurityFilterChain apiSecurityFilterChain(HttpSecurity http, JwtDecoder jwtDecoder,
			UserAuthenticationConverter converter, ProblemResponses problems) throws Exception {
		return stateless(http)
				.authorizeHttpRequests(requests -> requests
						.requestMatchers(PUBLIC_DOCUMENTATION).permitAll()
						.requestMatchers("/error").permitAll()
						.anyRequest().authenticated())
				.oauth2ResourceServer(server -> server
						.jwt(jwt -> jwt.decoder(jwtDecoder).jwtAuthenticationConverter(converter))
						.authenticationEntryPoint(problems)
						.accessDeniedHandler(problems))
				.exceptionHandling(exceptions -> exceptions.authenticationEntryPoint(problems).accessDeniedHandler(problems))
				.build();
	}

	@Bean
	public JwtDecoder jwtDecoder(SecurityProperties properties) {
		NimbusJwtDecoder decoder = NimbusJwtDecoder.withJwkSetUri(properties.jwkSetUri())
				.jwsAlgorithm(SignatureAlgorithm.RS256)
				.build();
		decoder.setJwtValidator(tokenValidator(properties));
		return decoder;
	}

	public static OAuth2TokenValidator<Jwt> tokenValidator(SecurityProperties properties) {
		List<OAuth2TokenValidator<Jwt>> validators = List.of(
				JwtValidators.createDefaultWithIssuer(properties.issuer()),
				new JwtClaimValidator<List<String>>(JwtClaimNames.AUD, audience -> audience != null && audience.contains(properties.audience())),
				new JwtClaimValidator<String>("azp", client -> client != null && properties.authorizedClients().contains(client)),
				new JwtClaimValidator<String>("typ", "Bearer"::equals),
				new JwtClaimValidator<String>(JwtClaimNames.SUB, subject -> subject != null && !subject.isBlank()));
		return new DelegatingOAuth2TokenValidator<>(validators);
	}

	private static HttpSecurity stateless(HttpSecurity http) throws Exception {
		return http
				.csrf(AbstractHttpConfigurer::disable)
				.httpBasic(AbstractHttpConfigurer::disable)
				.formLogin(AbstractHttpConfigurer::disable)
				.sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS));
	}

}
