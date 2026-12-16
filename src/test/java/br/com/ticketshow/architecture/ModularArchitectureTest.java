package br.com.ticketshow.architecture;

import com.tngtech.archunit.core.domain.JavaClasses;
import com.tngtech.archunit.core.importer.ClassFileImporter;
import com.tngtech.archunit.core.importer.ImportOption;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * Garante a estrutura do monólito modular (RNF-01): o build falha se um módulo usar o interno de outro, se o
 * {@code commons} depender de um módulo ou se surgir um pacote fora dos módulos declarados.
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 16/12/2026
 */
class ModularArchitectureTest {

	private static final String BASE_PACKAGE = "br.com.ticketshow";

	private static final List<String> MODULES = List.of(
			"identity", "organizer", "venue", "event", "coupon", "order", "ticket", "payment", "checkin",
			"finance", "admin", "notification", "lead", "storage", "audit", "security", "commons");

	private static final String FIXTURE = "br.com.ticketshow.architecture.fixture";

	private static final List<String> FIXTURE_MODULES = List.of("alpha", "beta", "commons");

	private static final JavaClasses APPLICATION = new ClassFileImporter()
			.withImportOption(ImportOption.Predefined.DO_NOT_INCLUDE_TESTS)
			.importPackages(BASE_PACKAGE);

	@Test
	void applicationModulesOnlyTalkThroughTheirPublicPackages() {
		ModuleRules.internalsStayInsideTheirModule(BASE_PACKAGE, MODULES).check(APPLICATION);
	}

	@Test
	void commonsDependsOnNoApplicationModule() {
		ModuleRules.commonsDependsOnNoModule(BASE_PACKAGE, MODULES).check(APPLICATION);
	}

	@Test
	void everyApplicationClassBelongsToADeclaredModule() {
		ModuleRules.everyClassBelongsToADeclaredModule(BASE_PACKAGE, MODULES).check(APPLICATION);
	}

	@Test
	void everyModuleFolderIsDeclaredAndHasItsPackageInfo() throws IOException {
		Path root = Path.of("src/main/java/br/com/ticketshow");
		try (Stream<Path> folders = Files.list(root)) {
			List<String> found = folders.filter(Files::isDirectory).map(path -> path.getFileName().toString()).toList();
			assertThat(found).containsExactlyInAnyOrderElementsOf(MODULES);
		}
		assertThat(MODULES).allMatch(module -> Files.exists(root.resolve(module).resolve("package-info.java")));
	}

	@Test
	void modulesThatRespectTheRulesPass() {
		JavaClasses clean = fixture("clean");
		String base = FIXTURE + ".clean";
		ModuleRules.internalsStayInsideTheirModule(base, FIXTURE_MODULES).check(clean);
		ModuleRules.commonsDependsOnNoModule(base, FIXTURE_MODULES).check(clean);
		ModuleRules.everyClassBelongsToADeclaredModule(base, FIXTURE_MODULES).check(clean);
	}

	@Test
	void usingTheRepositoryOfAnotherModuleBreaksTheBuild() {
		String base = FIXTURE + ".violation";
		assertThatThrownBy(() -> ModuleRules.internalsStayInsideTheirModule(base, FIXTURE_MODULES).check(fixture("violation")))
				.isInstanceOf(AssertionError.class)
				.hasMessageContaining("IntruderService")
				.hasMessageContaining("AlphaRecords");
	}

	@Test
	void commonsDependingOnAModuleBreaksTheBuild() {
		String base = FIXTURE + ".violation";
		assertThatThrownBy(() -> ModuleRules.commonsDependsOnNoModule(base, FIXTURE_MODULES).check(fixture("violation")))
				.isInstanceOf(AssertionError.class)
				.hasMessageContaining("CommonsHelper");
	}

	@Test
	void classOutsideTheDeclaredModulesBreaksTheBuild() {
		String base = FIXTURE + ".violation";
		assertThatThrownBy(() -> ModuleRules.everyClassBelongsToADeclaredModule(base, FIXTURE_MODULES).check(fixture("violation")))
				.isInstanceOf(AssertionError.class)
				.hasMessageContaining("StrayClass");
	}

	private static JavaClasses fixture(String name) {
		return new ClassFileImporter().importPackages(FIXTURE + "." + name);
	}

}
