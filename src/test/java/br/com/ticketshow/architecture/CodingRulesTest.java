package br.com.ticketshow.architecture;

import com.tngtech.archunit.core.domain.JavaClasses;
import com.tngtech.archunit.core.importer.ClassFileImporter;
import com.tngtech.archunit.core.importer.ImportOption;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * Garante no build as regras de código das normas que dependem do bytecode: sem {@code @Autowired} em campo no
 * código principal e sem setters públicos nas entidades.
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 16/12/2026
 */
class CodingRulesTest {

	private static final String BASE_PACKAGE = "br.com.ticketshow";

	private static final String VIOLATION = "br.com.ticketshow.architecture.fixture.violation";

	private static final JavaClasses APPLICATION = new ClassFileImporter()
			.withImportOption(ImportOption.Predefined.DO_NOT_INCLUDE_TESTS)
			.importPackages(BASE_PACKAGE);

	@Test
	void applicationCodeInjectsDependenciesOnlyThroughConstructors() {
		CodingRules.noFieldInjection(BASE_PACKAGE).check(APPLICATION);
	}

	@Test
	void applicationEntitiesHaveNoSetters() {
		CodingRules.noSettersInEntities(BASE_PACKAGE).check(APPLICATION);
	}

	@Test
	void fieldInjectionBreaksTheBuild() {
		assertThatThrownBy(() -> CodingRules.noFieldInjection(VIOLATION).check(violations()))
				.isInstanceOf(AssertionError.class)
				.hasMessageContaining("FieldInjectedService");
	}

	@Test
	void aSetterInAnEntityBreaksTheBuild() {
		assertThatThrownBy(() -> CodingRules.noSettersInEntities(VIOLATION).check(violations()))
				.isInstanceOf(AssertionError.class)
				.hasMessageContaining("setName");
	}

	private static JavaClasses violations() {
		return new ClassFileImporter().importPackages(VIOLATION);
	}

}
