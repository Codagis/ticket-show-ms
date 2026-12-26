package br.com.ticketshow.commons.service;

import br.com.ticketshow.commons.enums.ErrorCode;
import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * Conta os erros devolvidos pela API por código do catálogo (RNF-32): ticketshow.api.errors{code, status}, ticketshow_api_errors_total no Prometheus. Base dos alertas de 5xx e da busca de picos de um erro de negócio.
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 26/12/2026
 */
@Service
@RequiredArgsConstructor
public class ErrorMetrics {

	public static final String METRIC = "ticketshow.api.errors";

	private final MeterRegistry registry;

	public void count(ErrorCode code, int status) {
		Counter.builder(METRIC)
				.description("Erros devolvidos pela API, por código do catálogo")
				.tag("code", code.name())
				.tag("status", String.valueOf(status))
				.register(registry)
				.increment();
	}

}
