package br.com.ticketshow.migration;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.IntStream;
import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Garante a convenção das migrations (RNF-03): nomes no padrão, versões em sequência sem buracos nem repetidas (o que
 * acusa duas branches que usaram o mesmo número) e só migrations repetíveis na pasta de dados de demonstração.
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 16/12/2026
 */
class MigrationConventionTest {

	private static final Path MIGRATIONS = Path.of("src/main/resources/db/migration");

	private static final Path SEEDS = Path.of("src/main/resources/db/seed");

	private static final Pattern VERSIONED = Pattern.compile("V(\\d+)__[a-z0-9]+(?:_[a-z0-9]+)*\\.sql");

	private static final Pattern CALLBACK = Pattern.compile("afterMigrate__[a-z0-9]+(?:_[a-z0-9]+)*\\.sql");

	private static final Pattern REPEATABLE = Pattern.compile("R__[a-z0-9]+(?:_[a-z0-9]+)*\\.sql");

	@Test
	void everyMigrationFollowsTheNamingConvention() throws IOException {
		assertThat(fileNames(MIGRATIONS))
				.isNotEmpty()
				.allMatch(name -> VERSIONED.matcher(name).matches() || CALLBACK.matcher(name).matches());
	}

	@Test
	void versionsAreSequentialWithoutGapsOrDuplicates() throws IOException {
		List<Integer> versions = versionsOf(fileNames(MIGRATIONS));
		List<Integer> expected = IntStream.rangeClosed(1, versions.size()).boxed().toList();

		assertThat(versions).isEqualTo(expected);
	}

	@Test
	void demonstrationDataUsesOnlyRepeatableMigrations() throws IOException {
		assertThat(fileNames(SEEDS))
				.isNotEmpty()
				.allMatch(name -> REPEATABLE.matcher(name).matches());
	}

	static List<Integer> versionsOf(List<String> fileNames) {
		return fileNames.stream()
				.map(VERSIONED::matcher)
				.filter(Matcher::matches)
				.map(matcher -> Integer.valueOf(matcher.group(1)))
				.sorted()
				.toList();
	}

	static List<String> fileNames(Path folder) throws IOException {
		try (Stream<Path> files = Files.list(folder)) {
			return files.map(path -> path.getFileName().toString()).sorted().toList();
		}
	}

}
