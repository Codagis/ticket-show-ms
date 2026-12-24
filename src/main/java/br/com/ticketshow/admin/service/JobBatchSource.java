package br.com.ticketshow.admin.service;

import java.util.List;
import java.util.Optional;

/**
 * Fonte de um job em lotes com cursor: devolve até limit itens depois do último item já processado (vazio no primeiro lote), sempre na mesma ordem, por exemplo WHERE id > :ultimoId ORDER BY id LIMIT :limite.
 *
 * @author kauaferr0412
 * @version 1.0.0
 * @since 20/12/2026
 */
@FunctionalInterface
public interface JobBatchSource<T> {

	List<T> next(Optional<T> last, int limit);

}
