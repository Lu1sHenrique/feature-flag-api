package br.gov.pa.sefa.contexto;

import br.gov.pa.sefa.produto.ProdutoConversor;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class ContextoConversor {

    public static ContextoDTO toDTO(Contexto contexto) {
        return new ContextoDTO(
                contexto.getId(),
                ProdutoConversor.produtoToDTO(contexto.getProduto()),
                contexto.getNomeContexto()
        );
    }
}
