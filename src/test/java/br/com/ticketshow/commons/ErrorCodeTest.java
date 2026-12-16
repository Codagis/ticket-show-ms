package br.com.ticketshow.commons;

import br.com.ticketshow.commons.enums.DomainEnum;
import br.com.ticketshow.commons.enums.ErrorCode;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * Garante o catálogo de erros (REGRAS §5.2): status HTTP da convenção, rótulo e descrição preenchidos e conversão
 * pelo código.
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 16/12/2026
 */
class ErrorCodeTest {

	private static final Set<Integer> ALLOWED_STATUSES = Set.of(400, 401, 402, 403, 404, 409, 422, 429, 500);

	@Test
	void everyCodeUsesAStatusOfTheConventionAndHasTexts() {
		assertThat(ErrorCode.values()).allSatisfy(code -> {
			assertThat(ALLOWED_STATUSES).contains(code.getHttpStatus());
			assertThat(code.getLabel()).isNotBlank();
			assertThat(code.getDescription()).isNotBlank();
		});
	}

	@Test
	void validationIs400BusinessRuleIs422AndConcurrencyIs409() {
		assertThat(ErrorCode.VALIDACAO.getHttpStatus()).isEqualTo(400);
		assertThat(ErrorCode.CUPOM_EXPIRADO.getHttpStatus()).isEqualTo(422);
		assertThat(ErrorCode.PEDIDO_LUGAR_OCUPADO.getHttpStatus()).isEqualTo(409);
	}

	@Test
	void checkinResultsAreNotHttpErrors() {
		assertThat(Arrays.stream(ErrorCode.values()).map(Enum::name)).noneMatch(name -> name.startsWith("CHECKIN_"));
	}

	@Test
	void aCodeIsResolvedByItsNameAndAnUnknownCodeIsRejected() {
		assertThat(DomainEnum.fromCode(ErrorCode.class, "KYC_PENDENTE")).isEqualTo(ErrorCode.KYC_PENDENTE);
		assertThatThrownBy(() -> DomainEnum.fromCode(ErrorCode.class, "NAO_EXISTE"))
				.isInstanceOf(IllegalArgumentException.class)
				.hasMessageContaining("NAO_EXISTE");
	}

}
