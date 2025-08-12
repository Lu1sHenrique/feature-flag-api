package br.gov.pa.sefa.responsavelproduto;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.data.jpa.domain.Specification;

import static br.gov.pa.sefa.responsavelproduto.ResponsavelProdutoEspecificacao.buscarMatricula;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;

class ResponsavelProdutoEspecificacaoTest {

    ResponsavelProdutoFiltroDTO filtroDTO;

    CriteriaBuilder criteriaBuilder = mock(CriteriaBuilder.class);

    Root<ResponsavelProduto> root = mock(Root.class);
    CriteriaQuery<?> query = mock(CriteriaQuery.class);

    @BeforeEach
    void setUp() {
        filtroDTO = new ResponsavelProdutoFiltroDTO();
    }

    @Test
    void buscarMatriculaTest() {
        filtroDTO.setMatriculaUsuarioResponsavel(132L);
        Specification<ResponsavelProduto> responsavelProdutoSpecification = buscarMatricula(filtroDTO);
        Predicate produtoSpecificationPredicate = responsavelProdutoSpecification.toPredicate(root, query, criteriaBuilder);
        assertEquals(criteriaBuilder.conjunction(), produtoSpecificationPredicate);
    }

    @Test
    void buscarMatriculaNulaTest() {
        Specification<ResponsavelProduto> responsavelProdutoSpecification = buscarMatricula(filtroDTO);
        Predicate produtoSpecificationPredicate = responsavelProdutoSpecification.toPredicate(root, query, criteriaBuilder);
        assertEquals(criteriaBuilder.conjunction(), produtoSpecificationPredicate);
    }
}
