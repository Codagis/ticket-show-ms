package br.com.ticketshow.security.config;

import br.com.ticketshow.checkin.enums.StaffRole;
import br.com.ticketshow.security.vo.StaffAuthentication;
import br.com.ticketshow.security.vo.StaffPrincipal;
import br.com.ticketshow.support.SecurityTestSupport;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.slf4j.MDC;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.env.YamlPropertySourceLoader;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.system.CapturedOutput;
import org.springframework.boot.test.system.OutputCaptureExtension;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.annotation.Import;
import org.springframework.core.env.PropertySource;
import org.springframework.core.io.ClassPathResource;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpServletResponse;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.util.List;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * Observabilidade do RNF-32: o erro de uma compra aparece no log com o traceId devolvido ao usuário e o id de quem comprou; o staff de portaria entra pelo staffId; o MDC é limpo no fim da requisição; staging e produção logam em JSON.
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 24/12/2026
 */
@SpringBootTest
@AutoConfigureMockMvc
@ExtendWith(OutputCaptureExtension.class)
@Import(LogContextTest.PurchaseRoutes.class)
class LogContextTest extends SecurityTestSupport {

	@Autowired
	private MockMvc mvc;

	@Test
	void purchaseErrorIsFoundByTheTraceIdWithWhoBought(CapturedOutput output) throws Exception {
		String subject = UUID.randomUUID().toString();
		UUID userId = user(subject, "PARTICIPANT");

		mvc.perform(get("/v1/exemplo-logs/compra")
						.header("Authorization", bearer(subject))
						.header("X-Request-Id", "rastreio-compra-42"))
				.andExpect(status().isInternalServerError())
				.andExpect(jsonPath("$.traceId").value("rastreio-compra-42"));

		assertThat(output.getAll())
				.contains("[rastreio-compra-42] [" + userId + "]")
				.contains("pagamento recusado pelo emissor");
		assertThat(MDC.get(LogContextInterceptor.USER_ID)).isNull();
	}

	@Test
	void staffOfTheGateIsLoggedByItsId() {
		UUID staffId = UUID.randomUUID();
		LogContextInterceptor interceptor = new LogContextInterceptor();
		SecurityContextHolder.getContext().setAuthentication(new StaffAuthentication(
				new StaffPrincipal(staffId, UUID.randomUUID(), UUID.randomUUID(), UUID.randomUUID(), StaffRole.GATE, "EVENT", "A")));
		try {
			interceptor.preHandle(new MockHttpServletRequest(), new MockHttpServletResponse(), new Object());
			assertThat(MDC.get(LogContextInterceptor.STAFF_ID)).isEqualTo(staffId.toString());
			assertThat(MDC.get(LogContextInterceptor.USER_ID)).isNull();
		}
		finally {
			interceptor.afterCompletion(new MockHttpServletRequest(), new MockHttpServletResponse(), new Object(), null);
			SecurityContextHolder.clearContext();
		}
		assertThat(MDC.get(LogContextInterceptor.STAFF_ID)).isNull();
	}

	@Test
	void stagingAndProductionLogInJson() throws IOException {
		List<PropertySource<?>> documents = new YamlPropertySourceLoader().load("application", new ClassPathResource("application.yml"));

		List<String> jsonBy = documents.stream()
				.filter(document -> document.containsProperty("logging.structured.format.console"))
				.map(document -> document.getProperty("spring.config.activate.on-profile") + "=" + document.getProperty("logging.structured.format.console"))
				.toList();

		assertThat(jsonBy).containsExactly("staging | prod=logstash");
	}

	/**
	 * Rota de exemplo que falha no meio de uma compra, só para o teste.
	 *
	 * @author kauaferr0412
	 * @version 1.0.0
	 * @since 24/12/2026
	 */
	@Slf4j
	@RestController
	static class PurchaseRoutes {

		@GetMapping("/v1/exemplo-logs/compra")
		void purchase() {
			log.info("Cobrando o pedido");
			throw new IllegalStateException("pagamento recusado pelo emissor");
		}

	}

}
