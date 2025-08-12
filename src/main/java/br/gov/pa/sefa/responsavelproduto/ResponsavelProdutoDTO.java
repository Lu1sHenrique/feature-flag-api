package br.gov.pa.sefa.responsavelproduto;

import br.gov.pa.sefa.produto.ProdutoDTO;

public class ResponsavelProdutoDTO {
    private final Integer id;
    private final Long matricula;
    private final ProdutoDTO produto;

    public ResponsavelProdutoDTO(Integer id, Long matricula, ProdutoDTO produto) {
        this.id = id;
        this.matricula = matricula;
        this.produto = produto;
    }

    public Integer getId() {
        return id;
    }

    public Long getMatricula() {
        return matricula;
    }

    public ProdutoDTO getProduto() {
        return produto;
    }
}
