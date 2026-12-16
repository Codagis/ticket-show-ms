package br.com.ticketshow.architecture;

import com.tngtech.archunit.lang.ArchRule;

import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.noFields;
import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.noMethods;

/**
 * Regras das normas que o Checkstyle não enxerga: injeção só por construtor e entidades sem setters (o estado muda
 * por métodos de negócio).
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 16/12/2026
 */
final class CodingRules {

	private CodingRules() {
	}

	static ArchRule noFieldInjection(String basePackage) {
		return noFields().that().areDeclaredInClassesThat().resideInAPackage(basePackage + "..")
				.should().beAnnotatedWith("org.springframework.beans.factory.annotation.Autowired")
				.orShould().beAnnotatedWith("jakarta.inject.Inject")
				.because("a injeção de dependência é só por construtor, com campos private final (NORMAS §4)")
				.allowEmptyShould(true);
	}

	static ArchRule noSettersInEntities(String basePackage) {
		return noMethods().that().areDeclaredInClassesThat().resideInAPackage(basePackage + "..entity..")
				.and().arePublic()
				.should().haveNameMatching("set[A-Z].*")
				.because("o estado de uma entidade muda por métodos com nome de negócio, nunca por setters (NORMAS §4)")
				.allowEmptyShould(true);
	}

}
