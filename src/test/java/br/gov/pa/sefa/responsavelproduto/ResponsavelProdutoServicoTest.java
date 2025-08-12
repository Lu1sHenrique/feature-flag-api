package br.gov.pa.sefa.responsavelproduto;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.data.jpa.domain.Specification;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class ResponsavelProdutoServicoTest {

    ResponsavelProdutoServico servico;

    ResponsavelProdutoRepositorio repositorio = mock(ResponsavelProdutoRepositorio.class);

    @BeforeEach
    public void setUp() {
        servico = new ResponsavelProdutoServico(repositorio);
    }

    @Test
    void buscarTest() {

        ResponsavelProdutoFiltroDTO filtroDTO = new ResponsavelProdutoFiltroDTO();
        filtroDTO.setMatriculaUsuarioResponsavel(123L);
        ResponsavelProduto responsavel1 = new ResponsavelProduto();
        responsavel1.setId(1);
        responsavel1.setMatricula(123L);
        ResponsavelProduto responsavel2 = new ResponsavelProduto();
        responsavel2.setId(2);
        responsavel2.setMatricula(123L);

        List<ResponsavelProduto> responsavelProdutos = Arrays.asList(responsavel1, responsavel2);

        when(repositorio.findAll(Mockito.<Specification<ResponsavelProduto>>any())).thenReturn(responsavelProdutos);

        List<ResponsavelProduto> result = servico.buscar(filtroDTO);

        assertNotNull(result);
        assertEquals(2, result.size());
    }

}
