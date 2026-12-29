package br.com.ticketshow.commons.annotation;

import org.springframework.boot.autoconfigure.condition.ConditionalOnBooleanProperty;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Marca um controller ou bean que só existe com ticket-show.environment.sandbox-enabled=true (local e staging): rotas /v1/sandbox/** de simulação, como confirmar um Pix de teste. Em produção o bean nem é criado.
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 24/12/2026
 */
@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.TYPE, ElementType.METHOD})
@ConditionalOnBooleanProperty("ticket-show.environment.sandbox-enabled")
public @interface SandboxOnly {

}
