package br.gov.pa.sefa.produto;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.*;

class ProdutoServicoTest {

    ProdutoServico servico;

    ProdutoRepositorio repositorio = mock(ProdutoRepositorio.class);

    @BeforeEach
    public void setUp() {
        this.servico = new ProdutoServico(repositorio);
    }

    @Test
    void buscarTodosTest() {
        Produto produto = new Produto();
        produto.setId(1);
        List<Produto> produtoList = new ArrayList<>();
        produtoList.add(produto);

        when(repositorio.findAll()).thenReturn(produtoList);

        List<Produto> produtos = servico.buscarTodos();

        assertNotNull(produtos);
        assertEquals(1, produtos.get(0).getId());
        verify(repositorio, times(1)).findAll();
    }
}
