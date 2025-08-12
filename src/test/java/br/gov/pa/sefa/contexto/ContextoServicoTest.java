package br.gov.pa.sefa.contexto;

import br.gov.pa.sefa.produto.Produto;
import br.gov.pa.sefa.responsavelproduto.ResponsavelProduto;
import br.gov.pa.sefa.validacao.excecoes.ValidacaoException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ContextoServicoTest {

    ContextoServico contextoServico;

    ContextoRepositorio repositorio = mock(ContextoRepositorio.class);

    @BeforeEach
    public void setUp() {
        this.contextoServico = new ContextoServico(repositorio);
    }

    @Test
    @DisplayName("Deve buscar um contexto a partir de id do contexto")
    void buscarTest() {
        Integer id = 1;
        Contexto contextoEsperado = new Contexto();
        contextoEsperado.setId(id);
        when(repositorio.findById(id)).thenReturn(Optional.of(contextoEsperado));

        Contexto contextoRetornado = contextoServico.buscar(id);

        assertNotNull(contextoRetornado);
        assertEquals(id, contextoRetornado.getId());
        verify(repositorio, times(1)).findById(id);
    }

    @Test
    @DisplayName("Deve lançar uma exceção quando contexto não existir")
    void buscar_ValidacaoExceptionQuandoIdNaoExiste() {
        Integer id = 1;
        when(repositorio.findById(id)).thenReturn(Optional.empty());
        ValidacaoException exception = assertThrows(ValidacaoException.class, () -> contextoServico.buscar(id));

        assertEquals("Não foi possivel encontrar contexto para o id: " + id, exception.getMessage());
        verify(repositorio, times(1)).findById(id);
    }

    @Test
    @DisplayName("Deve buscar todos o contextos")
    void buscarTodosTest() {
        Contexto contextoEsperado = new Contexto();
        contextoEsperado.setId(1);
        List<Contexto> contextoList = new ArrayList<>();
        contextoList.add(contextoEsperado);

        when(repositorio.findAll()).thenReturn(contextoList);

        List<Contexto> contextoRetornado = contextoServico.buscarTodos();

        assertNotNull(contextoRetornado);
        assertEquals(1, contextoRetornado.get(0).getId());
        verify(repositorio, times(1)).findAll();
    }

    @Test
    @DisplayName("Deve buscar o contexto a partir de um produto")
    void buscarContextoIdProdutoTest() {
        ResponsavelProduto responsavelProduto = new ResponsavelProduto();
        responsavelProduto.setId(1);
        responsavelProduto.setMatricula(1L);

        List<ResponsavelProduto> responsavelProdutos = new ArrayList<>();
        responsavelProdutos.add(responsavelProduto);

        Produto produto = new Produto();
        produto.setId(1);
        produto.setNomeProduto("Nome teste produto");
        produto.setResponsavelProduto(responsavelProdutos);

        Contexto contextoEsperado = new Contexto();
        contextoEsperado.setId(1);
        contextoEsperado.setProduto(produto);
        contextoEsperado.setNomeContexto("Teste");

        List<Contexto> contextoList = new ArrayList<>();
        contextoList.add(contextoEsperado);

        when(repositorio.findByProduto(produto)).thenReturn(contextoList);

        List<Contexto> result = contextoServico.buscarContextoByProduto(produto);

        assertNotNull(result);
        assertEquals(1, result.get(0).getId());
    }
}
