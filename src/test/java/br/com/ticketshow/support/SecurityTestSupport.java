package br.com.ticketshow.support;

import br.com.ticketshow.security.config.SecurityConfig;
import br.com.ticketshow.security.config.SecurityProperties;
import com.nimbusds.jose.JOSEException;
import com.nimbusds.jose.JWSAlgorithm;
import com.nimbusds.jose.JWSHeader;
import com.nimbusds.jose.crypto.RSASSASigner;
import com.nimbusds.jwt.JWTClaimsSet;
import com.nimbusds.jwt.SignedJWT;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;
import org.springframework.context.annotation.Primary;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.oauth2.jose.jws.SignatureAlgorithm;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;

import java.nio.charset.StandardCharsets;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.interfaces.RSAPublicKey;
import java.time.Instant;
import java.util.Date;
import java.util.HashMap;
import java.util.HexFormat;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.function.Consumer;

/**
 * Base dos testes de segurança: tokens RS256 assinados de verdade por uma chave do teste e validados com as mesmas
 * regras de produção (SecurityConfig.tokenValidator), mais atalhos para criar contas, organizadores, equipe e staff.
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 19/12/2026
 */
@Import(SecurityTestSupport.TestKeys.class)
public abstract class SecurityTestSupport extends PostgresTestSupport {

	protected static final String ISSUER = "http://localhost:8181/realms/ticket-show";

	private static final KeyPair KEYS = generateKeys();

	private static final KeyPair OTHER_KEYS = generateKeys();

	@Autowired
	protected JdbcTemplate jdbc;

	private static KeyPair generateKeys() {
		try {
			KeyPairGenerator generator = KeyPairGenerator.getInstance("RSA");
			generator.initialize(2048);
			return generator.generateKeyPair();
		}
		catch (NoSuchAlgorithmException e) {
			throw new IllegalStateException(e);
		}
	}

	protected static String bearer(String subject) {
		return bearer(subject, claims -> { });
	}

	protected static String bearer(String subject, Consumer<Map<String, Object>> changes) {
		return "Bearer " + token(subject, changes, KEYS);
	}

	protected static String bearerSignedByAnotherKey(String subject) {
		return "Bearer " + token(subject, claims -> { }, OTHER_KEYS);
	}

	private static String token(String subject, Consumer<Map<String, Object>> changes, KeyPair keys) {
		Instant now = Instant.now();
		Map<String, Object> claims = new HashMap<>();
		claims.put("iss", ISSUER);
		claims.put("sub", subject);
		claims.put("aud", List.of("ticket-show-ms", "account"));
		claims.put("azp", "ticket-show-organizador");
		claims.put("typ", "Bearer");
		claims.put("iat", Date.from(now));
		claims.put("exp", Date.from(now.plusSeconds(300)));
		claims.put("realm_access", Map.of("roles", List.of("participante")));
		changes.accept(claims);
		JWTClaimsSet.Builder builder = new JWTClaimsSet.Builder();
		claims.forEach(builder::claim);
		SignedJWT jwt = new SignedJWT(new JWSHeader.Builder(JWSAlgorithm.RS256).keyID("teste").build(), builder.build());
		try {
			jwt.sign(new RSASSASigner(keys.getPrivate()));
		}
		catch (JOSEException e) {
			throw new IllegalStateException(e);
		}
		return jwt.serialize();
	}

	protected UUID user(String subject, String... roles) {
		UUID id = UUID.randomUUID();
		jdbc.update("INSERT INTO \"user\" (id, external_subject, name, email) VALUES (?, ?, ?, ?)",
				id, subject, "Pessoa Teste", subject + "@teste.com");
		for (String role : roles) {
			jdbc.update("INSERT INTO user_role (user_id, role) VALUES (?, ?)", id, role);
		}
		return id;
	}

	protected void closeAccount(UUID userId) {
		jdbc.update("UPDATE \"user\" SET status = 'CLOSED', closed_at = now() WHERE id = ?", userId);
	}

	protected UUID organizer(UUID ownerId) {
		UUID id = UUID.randomUUID();
		String document = String.format("%014d", Math.abs(id.getMostSignificantBits() % 100_000_000_000_000L));
		jdbc.update("INSERT INTO organizer (id, owner_user_id, public_name, document_type, document_number) VALUES (?, ?, ?, 'CNPJ', ?)",
				id, ownerId, "Produtora " + id, document);
		return id;
	}

	protected void member(UUID organizerId, UUID userId, String role, String status) {
		jdbc.update("""
				INSERT INTO organizer_member (id, organizer_id, user_id, name, email, role, status, activated_at)
				VALUES (?, ?, ?, 'Membro', ?, ?, ?, CASE WHEN ? = 'ACTIVE' THEN now() END)
				""", UUID.randomUUID(), organizerId, userId, userId + "@equipe.com", role, status, status);
	}

	protected UUID event(UUID organizerId) {
		UUID id = UUID.randomUUID();
		String code = "TS-" + HexFormat.of().formatHex(new byte[] {(byte) id.getLeastSignificantBits(), (byte) (id.getLeastSignificantBits() >> 8)}).toUpperCase();
		jdbc.update("INSERT INTO event (id, organizer_id, title, slug, checkin_code) VALUES (?, ?, 'Show', ?, ?)",
				id, organizerId, "show-" + id, code);
		return id;
	}

	protected String staffToken(UUID organizerId, UUID eventId, String status, boolean approved, String expiresIn, boolean revoked) {
		UUID staffId = UUID.randomUUID();
		String token = "aparelho-" + UUID.randomUUID();
		jdbc.update("""
				INSERT INTO checkin_staff (id, organizer_id, event_id, name, contact, contact_normalized, contact_type, status)
				VALUES (?, ?, ?, 'Portaria', ?, ?, 'EMAIL', ?)
				""", staffId, organizerId, eventId, staffId + "@portaria.com", staffId + "@portaria.com", status);
		jdbc.update("""
				INSERT INTO checkin_staff_token (id, staff_id, token_hash, approved_at, expires_at, revoked_at)
				VALUES (?, ?, ?, CASE WHEN ? THEN now() END, now() + CAST(? AS interval), CASE WHEN ? THEN now() END)
				""", UUID.randomUUID(), staffId, sha256(token), approved, expiresIn, revoked);
		return token;
	}

	private static String sha256(String value) {
		try {
			return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(value.getBytes(StandardCharsets.UTF_8)));
		}
		catch (NoSuchAlgorithmException e) {
			throw new IllegalStateException(e);
		}
	}

	/**
	 * Decodificador dos testes: a chave pública do teste no lugar do JWKS do Keycloak, com as validações de produção.
	 *
	 * @author kauaferr0412
	 * @version 1.0.0
	 * @since 19/12/2026
	 */
	@TestConfiguration
	public static class TestKeys {

		@Bean
		@Primary
		public JwtDecoder testJwtDecoder(SecurityProperties properties) {
			NimbusJwtDecoder decoder = NimbusJwtDecoder.withPublicKey((RSAPublicKey) KEYS.getPublic())
					.signatureAlgorithm(SignatureAlgorithm.RS256)
					.build();
			decoder.setJwtValidator(SecurityConfig.tokenValidator(properties));
			return decoder;
		}

	}

}
