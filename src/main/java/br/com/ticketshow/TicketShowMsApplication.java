package br.com.ticketshow;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Ponto de entrada da API do Ticket Show: monólito modular com um subpacote por módulo.
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 16/12/2026
 */
@SpringBootApplication
public class TicketShowMsApplication {

	public static void main(String[] args) {
		SpringApplication.run(TicketShowMsApplication.class, args);
	}

}
