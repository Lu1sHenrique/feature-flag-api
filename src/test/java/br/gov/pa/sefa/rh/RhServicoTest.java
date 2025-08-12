package br.gov.pa.sefa.rh;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class RhServicoTest {

    private RhServico rhServico;

    private final RhClienteApi rhClienteApi = mock(RhClienteApi.class);

    @BeforeEach
    public void setUp() {
        this.rhServico = new RhServico(rhClienteApi);
    }

    @Test
    @DisplayName("Deve consultar as informações de um servidor a partir da matrícula")
    void consultarServidorMatriculaTest() {

        LotacaoResumidaDTO lotacaoResumidaDTO = new LotacaoResumidaDTO();
        lotacaoResumidaDTO.setId(1);
        lotacaoResumidaDTO.setNome("teste lotacao");
        lotacaoResumidaDTO.setSigla("CERAT");
        lotacaoResumidaDTO.setTipo(TipoLotacao.CERAT);

        VinculoFuncionarioDTO vinculoFuncionarioDTO = new VinculoFuncionarioDTO();
        vinculoFuncionarioDTO.setId(1);
        vinculoFuncionarioDTO.setLotacao(lotacaoResumidaDTO);

        List<VinculoFuncionarioDTO> vinculoFuncionarioDTOList = new ArrayList<>();
        vinculoFuncionarioDTOList.add(vinculoFuncionarioDTO);

        RhApiResponseDTO rhApiResponseDTO = new RhApiResponseDTO();
        rhApiResponseDTO.setUsuarioLDAP("teste.teste");
        rhApiResponseDTO.setMatricula("05915202");
        rhApiResponseDTO.setNome("teste do teste");
        rhApiResponseDTO.setEmail("teste@test.com");
        rhApiResponseDTO.setSexo(Sexo.MASCULINO);
        rhApiResponseDTO.setDataNascimento(new Date());
        rhApiResponseDTO.setNumeroDocumento("123465789");
        rhApiResponseDTO.setTipoColaborador(TipoColaborador.SERVIDOR_PUBLICO);
        rhApiResponseDTO.setTipoDocumento(TipoDocumento.CPF);
        rhApiResponseDTO.setVinculos(vinculoFuncionarioDTOList);

        when(rhClienteApi.consultarServidorMatricula(rhApiResponseDTO.getMatricula())).thenReturn(rhApiResponseDTO);

        RhApiResponseDTO result = rhServico.consultarServidorMatricula("0591520201");
        assertNotNull(result);
        assertEquals(rhApiResponseDTO.getUsuarioLDAP(), result.getUsuarioLDAP());
        assertEquals(rhApiResponseDTO.getMatricula(), result.getMatricula());
        assertEquals(rhApiResponseDTO.getEmail(), result.getEmail());
        assertEquals(rhApiResponseDTO.getNome(), result.getNome());
        assertEquals(rhApiResponseDTO.getDataNascimento(), result.getDataNascimento());
        assertEquals(rhApiResponseDTO.getNumeroDocumento(), result.getNumeroDocumento());
        assertEquals(rhApiResponseDTO.getSexo(), Sexo.fromCodigo(result.getSexo().getCodigo()));
        assertEquals(rhApiResponseDTO.getVinculos(), result.getVinculos());
        assertEquals(rhApiResponseDTO.getVinculos().get(0).getId(), result.getVinculos().get(0).getId());
        assertEquals(rhApiResponseDTO.getVinculos().get(0).getLotacao().getId(), result.getVinculos().get(0).getLotacao().getId());
        assertEquals(rhApiResponseDTO.getVinculos().get(0).getLotacao().getNome(), result.getVinculos().get(0).getLotacao().getNome());
        assertEquals(rhApiResponseDTO.getVinculos().get(0).getLotacao().getSigla(), result.getVinculos().get(0).getLotacao().getSigla());
        assertEquals(rhApiResponseDTO.getVinculos().get(0).getLotacao().getTipo(), result.getVinculos().get(0).getLotacao().getTipo());
        assertEquals(rhApiResponseDTO.getTipoColaborador(), TipoColaborador.fromCodigo(result.getTipoColaborador().getCodigo()));
        assertEquals(rhApiResponseDTO.getTipoDocumento(), TipoDocumento.fromCodigo(result.getTipoDocumento().getCodigo()));
    }
}
