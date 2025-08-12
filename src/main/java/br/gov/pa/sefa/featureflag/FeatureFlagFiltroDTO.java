package br.gov.pa.sefa.featureflag;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Setter
@Getter
public class FeatureFlagFiltroDTO {

    @Schema(description = "Id da feature", example = "125")
    private Integer idFeature;

    @Schema(description = "Nome da feature", example = "ARRECADACAO.NOVO_DAE")
    private String nomeFeature;

    @Schema(description = "Status da feature", example = "0")
    private Integer status;

    @Schema(description = "Data de registro da feature", example = "21/08/2024")
    @DateTimeFormat(pattern = "dd/MM/yyyy")
    private LocalDate dataRegistro;

    @Schema(description = "Usuário que registrou a feature", example = "usuario.sefa")
    private String nomeUsuarioRegistro;

}
