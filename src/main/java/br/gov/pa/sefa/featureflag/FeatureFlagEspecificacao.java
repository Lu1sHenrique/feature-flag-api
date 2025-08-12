package br.gov.pa.sefa.featureflag;

import org.springframework.data.jpa.domain.Specification;

import java.util.Objects;

public class FeatureFlagEspecificacao {

    private FeatureFlagEspecificacao() {
    }

    public static Specification<FeatureFlag> buscarIdFeature(FeatureFlagFiltroDTO filtroDto) {
        return (root, query, criteriaBuilder) -> {
            if (Objects.nonNull(filtroDto.getIdFeature())) {
                return criteriaBuilder.equal(root.get("id"),
                        filtroDto.getIdFeature());
            }
            return criteriaBuilder.conjunction();
        };
    }

    public static Specification<FeatureFlag> buscarNomeFeature(FeatureFlagFiltroDTO filtroDto) {
        return (root, query, criteriaBuilder) -> {
            if (Objects.nonNull(filtroDto.getNomeFeature())) {
                return criteriaBuilder.equal(root.get("nomeFeature"),
                        filtroDto.getNomeFeature());
            }
            return criteriaBuilder.conjunction();
        };
    }

    public static Specification<FeatureFlag> buscarStatusFeature(FeatureFlagFiltroDTO filtroDto) {
        return (root, query, criteriaBuilder) -> {
            if (Objects.nonNull(filtroDto.getStatus())) {
                return criteriaBuilder.equal(root.get("status"),
                        filtroDto.getStatus());
            }
            return criteriaBuilder.conjunction();
        };
    }

    public static Specification<FeatureFlag> buscarDataRegistro(FeatureFlagFiltroDTO filtroDto) {
        return (root, query, criteriaBuilder) -> {
            if (Objects.nonNull(filtroDto.getDataRegistro())) {
                return criteriaBuilder.equal(root.get("dataRegistro"),
                        filtroDto.getDataRegistro());
            }
            return criteriaBuilder.conjunction();
        };
    }

    public static Specification<FeatureFlag> buscarNomeUsuarioRegistro(FeatureFlagFiltroDTO filtroDto) {
        return (root, query, criteriaBuilder) -> {
            if (Objects.nonNull(filtroDto.getNomeUsuarioRegistro())) {
                return criteriaBuilder.equal(root.get("nomeUsuarioRegistro"),
                        filtroDto.getNomeUsuarioRegistro());
            }
            return criteriaBuilder.conjunction();
        };
    }
}
