package br.gov.pa.sefa.contexto;

import br.gov.pa.sefa.produto.Produto;
import br.gov.pa.sefa.responsavelproduto.ResponsavelProduto;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static br.gov.pa.sefa.contexto.ContextoConversor.toDTO;
import static br.gov.pa.sefa.produto.ProdutoConversor.produtoToDTO;
import static org.junit.jupiter.api.Assertions.assertEquals;

class ContextoConversorTest {

    @Test
    void toDTOTest() {
        ResponsavelProduto responsavelProduto = new ResponsavelProduto();
        responsavelProduto.setId(1);
        responsavelProduto.setMatricula(1L);

        List<ResponsavelProduto> responsavelProdutos = new ArrayList<>();
        responsavelProdutos.add(responsavelProduto);

        Produto produto = new Produto();
        produto.setId(1);
        produto.setNomeProduto("Nome teste produto");
        produto.setResponsavelProduto(responsavelProdutos);

        Contexto contexto = new Contexto();
        contexto.setId(1);
        contexto.setNomeContexto("Nome teste");
        contexto.setProduto(produto);

        ContextoDTO result = toDTO(contexto);
        assertEquals(contexto.getId(), result.getId());
        assertEquals(contexto.getNomeContexto(), result.getNomeContexto());
        assertEquals(produtoToDTO(contexto.getProduto()), result.getProduto());
    }
}
