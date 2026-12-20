package br.com.ticketshow.checkin.service;

import br.com.ticketshow.checkin.dto.StaffAccessDto;
import br.com.ticketshow.checkin.repository.CheckinStaffTokenCustomRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;
import java.util.Optional;

/**
 * Reconhece o staff de portaria pelo token do aparelho. O banco guarda só o SHA-256 do token, nunca o token.
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 19/12/2026
 */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class StaffAccessService {

	private final CheckinStaffTokenCustomRepository staffTokenRepository;

	public Optional<StaffAccessDto> findByToken(String rawToken) {
		if (rawToken == null || rawToken.isBlank()) {
			return Optional.empty();
		}
		return staffTokenRepository.findAccessByTokenHash(sha256(rawToken));
	}

	static String sha256(String value) {
		try {
			MessageDigest digest = MessageDigest.getInstance("SHA-256");
			return HexFormat.of().formatHex(digest.digest(value.getBytes(StandardCharsets.UTF_8)));
		}
		catch (NoSuchAlgorithmException e) {
			throw new IllegalStateException("SHA-256 indisponível na JVM", e);
		}
	}

}
