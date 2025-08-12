package br.gov.pa.sefa.responsavelproduto;

import br.gov.pa.sefa.produto.ProdutoConversor;

public class ResponsavelProdutoConversor {
    private ResponsavelProdutoConversor() {
    }

    public static ResponsavelProdutoDTO toDTO(ResponsavelProduto responsavelProduto) {
        return new ResponsavelProdutoDTO(
                responsavelProduto.getId(),
                responsavelProduto.getMatricula(),
                ProdutoConversor.produtoToDTO(responsavelProduto.getIdProduto())
        );
    }
}
