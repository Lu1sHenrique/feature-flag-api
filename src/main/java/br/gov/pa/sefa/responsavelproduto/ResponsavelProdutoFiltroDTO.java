package br.gov.pa.sefa.responsavelproduto;

import io.swagger.v3.oas.annotations.media.Schema;

public class ResponsavelProdutoFiltroDTO {
    @Schema(description = "Matricula do usuário responsavel pelo produto", example = "9287568888")
    private Long matriculaUsuarioResponsavel;

    public Long getMatriculaUsuarioResponsavel() {
        return matriculaUsuarioResponsavel;
    }

    public void setMatriculaUsuarioResponsavel(Long matriculaUsuarioResponsavel) {
        this.matriculaUsuarioResponsavel = matriculaUsuarioResponsavel;
    }
}
