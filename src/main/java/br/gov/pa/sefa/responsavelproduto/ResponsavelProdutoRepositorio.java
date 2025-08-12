package br.gov.pa.sefa.responsavelproduto;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface ResponsavelProdutoRepositorio extends JpaRepository<ResponsavelProduto, Integer>, JpaSpecificationExecutor<ResponsavelProduto> {
}
