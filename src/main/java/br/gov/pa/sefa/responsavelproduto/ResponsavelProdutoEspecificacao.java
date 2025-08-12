package br.gov.pa.sefa.responsavelproduto;

import org.springframework.data.jpa.domain.Specification;

import java.util.Objects;

public class ResponsavelProdutoEspecificacao {

    private ResponsavelProdutoEspecificacao() {
    }

    public static Specification<ResponsavelProduto> buscarMatricula(ResponsavelProdutoFiltroDTO filtroDto) {
        return (root, query, criteriaBuilder) -> {
            if (Objects.nonNull(filtroDto.getMatriculaUsuarioResponsavel())) {
                return criteriaBuilder.equal(root.get("matricula"), filtroDto.getMatriculaUsuarioResponsavel());
            }
            return criteriaBuilder.conjunction();
        };
    }
}
