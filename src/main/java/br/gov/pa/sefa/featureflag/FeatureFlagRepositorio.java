package br.gov.pa.sefa.featureflag;

import br.gov.pa.sefa.contexto.Contexto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FeatureFlagRepositorio extends JpaRepository<FeatureFlag, Integer>, JpaSpecificationExecutor<FeatureFlag> {

    @Override
    Page<FeatureFlag> findAll(Specification<FeatureFlag> specification, Pageable pageable);

    List<FeatureFlag> findByContexto(Contexto idProduto);
}
