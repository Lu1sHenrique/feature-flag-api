package br.gov.pa.sefa.featureflag;

import br.gov.pa.sefa.contexto.Contexto;
import br.gov.pa.sefa.contexto.ContextoConversor;
import br.gov.pa.sefa.contexto.ContextoServico;
import br.gov.pa.sefa.rh.RhServico;
import br.gov.pa.sefa.validacao.excecoes.ValidacaoException;
import org.springframework.stereotype.Service;

import java.util.Date;

import static br.gov.pa.sefa.utils.ConversorUtils.*;
import static br.gov.pa.sefa.utils.Validador.isDatasValidas;

@Service
public class FeatureFlagConversor {

    private final ContextoServico contextoServico;

    private final RhServico rhServico;

    public FeatureFlagConversor(ContextoServico contextoServico, RhServico rhServico) {
        this.contextoServico = contextoServico;
        this.rhServico = rhServico;
    }

    public FeatureFlag toEntity(FeatureFlagRequestDTO featureFlagRequestDTO, String matricula) {

        if (!isDatasValidas(stringToLocalDate(featureFlagRequestDTO.getDataInicioFeature()), stringToLocalDate(featureFlagRequestDTO.getDataFimFeature()))) {
            throw new ValidacaoException("A data inicio não pode ser menor que a data atual e não pode ser maior que a data fim");
        }

        Contexto contexto = contextoServico.buscar(featureFlagRequestDTO.getIdContexto());
        FeatureFlag flag = new FeatureFlag();
        flag.setDataFimFeature(stringToDate(featureFlagRequestDTO.getDataFimFeature()));
        flag.setDataInicioFeature(stringToDate(featureFlagRequestDTO.getDataInicioFeature()));
        flag.setDataRegistro(new Date());
        flag.setContexto(contexto);
        flag.setNomeFeature(contexto.getProduto().getNomeProduto() + "." + contexto.getNomeContexto() + "." + featureFlagRequestDTO.getNomeFeature());
        flag.setDescricaoFeature(featureFlagRequestDTO.getDescricaoFeature());
        flag.setNomeUsuarioRegistro(rhServico.consultarServidorMatricula(matricula).getUsuarioLDAP());
        return flag;
    }

    public FeatureFlagDTO toDTO(FeatureFlag featureFlag) {
        return new FeatureFlagDTO(
                featureFlag.getId(),
                featureFlag.getNomeFeature(),
                featureFlag.getStatus(),
                dateToString(featureFlag.getDataRegistro()),
                featureFlag.getNomeUsuarioRegistro(),
                dateToString(featureFlag.getDataInicioFeature()),
                dateToString(featureFlag.getDataFimFeature()),
                featureFlag.getDescricaoFeature(),
                ContextoConversor.toDTO(featureFlag.getContexto())
        );
    }
}
