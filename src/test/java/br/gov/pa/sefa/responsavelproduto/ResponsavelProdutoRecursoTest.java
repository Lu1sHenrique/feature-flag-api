package br.gov.pa.sefa.responsavelproduto;

import br.gov.pa.sefa.produto.Produto;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.ResponseEntity;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class ResponsavelProdutoRecursoTest {

    ResponsavelProdutoRecurso recurso;

    private final ResponsavelProdutoServico servico = mock(ResponsavelProdutoServico.class);

    @BeforeEach
    void setUp() {
        recurso = new ResponsavelProdutoRecurso(servico);
    }

    @Test
    void buscarTest() {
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

        List<ResponsavelProduto> responsavelProdutos = List.of(responsavelProduto);

        ResponsavelProdutoFiltroDTO filtroDTO = new ResponsavelProdutoFiltroDTO();
        filtroDTO.setMatriculaUsuarioResponsavel(123L);

        when(servico.buscar(filtroDTO)).thenReturn(responsavelProdutos);
        ResponseEntity<List<ResponsavelProdutoDTO>> responseEntity = recurso.buscar(filtroDTO);
        assertNotNull(responseEntity.getBody());
    }
}
