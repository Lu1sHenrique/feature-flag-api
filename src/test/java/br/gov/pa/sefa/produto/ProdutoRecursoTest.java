package br.gov.pa.sefa.produto;

import br.gov.pa.sefa.responsavelproduto.ResponsavelProduto;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.ResponseEntity;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class ProdutoRecursoTest {

    ProdutoRecurso recurso;

    private final ProdutoServico servico = mock(ProdutoServico.class);

    @BeforeEach
    void setUp() {
        recurso = new ProdutoRecurso(servico);
    }

    @Test
    void buscarTodosTest() {
        ResponsavelProduto responsavelProduto = new ResponsavelProduto();
        responsavelProduto.setId(1);
        responsavelProduto.setMatricula(1L);

        List<ResponsavelProduto> responsavelProdutos = new ArrayList<>();
        responsavelProdutos.add(responsavelProduto);

        Produto produto = new Produto();
        produto.setId(1);
        produto.setNomeProduto("Nome teste produto");
        produto.setResponsavelProduto(responsavelProdutos);

        List<Produto> produtos = List.of(produto);

        when(servico.buscarTodos()).thenReturn(produtos);
        ResponseEntity<List<ProdutoDTO>> responseEntity = recurso.buscarTodos();
        assertNotNull(responseEntity.getBody());
    }
}
