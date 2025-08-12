package br.gov.pa.sefa.featureflag;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

@Setter
@Getter
public class FeatureFlagRequestDTO {
    private static final String FORMATO_NOME_FEATURE = "^[A-Z_]+$";

    @NotEmpty(message = "O campo deve ser informado!")
    @Pattern(regexp = FORMATO_NOME_FEATURE, message = "Não está no formato esperado!")
    @Schema(description = "Nome da FeatureFlag", example = "FEATURENAME")
    private String nomeFeature;

    @NotEmpty
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd/MM/yyyy")
    @Schema(description = "Data de desativação da feature", example = "21/03/2022")
    private String dataInicioFeature;

    @NotEmpty
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd/MM/yyyy")
    @Schema(description = "Data de desativação da feature", example = "22/03/2022")
    private String dataFimFeature;

    @NotEmpty
    @Schema(description = "Descricao da feature", example = "Feature de teste do swagger")
    private String descricaoFeature;

    @NotNull
    @Schema(description = "ID do contexto no qual a feature pertence", example = "1")
    private Integer idContexto;

}
