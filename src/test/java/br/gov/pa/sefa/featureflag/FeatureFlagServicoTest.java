package br.gov.pa.sefa.featureflag;

import br.gov.pa.sefa.contexto.Contexto;
import br.gov.pa.sefa.contexto.ContextoServico;
import br.gov.pa.sefa.produto.Produto;
import br.gov.pa.sefa.responsavelproduto.ResponsavelProduto;
import br.gov.pa.sefa.responsavelproduto.ResponsavelProdutoFiltroDTO;
import br.gov.pa.sefa.responsavelproduto.ResponsavelProdutoServico;
import br.gov.pa.sefa.rh.*;
import br.gov.pa.sefa.validacao.excecoes.ValidacaoException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class FeatureFlagServicoTest {

    FeatureFlagServico featureFlagServico;

    private final FeatureFlagRepositorio repositorio = mock(FeatureFlagRepositorio.class);

    private final ResponsavelProdutoServico responsavelProdutoServico = mock(ResponsavelProdutoServico.class);

    private final ContextoServico contextoServico = mock(ContextoServico.class);

    private final RhServico rhServico = mock(RhServico.class);

    Pageable pageable = PageRequest.of(0, 10);

    @BeforeEach
    public void setUp() {
        this.featureFlagServico = new FeatureFlagServico(repositorio, responsavelProdutoServico, contextoServico, rhServico);
    }

    @Test
    @DisplayName("Deve buscar a feature")
    void buscarTest() {
        FeatureFlagFiltroDTO filtroDto = new FeatureFlagFiltroDTO();
        when(repositorio.findAll(any(Specification.class), any(Pageable.class))).thenReturn(Page.empty());
        List<FeatureFlag> featureFlags = featureFlagServico.buscar(filtroDto, pageable);
        assertNotNull(featureFlags);
    }

    @Test
    @DisplayName("Deve salvar a feature")
    void salvarTest() {

        String matricula = "0591520201";

        LotacaoResumidaDTO lotacaoResumidaDTO = new LotacaoResumidaDTO();
        lotacaoResumidaDTO.setId(1);
        lotacaoResumidaDTO.setNome("teste lotacao");
        lotacaoResumidaDTO.setSigla("CERAT");
        lotacaoResumidaDTO.setTipo(TipoLotacao.DIRETORIA);

        VinculoFuncionarioDTO vinculoFuncionarioDTO = new VinculoFuncionarioDTO();
        vinculoFuncionarioDTO.setId(1);
        vinculoFuncionarioDTO.setLotacao(lotacaoResumidaDTO);

        List<VinculoFuncionarioDTO> vinculoFuncionarioDTOList = new ArrayList<>();
        vinculoFuncionarioDTOList.add(vinculoFuncionarioDTO);

        RhApiResponseDTO rhApiResponseDTO = new RhApiResponseDTO();
        rhApiResponseDTO.setUsuarioLDAP("teste.teste");
        rhApiResponseDTO.setMatricula(matricula);
        rhApiResponseDTO.setNome("teste do teste");
        rhApiResponseDTO.setEmail("teste@test.com");
        rhApiResponseDTO.setSexo(Sexo.MASCULINO);
        rhApiResponseDTO.setDataNascimento(new Date());
        rhApiResponseDTO.setNumeroDocumento("123465789");
        rhApiResponseDTO.setTipoColaborador(TipoColaborador.SERVIDOR_PUBLICO);
        rhApiResponseDTO.setTipoDocumento(TipoDocumento.CPF);
        rhApiResponseDTO.setVinculos(vinculoFuncionarioDTOList);

        FeatureFlag featureFlag = new FeatureFlag();
        when(repositorio.save(any(FeatureFlag.class))).thenReturn(featureFlag);

        when(rhServico.consultarServidorMatricula(rhApiResponseDTO.getMatricula())).thenReturn(rhApiResponseDTO);

        FeatureFlag result = featureFlagServico.salvar(featureFlag, "0591520201");
        assertEquals(featureFlag.getId(), result.getId());
        assertEquals(featureFlag.getNomeFeature(), result.getNomeFeature());
        assertEquals(featureFlag.getDataRegistro(), result.getDataRegistro());
        assertEquals(featureFlag.getNomeUsuarioRegistro(), result.getNomeUsuarioRegistro());
        assertEquals(featureFlag.getDescricaoFeature(), result.getDescricaoFeature());
        assertEquals(featureFlag.getContexto(), result.getContexto());
        assertEquals(featureFlag.getDataFimFeature(), result.getDataFimFeature());
        assertEquals(featureFlag.getDataInicioFeature(), result.getDataInicioFeature());
        assertEquals(featureFlag.getStatus(), result.getStatus());
    }

    @Test
    @DisplayName("Deve lançar erro de permissão ao salvar a feature")
    void salvarExceptionTest() {

        String matricula = "0591520201";

        LotacaoResumidaDTO lotacaoResumidaDTO = new LotacaoResumidaDTO();
        lotacaoResumidaDTO.setTipo(TipoLotacao.CELULA);

        VinculoFuncionarioDTO vinculoFuncionarioDTO = new VinculoFuncionarioDTO();
        vinculoFuncionarioDTO.setId(1);
        vinculoFuncionarioDTO.setLotacao(lotacaoResumidaDTO);

        List<VinculoFuncionarioDTO> vinculoFuncionarioDTOList = new ArrayList<>();
        vinculoFuncionarioDTOList.add(vinculoFuncionarioDTO);

        RhApiResponseDTO rhApiResponseDTO = new RhApiResponseDTO();
        rhApiResponseDTO.setUsuarioLDAP("teste.teste");
        rhApiResponseDTO.setMatricula(matricula);
        rhApiResponseDTO.setNome("teste do teste");
        rhApiResponseDTO.setEmail("teste@test.com");
        rhApiResponseDTO.setSexo(Sexo.MASCULINO);
        rhApiResponseDTO.setDataNascimento(new Date());
        rhApiResponseDTO.setNumeroDocumento("123465789");
        rhApiResponseDTO.setTipoColaborador(TipoColaborador.SERVIDOR_PUBLICO);
        rhApiResponseDTO.setTipoDocumento(TipoDocumento.CPF);
        rhApiResponseDTO.setVinculos(vinculoFuncionarioDTOList);

        FeatureFlag featureFlag = new FeatureFlag();

        when(rhServico.consultarServidorMatricula(rhApiResponseDTO.getMatricula())).thenReturn(rhApiResponseDTO);

        assertThrows(ValidacaoException.class, () -> featureFlagServico.salvar(featureFlag, "0591520201"));
    }

    @Test
    @DisplayName("Deve deletar a feature")
    void deletarTest() {
        Integer idFeature = 1;
        featureFlagServico.deletar(idFeature);
        verify(repositorio, times(1)).deleteById(idFeature);
    }

    @Test
    @DisplayName("Deve atualizar a feature")
    void atualizarTest() {
        Integer idFeature = 1;
        AtualizacaoFeatureFlagDTO featureDTO = new AtualizacaoFeatureFlagDTO();
        featureDTO.setNomeFeature("Nova Feature");
        featureDTO.setStatus(1);
        featureDTO.setDescricaoFeature("Descrição atualizada");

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
        featureFlag.setNomeFeature("Feature Antiga");
        featureFlag.setStatus(0);
        featureFlag.setDescricaoFeature("Descrição Antiga");
        featureFlag.setDataInicioFeature(new Date());
        featureFlag.setDataFimFeature(new Date());
        featureFlag.setContexto(contexto);

        when(repositorio.findAll(any(Specification.class), any(Pageable.class)))
            .thenReturn(new PageImpl<>(List.of(featureFlag)));

        FeatureFlag featureFlagAtualizado = new FeatureFlag();
        featureFlagAtualizado.setId(1);
        featureFlagAtualizado.setNomeFeature("Nova Feature");
        featureFlagAtualizado.setStatus(1);
        featureFlagAtualizado.setDescricaoFeature("Descrição atualizada");

        when(repositorio.save(any(FeatureFlag.class))).thenReturn(featureFlagAtualizado);

        List<FeatureFlag> resultado = featureFlagServico.atualizar(idFeature, featureDTO);

        assertNotNull(resultado);
        assertEquals(1, resultado.size());
        assertEquals("Nova Feature", resultado.get(0).getNomeFeature());
        assertEquals(1, resultado.get(0).getStatus());
        assertEquals("Descrição atualizada", resultado.get(0).getDescricaoFeature());
    }

    @Test
    @DisplayName("Deve buscar todas as features a partir de uma matricula")
    void buscarTodosTest() {

        String matricula = "0591520201";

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
        responsavelProduto.setMatricula(Long.valueOf(matricula));
        responsavelProduto.setIdProduto(produto1);

        List<ResponsavelProduto> responsavelProdutos = new ArrayList<>();
        responsavelProdutos.add(responsavelProduto);

        Produto produto = new Produto();
        produto.setId(1);
        produto.setNomeProduto("Nome teste produto");
        produto.setResponsavelProduto(responsavelProdutos);

        Contexto contexto = new Contexto();
        contexto.setId(1);
        contexto.setProduto(produto);
        contexto.setNomeContexto("Teste");
        List<Contexto> contextos = List.of(contexto);

        FeatureFlag featureFlag = new FeatureFlag();
        featureFlag.setId(1);
        featureFlag.setNomeFeature("Nova Feature");
        featureFlag.setStatus(1);
        featureFlag.setDescricaoFeature("Descrição atualizada");
        featureFlag.setContexto(contexto);
        List<FeatureFlag> featureFlags = List.of(featureFlag);

        LotacaoResumidaDTO lotacaoResumidaDTO = new LotacaoResumidaDTO();
        lotacaoResumidaDTO.setId(1);
        lotacaoResumidaDTO.setNome("teste lotacao");
        lotacaoResumidaDTO.setSigla("CERAT");
        lotacaoResumidaDTO.setTipo(TipoLotacao.CELULA);

        VinculoFuncionarioDTO vinculoFuncionarioDTO = new VinculoFuncionarioDTO();
        vinculoFuncionarioDTO.setId(1);
        vinculoFuncionarioDTO.setLotacao(lotacaoResumidaDTO);

        List<VinculoFuncionarioDTO> vinculoFuncionarioDTOList = new ArrayList<>();
        vinculoFuncionarioDTOList.add(vinculoFuncionarioDTO);

        RhApiResponseDTO rhApiResponseDTO = new RhApiResponseDTO();
        rhApiResponseDTO.setUsuarioLDAP("teste.teste");
        rhApiResponseDTO.setMatricula(matricula);
        rhApiResponseDTO.setNome("teste do teste");
        rhApiResponseDTO.setEmail("teste@test.com");
        rhApiResponseDTO.setSexo(Sexo.MASCULINO);
        rhApiResponseDTO.setDataNascimento(new Date());
        rhApiResponseDTO.setNumeroDocumento("123465789");
        rhApiResponseDTO.setTipoColaborador(TipoColaborador.SERVIDOR_PUBLICO);
        rhApiResponseDTO.setTipoDocumento(TipoDocumento.CPF);
        rhApiResponseDTO.setVinculos(vinculoFuncionarioDTOList);

        when(rhServico.consultarServidorMatricula(rhApiResponseDTO.getMatricula())).thenReturn(rhApiResponseDTO);

        when(responsavelProdutoServico.buscar(any(ResponsavelProdutoFiltroDTO.class))).thenReturn(responsavelProdutos);
        when(repositorio.findByContexto(contexto)).thenReturn(featureFlags);

        ArgumentCaptor<Produto> produtoCaptor = ArgumentCaptor.forClass(Produto.class);
        when(contextoServico.buscarContextoByProduto(produtoCaptor.capture())).thenReturn(contextos);

        List<FeatureFlag> resultado = featureFlagServico.buscarTodos(matricula);

        assertNotNull(resultado);
        assertEquals(1, resultado.size());
        assertEquals(featureFlag, resultado.get(0));

        verify(responsavelProdutoServico).buscar(any(ResponsavelProdutoFiltroDTO.class));
        verify(contextoServico).buscarContextoByProduto(produtoCaptor.capture());
        verify(repositorio).findByContexto(contexto);

        Produto produtoCapturado = produtoCaptor.getValue();

        assertEquals(produto.getId(), produtoCapturado.getId());
        assertEquals(produto.getNomeProduto(), produtoCapturado.getNomeProduto());
    }

    @Test
    @DisplayName("Deve buscar todas as features")
    void buscarTodosDiretoriaTest() {

        String matricula = "0591520201";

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
        responsavelProduto.setMatricula(Long.valueOf(matricula));
        responsavelProduto.setIdProduto(produto1);

        List<ResponsavelProduto> responsavelProdutos = new ArrayList<>();
        responsavelProdutos.add(responsavelProduto);

        Produto produto = new Produto();
        produto.setId(1);
        produto.setNomeProduto("Nome teste produto");
        produto.setResponsavelProduto(responsavelProdutos);

        Contexto contexto = new Contexto();
        contexto.setId(1);
        contexto.setProduto(produto);
        contexto.setNomeContexto("Teste");

        FeatureFlag featureFlag = new FeatureFlag();
        featureFlag.setId(1);
        featureFlag.setNomeFeature("Nova Feature");
        featureFlag.setStatus(1);
        featureFlag.setDescricaoFeature("Descrição atualizada");
        featureFlag.setContexto(contexto);
        List<FeatureFlag> featureFlags = List.of(featureFlag);

        LotacaoResumidaDTO lotacaoResumidaDTO = new LotacaoResumidaDTO();
        lotacaoResumidaDTO.setId(1);
        lotacaoResumidaDTO.setNome("teste lotacao");
        lotacaoResumidaDTO.setSigla("CERAT");
        lotacaoResumidaDTO.setTipo(TipoLotacao.DIRETORIA);

        VinculoFuncionarioDTO vinculoFuncionarioDTO = new VinculoFuncionarioDTO();
        vinculoFuncionarioDTO.setId(1);
        vinculoFuncionarioDTO.setLotacao(lotacaoResumidaDTO);

        List<VinculoFuncionarioDTO> vinculoFuncionarioDTOList = new ArrayList<>();
        vinculoFuncionarioDTOList.add(vinculoFuncionarioDTO);

        RhApiResponseDTO rhApiResponseDTO = new RhApiResponseDTO();
        rhApiResponseDTO.setUsuarioLDAP("teste.teste");
        rhApiResponseDTO.setMatricula(matricula);
        rhApiResponseDTO.setNome("teste do teste");
        rhApiResponseDTO.setEmail("teste@test.com");
        rhApiResponseDTO.setSexo(Sexo.MASCULINO);
        rhApiResponseDTO.setDataNascimento(new Date());
        rhApiResponseDTO.setNumeroDocumento("123465789");
        rhApiResponseDTO.setTipoColaborador(TipoColaborador.SERVIDOR_PUBLICO);
        rhApiResponseDTO.setTipoDocumento(TipoDocumento.CPF);
        rhApiResponseDTO.setVinculos(vinculoFuncionarioDTOList);

        when(rhServico.consultarServidorMatricula(rhApiResponseDTO.getMatricula())).thenReturn(rhApiResponseDTO);
        when(repositorio.findAll()).thenReturn(featureFlags);

        List<FeatureFlag> resultado = featureFlagServico.buscarTodos(matricula);

        assertNotNull(resultado);
        assertEquals(1, resultado.size());

        verify(repositorio).findAll();
    }

    @Test
    @DisplayName("Deve checar a permissao do usuário")
    void checkPermissao_True_Test() {
        String matricula = "0591520201";

        LotacaoResumidaDTO lotacaoResumidaDTO = new LotacaoResumidaDTO();
        lotacaoResumidaDTO.setId(1);
        lotacaoResumidaDTO.setNome("teste lotacao");
        lotacaoResumidaDTO.setSigla("CERAT");
        lotacaoResumidaDTO.setTipo(TipoLotacao.DIRETORIA);

        VinculoFuncionarioDTO vinculoFuncionarioDTO = new VinculoFuncionarioDTO();
        vinculoFuncionarioDTO.setId(1);
        vinculoFuncionarioDTO.setLotacao(lotacaoResumidaDTO);

        List<VinculoFuncionarioDTO> vinculoFuncionarioDTOList = new ArrayList<>();
        vinculoFuncionarioDTOList.add(vinculoFuncionarioDTO);

        RhApiResponseDTO rhApiResponseDTO = new RhApiResponseDTO();
        rhApiResponseDTO.setUsuarioLDAP("teste.teste");
        rhApiResponseDTO.setMatricula(matricula);
        rhApiResponseDTO.setNome("teste do teste");
        rhApiResponseDTO.setEmail("teste@test.com");
        rhApiResponseDTO.setSexo(Sexo.MASCULINO);
        rhApiResponseDTO.setDataNascimento(new Date());
        rhApiResponseDTO.setNumeroDocumento("123465789");
        rhApiResponseDTO.setTipoColaborador(TipoColaborador.SERVIDOR_PUBLICO);
        rhApiResponseDTO.setTipoDocumento(TipoDocumento.CPF);
        rhApiResponseDTO.setVinculos(vinculoFuncionarioDTOList);

        when(rhServico.consultarServidorMatricula(rhApiResponseDTO.getMatricula())).thenReturn(rhApiResponseDTO);

        boolean resultado = featureFlagServico.checkPermissao(matricula);

        assertTrue(resultado);
    }

    @Test
    @DisplayName("Deve checar a permissao do usuário")
    void checkPermissao_False_Test() {
        String matricula = "0591520201";

        LotacaoResumidaDTO lotacaoResumidaDTO = new LotacaoResumidaDTO();
        lotacaoResumidaDTO.setId(1);
        lotacaoResumidaDTO.setNome("teste lotacao");
        lotacaoResumidaDTO.setSigla("CERAT");
        lotacaoResumidaDTO.setTipo(TipoLotacao.CELULA);

        VinculoFuncionarioDTO vinculoFuncionarioDTO = new VinculoFuncionarioDTO();
        vinculoFuncionarioDTO.setId(1);
        vinculoFuncionarioDTO.setLotacao(lotacaoResumidaDTO);

        List<VinculoFuncionarioDTO> vinculoFuncionarioDTOList = new ArrayList<>();
        vinculoFuncionarioDTOList.add(vinculoFuncionarioDTO);

        RhApiResponseDTO rhApiResponseDTO = new RhApiResponseDTO();
        rhApiResponseDTO.setUsuarioLDAP("teste.teste");
        rhApiResponseDTO.setMatricula(matricula);
        rhApiResponseDTO.setNome("teste do teste");
        rhApiResponseDTO.setEmail("teste@test.com");
        rhApiResponseDTO.setSexo(Sexo.MASCULINO);
        rhApiResponseDTO.setDataNascimento(new Date());
        rhApiResponseDTO.setNumeroDocumento("123465789");
        rhApiResponseDTO.setTipoColaborador(TipoColaborador.SERVIDOR_PUBLICO);
        rhApiResponseDTO.setTipoDocumento(TipoDocumento.CPF);
        rhApiResponseDTO.setVinculos(vinculoFuncionarioDTOList);

        when(rhServico.consultarServidorMatricula(rhApiResponseDTO.getMatricula())).thenReturn(rhApiResponseDTO);

        boolean resultado = featureFlagServico.checkPermissao(matricula);

        assertFalse(resultado);
    }
}
