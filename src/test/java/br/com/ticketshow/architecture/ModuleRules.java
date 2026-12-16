package br.com.ticketshow.architecture;

import com.tngtech.archunit.lang.ArchRule;
import com.tngtech.archunit.lang.CompositeArchRule;

import java.util.List;
import java.util.stream.Stream;

import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.classes;
import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.noClasses;

/**
 * Regras do monólito modular: o interno de um módulo (repository, controller, config, job) só é usado por ele, o
 * {@code commons} não depende de nenhum módulo e toda classe pertence a um módulo declarado.
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 16/12/2026
 */
final class ModuleRules {

	static final String COMMONS = "commons";

	private static final List<String> INTERNAL_PACKAGES = List.of("repository", "controller", "config", "job");

	private ModuleRules() {
	}

	static ArchRule internalsStayInsideTheirModule(String basePackage, List<String> modules) {
		List<ArchRule> rules = modules.stream()
				.map(module -> internalsOf(basePackage, module))
				.toList();
		return CompositeArchRule.of(rules).as("o interno de um módulo só é usado pelo próprio módulo");
	}

	static ArchRule commonsDependsOnNoModule(String basePackage, List<String> modules) {
		String[] otherModules = modules.stream()
				.filter(module -> !COMMONS.equals(module))
				.map(module -> basePackage + "." + module + "..")
				.toArray(String[]::new);
		return noClasses().that().resideInAPackage(basePackage + "." + COMMONS + "..")
				.should().dependOnClassesThat().resideInAnyPackage(otherModules)
				.because("o commons é a base de todos os módulos e não pode depender de nenhum deles")
				.allowEmptyShould(true);
	}

	static ArchRule everyClassBelongsToADeclaredModule(String basePackage, List<String> modules) {
		String[] allowed = Stream.concat(
						Stream.of(basePackage),
						modules.stream().map(module -> basePackage + "." + module + ".."))
				.toArray(String[]::new);
		return classes().that().resideInAPackage(basePackage + "..")
				.should().resideInAnyPackage(allowed)
				.because("um módulo novo precisa ser declarado (package-info.java e lista de módulos)");
	}

	private static ArchRule internalsOf(String basePackage, String module) {
		String modulePackage = basePackage + "." + module;
		String[] internals = INTERNAL_PACKAGES.stream()
				.map(internal -> modulePackage + "." + internal + "..")
				.toArray(String[]::new);
		return noClasses().that().resideOutsideOfPackage(modulePackage + "..")
				.should().dependOnClassesThat().resideInAnyPackage(internals)
				.because("outro módulo usa o service, os dto, os enums e os vo de " + module + ", nunca o interno dele")
				.allowEmptyShould(true);
	}

}
