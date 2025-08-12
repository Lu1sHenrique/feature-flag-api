package br.gov.pa.sefa.featureflag;

import br.gov.pa.sefa.contexto.ContextoDTO;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

@Getter
@AllArgsConstructor
@EqualsAndHashCode
@ToString
public class FeatureFlagDTO {
    private final Integer id;
    private final String nomeFeature;
    private final Integer status;
    private final String dataRegistro;
    private final String nomeUsuarioRegistro;
    private final String dataInicioFeature;
    private final String dataFimFeature;
    private final String descricaoFeature;
    private final ContextoDTO contexto;
}
