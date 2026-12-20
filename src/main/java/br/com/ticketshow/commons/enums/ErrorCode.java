package br.com.ticketshow.commons.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * Catálogo de códigos de erro da API (REGRAS §5.2), publicado como enum no OpenAPI. Cada código tem o status HTTP
 * padrão: 400 validação, 401/403 acesso, 404 inexistente ou de outro dono, 409 conflito de estado ou concorrência,
 * 422 regra de negócio, 429 limite e 500 erro interno. Os resultados da leitura do check-in não são erros HTTP.
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 16/12/2026
 */
@Getter
@RequiredArgsConstructor
public enum ErrorCode implements DomainEnum {

	VALIDACAO("Dados inválidos", "Um ou mais campos do pedido são inválidos; ver fields.", 400),

	REQUISICAO_INVALIDA("Requisição inválida", "Corpo que não é JSON, método ou tipo de conteúdo não aceitos pela rota; o status HTTP diz qual.", 400),

	AUTH_NAO_AUTENTICADO("Login necessário", "Sem login ou com o token expirado.", 401),

	PAGAMENTO_RECUSADO("Pagamento recusado", "Cartão recusado pelo emissor.", 402),

	AUTH_SEM_PERMISSAO("Sem permissão", "O usuário não tem o papel necessário para a ação.", 403),

	EQUIPE_PAPEL_SEM_ACESSO("Área não liberada para o papel", "O papel do membro da equipe não dá acesso a esta área.", 403),

	COMPRADOR_BLOQUEADO("Comprador bloqueado", "E-mail ou CPF na lista de bloqueio.", 403),

	STAFF_PAUSADO("Acesso do staff pausado", "O acesso deste membro do staff foi pausado pelo organizador.", 403),

	STAFF_AGUARDANDO("Aparelho aguardando aprovação", "O aparelho ainda não foi aprovado pelo organizador.", 403),

	RECURSO_NAO_ENCONTRADO("Não encontrado", "O recurso não existe ou não pertence a quem pediu.", 404),

	ESTADO_INVALIDO("Ação não permitida no estado atual", "A ação não é permitida no estado atual do recurso.", 409),

	PEDIDO_LUGAR_OCUPADO("Lugar ocupado", "O lugar acabou de ser ocupado por outra compra.", 409),

	LOTE_MUDOU("O lote mudou", "O lote escolhido mudou desde que a página foi aberta.", 409),

	IDEMPOTENCIA_CONFLITO("Chave de idempotência repetida", "A mesma Idempotency-Key foi usada com um corpo diferente.", 409),

	EVENTO_NAO_A_VENDA("Evento não está à venda", "O evento não está publicado.", 422),

	EVENTO_INCOMPLETO("Evento incompleto", "Envio para análise sem nome, data, local ou ingressos.", 422),

	EVENTO_DATA_PASSADA("Data no passado", "A data do evento está no passado.", 422),

	SESSAO_SEM_NOME("Sessão sem nome", "Há sessão sem nome.", 422),

	SESSAO_COM_VENDAS("Sessão com vendas", "Não é possível remover uma sessão que já vendeu.", 422),

	INGRESSO_TIPO_COM_VENDAS("Tipo de ingresso com vendas", "Remover um tipo que já vendeu ou reduzir abaixo do vendido.", 422),

	LOTE_NAO_ATIVO("Lote não está à venda", "O lote escolhido não está à venda agora.", 422),

	INGRESSO_ESGOTADO("Ingresso esgotado", "Quantidade insuficiente.", 422),

	LIMITE_POR_PEDIDO("Limite por pedido", "Mais que o máximo do tipo ou mais de 6 lugares.", 422),

	LUGAR_INVALIDO("Lugar inválido", "O lugar não é vendável.", 422),

	RESERVA_EXPIRADA("Reserva expirada", "A reserva de 10 minutos acabou.", 422),

	MEIA_NAO_PERMITIDA("Meia-entrada não permitida", "O ingresso não aceita meia-entrada.", 422),

	MEIA_DOCUMENTO_OBRIGATORIO("Comprovante da meia obrigatório", "O evento exige o comprovante da meia-entrada na compra.", 422),

	CUPOM_INVALIDO("Cupom inválido", "O cupom não existe ou está inativo.", 422),

	CUPOM_EXPIRADO("Cupom expirado", "O cupom passou da validade.", 422),

	CUPOM_ESGOTADO("Cupom esgotado", "O cupom atingiu o limite de usos.", 422),

	CUPOM_NAO_SE_APLICA("Cupom não se aplica", "O cupom não vale para os ingressos escolhidos.", 422),

	FORMA_PAGAMENTO_INDISPONIVEL("Forma de pagamento indisponível", "Desligada na plataforma ou no evento.", 422),

	PEDIDO_NAO_PENDENTE("Pedido não está pendente", "A ação exige um pedido aguardando pagamento.", 422),

	PEDIDO_NAO_PAGO("Pedido não está pago", "A ação exige um pedido pago.", 422),

	REEMBOLSO_VALOR_INVALIDO("Valor de reembolso inválido", "O valor pedido é maior que o disponível para reembolso.", 422),

	REEMBOLSO_FORA_DO_PRAZO("Reembolso fora do prazo", "O prazo de reembolso do evento acabou.", 422),

	TRANSFERENCIA_NAO_PERMITIDA("Transferência não permitida", "Ingresso usado, evento passado ou transferência desligada.", 422),

	KYC_PENDENTE("Organizador não verificado", "A ação exige organizador verificado.", 422),

	SAQUE_VALOR_INVALIDO("Valor de saque inválido", "Abaixo do mínimo ou acima do saldo disponível.", 422),

	SAQUE_SEM_CONTA("Sem conta bancária", "Não há conta bancária cadastrada para o saque.", 422),

	ARQUIVO_TIPO_INVALIDO("Tipo de arquivo inválido", "O tipo do arquivo não é aceito.", 422),

	ARQUIVO_GRANDE_DEMAIS("Arquivo grande demais", "O arquivo passa do tamanho máximo.", 422),

	REGRA_NEGOCIO("Regra de negócio", "O pedido é válido, mas uma regra de negócio impede a ação; a mensagem diz qual.", 422),

	LIMITE_REQUISICOES("Muitas requisições", "Limite de pedidos atingido; tentar de novo depois do Retry-After.", 429),

	ERRO_INTERNO("Erro interno", "Erro inesperado; a mensagem é genérica e o traceId localiza o log.", 500);

	private final String label;

	private final String description;

	private final int httpStatus;

	public static ErrorCode forStatus(int status) {
		if (status >= 500) {
			return ERRO_INTERNO;
		}
		return switch (status) {
			case 401 -> AUTH_NAO_AUTENTICADO;
			case 403 -> AUTH_SEM_PERMISSAO;
			case 404 -> RECURSO_NAO_ENCONTRADO;
			case 429 -> LIMITE_REQUISICOES;
			default -> REQUISICAO_INVALIDA;
		};
	}

}
