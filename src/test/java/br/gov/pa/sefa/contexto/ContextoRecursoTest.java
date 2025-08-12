package br.gov.pa.sefa.contexto;

import br.gov.pa.sefa.produto.Produto;
import br.gov.pa.sefa.responsavelproduto.ResponsavelProduto;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.ResponseEntity;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class ContextoRecursoTest {

    ContextoRecurso recurso;

    private final ContextoServico servico = mock(ContextoServico.class);

    @BeforeEach
    void setUp() {
        recurso = new ContextoRecurso(servico);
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

        Contexto contexto = new Contexto();
        contexto.setId(1);
        contexto.setNomeContexto("Nome teste");
        contexto.setProduto(produto);

        List<Contexto> contextos = List.of(contexto);
        when(servico.buscarTodos()).thenReturn(contextos);
        ResponseEntity<List<ContextoDTO>> responseEntity = recurso.buscarTodos();
        assertNotNull(responseEntity.getBody());
    }
}
