package br.gov.pa.sefa.produto;

import br.gov.pa.sefa.responsavelproduto.ResponsavelProduto;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class ProdutoConversor {

    public static ProdutoDTO produtoToDTO(Produto produto) {
        return new ProdutoDTO(
                produto.getId(),
                produto.getNomeProduto(),
                produto.getResponsavelProduto().stream().map(ResponsavelProduto::getMatricula).toList()
        );
    }
}
