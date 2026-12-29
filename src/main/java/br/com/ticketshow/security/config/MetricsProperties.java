package br.com.ticketshow.security.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * Configuração do acesso às métricas (ticket-show.metrics): o token que o coletor (Prometheus) manda em Authorization: Bearer para ler /actuator/prometheus. Vem da variável METRICS_SCRAPE_TOKEN; sem valor, as métricas ficam fechadas para todos.
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 26/12/2026
 */
@ConfigurationProperties("ticket-show.metrics")
public record MetricsProperties(String scrapeToken) {

}
