package br.com.ticketshow.audit.config;

import jakarta.persistence.EntityManagerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.orm.jpa.JpaTransactionManager;

/**
 * Registra o AuditingTransactionManager no lugar do gerenciador JPA padrão do Spring Boot, para toda transação da aplicação ficar atribuída a quem a executa.
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 24/12/2026
 */
@Configuration(proxyBeanMethods = false)
public class AuditConfiguration {

	@Bean
	JpaTransactionManager transactionManager(EntityManagerFactory entityManagerFactory) {
		return new AuditingTransactionManager(entityManagerFactory);
	}

}
