package br.gov.pa.sefa.featureflag;

import br.gov.pa.sefa.contexto.Contexto;
import br.gov.pa.sefa.produto.Produto;
import br.gov.pa.sefa.responsavelproduto.ResponsavelProduto;
import jakarta.servlet.http.HttpServletRequest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class FeatureFlagRecursoTest {

    private FeatureFlagRecurso recurso;

    private final FeatureFlagServico servico = mock(FeatureFlagServico.class);

    private final FeatureFlagConversor featureFlagConversor = mock(FeatureFlagConversor.class);

    private final HttpServletRequest request = mock(HttpServletRequest.class);

    Pageable pageable = PageRequest.of(0, 10);

    @BeforeEach
    void setUp() {
        recurso = new FeatureFlagRecurso(servico, featureFlagConversor, "");
    }

    @Test
    void buscarTest() {
        FeatureFlagFiltroDTO filtroDto = new FeatureFlagFiltroDTO();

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

        FeatureFlag featureFlag = new FeatureFlag();
        featureFlag.setId(1);
        featureFlag.setNomeFeature("Teste");
        featureFlag.setDataRegistro(new Date());
        featureFlag.setNomeUsuarioRegistro("teste.teste");
        featureFlag.setDescricaoFeature("Teste");
        featureFlag.setContexto(contexto);
        featureFlag.setDataFimFeature(new Date());
        featureFlag.setDataInicioFeature(new Date());
        featureFlag.setStatus(1);

        List<FeatureFlag> featureFlags = List.of(featureFlag);

        Pageable page = PageRequest.of(0, 10);
        when(servico.buscar(filtroDto, page)).thenReturn(featureFlags);
        ResponseEntity<Page<FeatureFlagDTO>> responseEntity = recurso.buscar(filtroDto, pageable);
        assertNotNull(responseEntity.getBody());
    }

    @Test
    void excluirTest() {
        ResponseEntity<String> responseEntity = recurso.excluir(1);
        assertEquals(HttpStatus.NO_CONTENT, responseEntity.getStatusCode());
    }

    @Test
    void atualizarTest() {
        AtualizacaoFeatureFlagDTO dto = new AtualizacaoFeatureFlagDTO();
        dto.setNomeFeature("teste");
        dto.setDescricaoFeature("teste descrição");
        dto.setStatus(1);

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

        FeatureFlag featureFlag = new FeatureFlag();
        featureFlag.setId(1);
        featureFlag.setNomeFeature("Teste");
        featureFlag.setDataRegistro(new Date());
        featureFlag.setNomeUsuarioRegistro("teste.teste");
        featureFlag.setDescricaoFeature("Teste");
        featureFlag.setContexto(contexto);
        featureFlag.setDataFimFeature(new Date());
        featureFlag.setDataInicioFeature(new Date());
        featureFlag.setStatus(1);

        List<FeatureFlag> featureFlags = List.of(featureFlag);

        when(servico.atualizar(anyInt(), any(AtualizacaoFeatureFlagDTO.class)))
            .thenReturn(featureFlags);

        ResponseEntity<FeatureFlagDTO> responseEntity = recurso.atualizar(1, dto);
        assertEquals(HttpStatus.OK, responseEntity.getStatusCode());
    }

    @Test
    void incluirTest() {
        FeatureFlagRequestDTO dto = new FeatureFlagRequestDTO();
        dto.setNomeFeature("Teste");
        dto.setDescricaoFeature("Teste");
        dto.setDataFimFeature("2024-06-13");
        dto.setDataInicioFeature("2024-06-13");
        dto.setIdContexto(1);

        ResponseEntity<FeatureFlagDTO> responseEntity = recurso.incluir(dto, request);
        assertEquals(HttpStatus.CREATED, responseEntity.getStatusCode());
    }
}
