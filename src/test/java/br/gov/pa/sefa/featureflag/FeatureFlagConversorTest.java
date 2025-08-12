package br.gov.pa.sefa.featureflag;

import br.gov.pa.sefa.contexto.Contexto;
import br.gov.pa.sefa.contexto.ContextoServico;
import br.gov.pa.sefa.produto.Produto;
import br.gov.pa.sefa.responsavelproduto.ResponsavelProduto;
import br.gov.pa.sefa.rh.RhApiResponseDTO;
import br.gov.pa.sefa.rh.RhServico;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import static br.gov.pa.sefa.contexto.ContextoConversor.toDTO;
import static br.gov.pa.sefa.utils.ConversorUtils.dateToString;
import static br.gov.pa.sefa.utils.ConversorUtils.stringToDate;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class FeatureFlagConversorTest {

    FeatureFlagConversor conversor;

    private ContextoServico contextoServico = mock(ContextoServico.class);

    private RhServico rhServico = mock(RhServico.class);

    @BeforeEach
    void setup(){
        conversor = new FeatureFlagConversor(contextoServico, rhServico);
    }

    @Test
    void toEntityTest() {
        FeatureFlagRequestDTO featureFlagDTO = new FeatureFlagRequestDTO();
        featureFlagDTO.setNomeFeature("Teste");
        featureFlagDTO.setDescricaoFeature("Teste");
        featureFlagDTO.setDataFimFeature(dateToString(new Date()));
        featureFlagDTO.setDataInicioFeature(dateToString(new Date()));
        featureFlagDTO.setIdContexto(1);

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

        RhApiResponseDTO rhApiResponseDTO  = new RhApiResponseDTO();
        rhApiResponseDTO.setUsuarioLDAP("teste.teste");

        when(contextoServico.buscar(featureFlagDTO.getIdContexto())).thenReturn(contexto);
        when(rhServico.consultarServidorMatricula("05915202")).thenReturn(rhApiResponseDTO);

        FeatureFlag result = conversor.toEntity(featureFlagDTO, "05915202");
        assertEquals("Nome teste produto.Nome teste.Teste", result.getNomeFeature());
        assertEquals(rhApiResponseDTO.getUsuarioLDAP(), result.getNomeUsuarioRegistro());
        assertEquals(featureFlagDTO.getDescricaoFeature(), result.getDescricaoFeature());
        assertEquals(stringToDate(featureFlagDTO.getDataFimFeature()), result.getDataFimFeature());
        assertEquals(stringToDate(featureFlagDTO.getDataInicioFeature()), result.getDataInicioFeature());
        assertEquals(featureFlagDTO.getIdContexto(), result.getContexto().getId());
    }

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

        FeatureFlag featureFlag = new FeatureFlag();
        featureFlag.setId(1);
        featureFlag.setNomeFeature("Teste");
        featureFlag.setDataRegistro(new Date());
        featureFlag.setNomeUsuarioRegistro("teste.teste");
        featureFlag.setDescricaoFeature("Teste");
        featureFlag.setContexto(contexto);
        featureFlag.setDataFimFeature(stringToDate("11/10/2024"));
        featureFlag.setDataInicioFeature(stringToDate("11/10/2024"));
        featureFlag.setStatus(1);

        FeatureFlagDTO result = conversor.toDTO(featureFlag);
        assertEquals(featureFlag.getId(), result.getId());
        assertEquals(featureFlag.getNomeFeature(), result.getNomeFeature());
        assertEquals(dateToString(featureFlag.getDataRegistro()), result.getDataRegistro());
        assertEquals(featureFlag.getNomeUsuarioRegistro(), result.getNomeUsuarioRegistro());
        assertEquals(featureFlag.getDescricaoFeature(), result.getDescricaoFeature());
        assertEquals(toDTO(featureFlag.getContexto()), result.getContexto());
        assertEquals(featureFlag.getDataFimFeature(), stringToDate(result.getDataFimFeature()));
        assertEquals(featureFlag.getDataInicioFeature(), stringToDate(result.getDataInicioFeature()));
        assertEquals(featureFlag.getStatus(), result.getStatus());
    }
}
