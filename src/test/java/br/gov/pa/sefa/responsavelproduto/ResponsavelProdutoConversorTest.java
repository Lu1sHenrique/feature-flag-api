package br.gov.pa.sefa.responsavelproduto;

import br.gov.pa.sefa.produto.Produto;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static br.gov.pa.sefa.responsavelproduto.ResponsavelProdutoConversor.toDTO;
import static org.junit.jupiter.api.Assertions.assertEquals;

class ResponsavelProdutoConversorTest {

    @Test
    void toDTOTest() {

        ResponsavelProduto responsavelProduto1 = new ResponsavelProduto();
        responsavelProduto1.setId(1);
        responsavelProduto1.setMatricula(1L);

        List<ResponsavelProduto> responsavelProdutos1 = new ArrayList<>();
        responsavelProdutos1.add(responsavelProduto1);

        Produto produto1 = new Produto();
        produto1.setId(1);
        produto1.setNomeProduto("Nome teste produto");
        produto1.setResponsavelProduto(responsavelProdutos1);

        ResponsavelProduto responsavelProduto = new ResponsavelProduto();
        responsavelProduto.setId(1);
        responsavelProduto.setMatricula(1L);
        responsavelProduto.setIdProduto(produto1);

        ResponsavelProdutoDTO result = toDTO(responsavelProduto);
        assertEquals(responsavelProduto.getId(), result.getId());
        assertEquals(responsavelProduto.getMatricula(), result.getMatricula());
    }
}
