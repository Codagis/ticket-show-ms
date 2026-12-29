package br.com.ticketshow.security.config;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Registra o LogContextInterceptor em todas as rotas, depois da autenticação e antes do controller.
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 24/12/2026
 */
@Configuration(proxyBeanMethods = false)
@RequiredArgsConstructor
public class LogContextConfig implements WebMvcConfigurer {

	private final LogContextInterceptor logContextInterceptor;

	@Override
	public void addInterceptors(InterceptorRegistry registry) {
		registry.addInterceptor(logContextInterceptor);
	}

}
