package br.com.ticketshow.security.service;

import br.com.ticketshow.organizer.dto.OrganizerMembershipChanged;
import br.com.ticketshow.organizer.dto.OrganizerMembershipDto;
import br.com.ticketshow.organizer.service.OrganizerMembershipService;
import br.com.ticketshow.security.config.SecurityProperties;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Guarda por 30 s (ticket-show.security.access-cache-ttl) o vínculo do usuário com o organizador, para não ir ao banco em cada requisição. Um OrganizerMembershipChanged apaga a entrada na hora.
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 19/12/2026
 */
@Service
public class OrganizerAccessCache {

	private final OrganizerMembershipService membershipService;

	private final SecurityProperties properties;

	private final Map<UUID, Entry> entries = new ConcurrentHashMap<>();

	public OrganizerAccessCache(OrganizerMembershipService membershipService, SecurityProperties properties) {
		this.membershipService = membershipService;
		this.properties = properties;
	}

	public Optional<OrganizerMembershipDto> membershipOf(UUID userId) {
		Instant now = Instant.now();
		Entry cached = entries.get(userId);
		if (cached != null && cached.expiresAt().isAfter(now)) {
			return cached.membership();
		}
		Entry fresh = new Entry(membershipService.findByUserId(userId), now.plus(properties.accessCacheTtl()));
		entries.put(userId, fresh);
		return fresh.membership();
	}

	@EventListener
	public void onMembershipChanged(OrganizerMembershipChanged event) {
		entries.remove(event.userId());
	}

	/**
	 * Vínculo guardado e até quando vale.
	 *
	 * @author kauaferr0412
	 * @version 1.0.0
	 * @since 19/12/2026
	 */
	private record Entry(Optional<OrganizerMembershipDto> membership, Instant expiresAt) {

	}

}
