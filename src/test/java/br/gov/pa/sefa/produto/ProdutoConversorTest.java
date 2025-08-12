package br.gov.pa.sefa.produto;

import br.gov.pa.sefa.responsavelproduto.ResponsavelProduto;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static br.gov.pa.sefa.produto.ProdutoConversor.produtoToDTO;
import static org.junit.jupiter.api.Assertions.assertEquals;

class ProdutoConversorTest {

    @Test
    void produtoToDTOTest() {
        ResponsavelProduto responsavelProduto = new ResponsavelProduto();
        responsavelProduto.setId(1);
        responsavelProduto.setMatricula(1L);

        List<ResponsavelProduto> responsavelProdutos = new ArrayList<>();
        responsavelProdutos.add(responsavelProduto);

        Produto produto = new Produto();
        produto.setId(1);
        produto.setNomeProduto("Nome teste produto");
        produto.setResponsavelProduto(responsavelProdutos);

        List<Long> listaMatriculas = List.of(1L);

        ProdutoDTO result = produtoToDTO(produto);
        assertEquals(produto.getId(), result.getId());
        assertEquals(produto.getNomeProduto(), result.getNomeProduto());
        assertEquals(listaMatriculas, result.getResponsavelProduto());
    }
}
