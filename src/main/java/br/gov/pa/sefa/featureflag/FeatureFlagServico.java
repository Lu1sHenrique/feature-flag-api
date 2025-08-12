package br.gov.pa.sefa.featureflag;

import br.gov.pa.sefa.contexto.Contexto;
import br.gov.pa.sefa.contexto.ContextoServico;
import br.gov.pa.sefa.responsavelproduto.ResponsavelProduto;
import br.gov.pa.sefa.responsavelproduto.ResponsavelProdutoFiltroDTO;
import br.gov.pa.sefa.responsavelproduto.ResponsavelProdutoServico;
import br.gov.pa.sefa.rh.RhApiResponseDTO;
import br.gov.pa.sefa.rh.RhServico;
import br.gov.pa.sefa.rh.VinculoFuncionarioDTO;
import br.gov.pa.sefa.validacao.excecoes.ValidacaoException;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

import static br.gov.pa.sefa.featureflag.FeatureFlagEspecificacao.*;

@Service
public class FeatureFlagServico {

    private final FeatureFlagRepositorio repositorio;

    private final ResponsavelProdutoServico responsavelProdutoServico;

    private final ContextoServico contextoServico;

    private final RhServico rhServico;

    public FeatureFlagServico(FeatureFlagRepositorio repositorio, ResponsavelProdutoServico responsavelProdutoServico, ContextoServico contextoServico, RhServico rhServico) {
        this.repositorio = repositorio;
        this.responsavelProdutoServico = responsavelProdutoServico;
        this.contextoServico = contextoServico;
        this.rhServico = rhServico;
    }

    public List<FeatureFlag> buscar(FeatureFlagFiltroDTO filtroDto, Pageable pageable) {
        return Optional.of(
                repositorio.findAll(buscarIdFeature(filtroDto)
                    .and(buscarNomeFeature(filtroDto))
                    .and(buscarStatusFeature(filtroDto))
                    .and(buscarDataRegistro(filtroDto)
                        .and(buscarNomeUsuarioRegistro(filtroDto))), pageable).toList())
            .orElseThrow(() -> new ValidacaoException("Feature não encontrada"));
    }

    public List<FeatureFlag> buscarTodos(String matricula) {
        RhApiResponseDTO rhApiResponseDTO = rhServico.consultarServidorMatricula(matricula);
        List<FeatureFlag> featureFlags = new ArrayList<>();

        for (VinculoFuncionarioDTO vinculoFuncionarioDTO : rhApiResponseDTO.getVinculos()) {
            if (vinculoFuncionarioDTO.getLotacao().getTipo().getCodigo().equals(0)) {
                return repositorio.findAll();
            }
            ResponsavelProdutoFiltroDTO responsavelProdutoFiltroDTO = new ResponsavelProdutoFiltroDTO();
            responsavelProdutoFiltroDTO.setMatriculaUsuarioResponsavel(Long.valueOf(matricula.substring(0, matricula.length() - 2)));
            List<ResponsavelProduto> responsavelProdutos = responsavelProdutoServico.buscar(responsavelProdutoFiltroDTO);

            responsavelProdutos.stream()
                .flatMap(responsavelProduto -> {
                    List<Contexto> contextos = contextoServico.buscarContextoByProduto(responsavelProduto.getIdProduto());
                    return contextos.stream().flatMap(contexto -> repositorio.findByContexto(contexto).stream());
                }).forEach(featureFlags::add);
        }
        return featureFlags;
    }

    public FeatureFlag salvar(FeatureFlag featureFlag, String matricula) {
        RhApiResponseDTO rhApiResponseDTO = rhServico.consultarServidorMatricula(matricula);

        boolean temPermissao = false;

        for (VinculoFuncionarioDTO vinculoFuncionarioDTO : rhApiResponseDTO.getVinculos()) {
            if (Objects.equals(vinculoFuncionarioDTO.getLotacao().getTipo().getCodigo(), 0)) {
                featureFlag.setStatus(0);
                temPermissao = true;
                break;
            }
        }

        if (!temPermissao) {
            throw new ValidacaoException("Usuário não possui permissão para salvar a feature");
        }

        return repositorio.save(featureFlag);
    }

    public boolean checkPermissao(String matricula) {
        RhApiResponseDTO rhApiResponseDTO = rhServico.consultarServidorMatricula(matricula);

        boolean temPermissao = false;

        for (VinculoFuncionarioDTO vinculoFuncionarioDTO : rhApiResponseDTO.getVinculos()) {
            if (Objects.equals(vinculoFuncionarioDTO.getLotacao().getTipo().getCodigo(), 0)) {
                temPermissao = true;
                break;
            }
        }

        return temPermissao;
    }


    public void deletar(Integer idFeature) {
        repositorio.deleteById(idFeature);
    }

    public List<FeatureFlag> atualizar(Integer idFeature, AtualizacaoFeatureFlagDTO feature) {
        Pageable pageable = PageRequest.of(0, 20);
        FeatureFlagFiltroDTO featureFlagFiltroDTO = new FeatureFlagFiltroDTO();
        featureFlagFiltroDTO.setIdFeature(idFeature);


        return this.buscar(featureFlagFiltroDTO, pageable).stream().map(featureFlag -> {
            FeatureFlag featureFlagAtualizado = new FeatureFlag();
            featureFlagAtualizado.setId(featureFlag.getId());
            featureFlagAtualizado.setNomeFeature(Optional.of(featureFlag.getContexto().getProduto().getNomeProduto() + "." + featureFlag.getContexto().getNomeContexto() + "." + feature.getNomeFeature()).orElse(featureFlag.getNomeFeature()));
            featureFlagAtualizado.setStatus(Optional.ofNullable(feature.getStatus()).orElse(featureFlag.getStatus()));
            featureFlagAtualizado.setDescricaoFeature(Optional.ofNullable(feature.getDescricaoFeature()).orElse(featureFlag.getDescricaoFeature()));
            featureFlagAtualizado.setDataFimFeature(featureFlag.getDataFimFeature());
            featureFlagAtualizado.setDataInicioFeature(featureFlag.getDataInicioFeature());
            featureFlagAtualizado.setDataRegistro(featureFlag.getDataRegistro());
            featureFlagAtualizado.setContexto(featureFlag.getContexto());
            featureFlagAtualizado.setNomeUsuarioRegistro(featureFlag.getNomeUsuarioRegistro());
            return repositorio.save(featureFlagAtualizado);
        }).toList();
    }
}
