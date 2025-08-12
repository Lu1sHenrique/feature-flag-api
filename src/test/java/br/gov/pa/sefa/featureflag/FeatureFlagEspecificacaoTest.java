package br.gov.pa.sefa.featureflag;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDate;

import static br.gov.pa.sefa.featureflag.FeatureFlagEspecificacao.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;

class FeatureFlagEspecificacaoTest {

    FeatureFlagFiltroDTO filtroDTO;

    CriteriaBuilder criteriaBuilder = mock(CriteriaBuilder.class);

    Root<FeatureFlag> root = mock(Root.class);
    CriteriaQuery<?> query = mock(CriteriaQuery.class);

    @BeforeEach
    void setUp() {
        filtroDTO = new FeatureFlagFiltroDTO();
    }

    @Test
    void buscarIdFeatureTest() {
        filtroDTO.setIdFeature(1);
        Specification<FeatureFlag> specification = buscarIdFeature(filtroDTO);
        Predicate specificationPredicate = specification.toPredicate(root, query, criteriaBuilder);
        assertEquals(criteriaBuilder.conjunction(), specificationPredicate);
    }

    @Test
    void buscarIdFeatureNuloTest() {
        Specification<FeatureFlag> specification = buscarIdFeature(filtroDTO);
        Predicate specificationPredicate = specification.toPredicate(root, query, criteriaBuilder);
        assertEquals(criteriaBuilder.conjunction(), specificationPredicate);
    }

    @Test
    void buscarNomeFeatureTest() {
        filtroDTO.setNomeFeature("Teste");
        Specification<FeatureFlag> specification = buscarNomeFeature(filtroDTO);
        Predicate specificationPredicate = specification.toPredicate(root, query, criteriaBuilder);
        assertEquals(criteriaBuilder.conjunction(), specificationPredicate);
    }

    @Test
    void buscarNomeFeatureNuloTest() {
        Specification<FeatureFlag> specification = buscarNomeFeature(filtroDTO);
        Predicate specificationPredicate = specification.toPredicate(root, query, criteriaBuilder);
        assertEquals(criteriaBuilder.conjunction(), specificationPredicate);
    }

    @Test
    void buscarStatusFeatureTest() {
        filtroDTO.setStatus(1);
        Specification<FeatureFlag> specification = buscarStatusFeature(filtroDTO);
        Predicate specificationPredicate = specification.toPredicate(root, query, criteriaBuilder);
        assertEquals(criteriaBuilder.conjunction(), specificationPredicate);
    }

    @Test
    void buscarStatusFeatureNuloTest() {
        Specification<FeatureFlag> specification = buscarStatusFeature(filtroDTO);
        Predicate specificationPredicate = specification.toPredicate(root, query, criteriaBuilder);
        assertEquals(criteriaBuilder.conjunction(), specificationPredicate);
    }

    @Test
    void buscarDataRegistroTest() {
        filtroDTO.setDataRegistro(LocalDate.now());
        Specification<FeatureFlag> specification = buscarDataRegistro(filtroDTO);
        Predicate specificationPredicate = specification.toPredicate(root, query, criteriaBuilder);
        assertEquals(criteriaBuilder.conjunction(), specificationPredicate);
    }

    @Test
    void buscarDataRegistroNuloTest() {
        Specification<FeatureFlag> specification = buscarDataRegistro(filtroDTO);
        Predicate specificationPredicate = specification.toPredicate(root, query, criteriaBuilder);
        assertEquals(criteriaBuilder.conjunction(), specificationPredicate);
    }

    @Test
    void buscarNomeUsuarioRegistroTest() {
        filtroDTO.setNomeUsuarioRegistro("teste.teste");
        Specification<FeatureFlag> specification = buscarNomeUsuarioRegistro(filtroDTO);
        Predicate specificationPredicate = specification.toPredicate(root, query, criteriaBuilder);
        assertEquals(criteriaBuilder.conjunction(), specificationPredicate);
    }

    @Test
    void buscarNomeUsuarioRegistroNuloTest() {
        Specification<FeatureFlag> specification = buscarNomeUsuarioRegistro(filtroDTO);
        Predicate specificationPredicate = specification.toPredicate(root, query, criteriaBuilder);
        assertEquals(criteriaBuilder.conjunction(), specificationPredicate);
    }
}
