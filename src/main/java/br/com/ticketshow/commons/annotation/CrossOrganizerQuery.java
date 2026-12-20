package br.com.ticketshow.commons.annotation;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Marca um repository cujas consultas leem dados de vários organizadores de propósito (login, painel da plataforma, página pública), dispensando o filtro por organizer_id que o OrganizerScopeTest exige. O motivo é obrigatório.
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 19/12/2026
 */
@Documented
@Retention(RetentionPolicy.SOURCE)
@Target(ElementType.TYPE)
public @interface CrossOrganizerQuery {

	String value();

}
