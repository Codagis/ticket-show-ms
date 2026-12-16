package br.com.ticketshow.commons.enums;

import java.util.Arrays;

/**
 * Contrato de todo enum do domínio: o nome da constante é o código gravado e trafegado, com rótulo e descrição em
 * português para telas e documentação.
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 16/12/2026
 */
public interface DomainEnum {

	String name();

	String getLabel();

	String getDescription();

	static <E extends Enum<E> & DomainEnum> E fromCode(Class<E> type, String code) {
		return Arrays.stream(type.getEnumConstants())
				.filter(constant -> constant.name().equals(code))
				.findFirst()
				.orElseThrow(() -> new IllegalArgumentException("Código desconhecido para " + type.getSimpleName() + ": " + code));
	}

}
