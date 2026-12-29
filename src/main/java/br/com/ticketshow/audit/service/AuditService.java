package br.com.ticketshow.audit.service;

import br.com.ticketshow.audit.dto.AuditEntry;
import br.com.ticketshow.audit.dto.AuditEventRow;
import br.com.ticketshow.audit.repository.AuditEventCustomRepository;
import br.com.ticketshow.audit.vo.AuditActor;
import br.com.ticketshow.commons.vo.TraceId;
import lombok.RequiredArgsConstructor;
import org.slf4j.MDC;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import tools.jackson.databind.json.JsonMapper;

import java.util.Optional;
import java.util.UUID;

/**
 * Auditoria das ações sensíveis (RNF-27, REGRAS §5.6) em audit_event, com quem agiu, papel, organizador, IP, traceId e antes → depois. record grava dentro da transação de quem chama (exige uma: se a ação falhar, o registro some com ela); recordAccess grava a leitura de dado sensível numa transação própria, para funcionar também em services só de leitura.
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 24/12/2026
 */
@Service
@RequiredArgsConstructor
public class AuditService {

	private final AuditEventCustomRepository auditEventRepository;

	private final JsonMapper jsonMapper;

	@Transactional(propagation = Propagation.MANDATORY)
	public long record(AuditEntry entry) {
		return write(entry);
	}

	@Transactional(propagation = Propagation.REQUIRES_NEW)
	public long recordAccess(AuditEntry entry) {
		return write(entry);
	}

	private long write(AuditEntry entry) {
		AuditActor actor = AuditActor.current();
		UUID organizerId = Optional.ofNullable(entry.organizerId()).orElse(actor.organizerId());
		AuditEventRow row = new AuditEventRow(actor.id(), actor.name(), actor.role(), organizerId, entry.action().name(),
				entry.targetType().name(), entry.targetId(), json(entry.before()), json(entry.after()), clientIp().orElse(null),
				MDC.get(TraceId.MDC_KEY));
		return auditEventRepository.insert(row);
	}

	private String json(Object value) {
		return Optional.ofNullable(value).map(jsonMapper::writeValueAsString).orElse(null);
	}

	private static Optional<String> clientIp() {
		return Optional.ofNullable(RequestContextHolder.getRequestAttributes())
				.filter(ServletRequestAttributes.class::isInstance)
				.map(ServletRequestAttributes.class::cast)
				.map(attributes -> attributes.getRequest().getRemoteAddr());
	}

}
