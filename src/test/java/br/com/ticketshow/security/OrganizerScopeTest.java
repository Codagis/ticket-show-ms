package br.com.ticketshow.security;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.TreeSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Garante o filtro por organizador do RNF-17 (REGRAS §5.3): todo SQL de um *RepositoryImpl que lê ou altera uma
 * tabela com coluna organizer_id usa o parâmetro :organizerId (vindo do OrganizerContext). Repository que precisa
 * ler vários organizadores de propósito declara o motivo com @CrossOrganizerQuery.
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 19/12/2026
 */
class OrganizerScopeTest {

	private static final Path SOURCES = Path.of("src/main/java");

	private static final Path MIGRATIONS = Path.of("src/main/resources/db/migration");

	private static final Pattern CREATE_TABLE = Pattern.compile("(?is)create\\s+table\\s+(?:if\\s+not\\s+exists\\s+)?\"?(\\w+)\"?\\s*\\((.*?)\\n\\);");

	private static final Pattern TEXT_BLOCK = Pattern.compile("(?s)\"\"\"(.*?)\"\"\"");

	private static final Pattern TABLE_USE = Pattern.compile("(?i)\\b(?:FROM|JOIN|UPDATE|INTO)\\s+\"?(\\w+)\"?");

	static Set<String> scopedTables(String ddl) {
		Set<String> tables = new TreeSet<>();
		Matcher matcher = CREATE_TABLE.matcher(ddl);
		while (matcher.find()) {
			if (matcher.group(2).toLowerCase(Locale.ROOT).matches("(?s).*\\borganizer_id\\b.*")) {
				tables.add(matcher.group(1).toLowerCase(Locale.ROOT));
			}
		}
		return tables;
	}

	static List<String> unscopedQueries(String source, Set<String> scoped) {
		List<String> problems = new ArrayList<>();
		if (source.contains("@CrossOrganizerQuery(")) {
			return problems;
		}
		Matcher block = TEXT_BLOCK.matcher(source);
		while (block.find()) {
			String sql = block.group(1);
			Matcher use = TABLE_USE.matcher(sql);
			while (use.find()) {
				String table = use.group(1).toLowerCase(Locale.ROOT);
				if (scoped.contains(table) && !sql.contains(":organizerId")) {
					problems.add(table + ": " + sql.strip().lines().findFirst().orElse(""));
				}
			}
		}
		return problems;
	}

	private static String readAll(Stream<Path> files) {
		StringBuilder all = new StringBuilder();
		files.sorted().forEach(file -> all.append(read(file)).append('\n'));
		return all.toString();
	}

	private static String read(Path file) {
		try {
			return Files.readString(file);
		}
		catch (IOException e) {
			throw new IllegalStateException(e);
		}
	}

	@Test
	void everyQueryOnOrganizerDataFiltersByTheOrganizerOfTheRequest() throws IOException {
		Set<String> scoped;
		try (Stream<Path> files = Files.list(MIGRATIONS)) {
			scoped = scopedTables(readAll(files.filter(file -> file.getFileName().toString().endsWith(".sql"))));
		}
		assertThat(scoped).contains("event", "organizer_member", "checkin_staff", "coupon");

		List<String> problems = new ArrayList<>();
		try (Stream<Path> files = Files.walk(SOURCES)) {
			files.filter(file -> file.getFileName().toString().endsWith("RepositoryImpl.java")).forEach(file ->
					unscopedQueries(read(file), scoped).forEach(problem -> problems.add(file.getFileName() + " → " + problem)));
		}
		assertThat(problems).isEmpty();
	}

	@Test
	void theCheckCatchesAQueryThatForgetsTheFilter() {
		Set<String> scoped = scopedTables("""
				create table event (
					id uuid primary key,
					organizer_id uuid not null
				);
				create table "user" (
					id uuid primary key
				);
				""");
		assertThat(scoped).containsExactly("event");

		String forgot = "String sql = \"\"\"\n\tSELECT evt.id id FROM event evt WHERE evt.id = :id\n\t\"\"\";";
		String filtered = "String sql = \"\"\"\n\tSELECT evt.id id FROM event evt WHERE evt.organizer_id = :organizerId\n\t\"\"\";";
		String otherTable = "String sql = \"\"\"\n\tSELECT usr.id id FROM \"user\" usr\n\t\"\"\";";
		String update = "String sql = \"\"\"\n\tUPDATE event SET title = :titulo WHERE id = :id\n\t\"\"\";";
		String exempt = "@CrossOrganizerQuery(\"vitrine pública\")\n" + forgot;

		assertThat(unscopedQueries(forgot, scoped)).hasSize(1);
		assertThat(unscopedQueries(update, scoped)).hasSize(1);
		assertThat(unscopedQueries(filtered, scoped)).isEmpty();
		assertThat(unscopedQueries(otherTable, scoped)).isEmpty();
		assertThat(unscopedQueries(exempt, scoped)).isEmpty();
	}

}
