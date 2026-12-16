package br.com.ticketshow;

import br.com.ticketshow.support.PostgresTestSupport;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * Garante que o contexto completo da aplicação sobe com o banco migrado.
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 16/12/2026
 */
@SpringBootTest
class TicketShowMsApplicationTests extends PostgresTestSupport {

	@Test
	void contextLoads() {
	}

}
