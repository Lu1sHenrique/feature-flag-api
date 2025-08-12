package br.gov.pa.sefa.contexto;

import br.gov.pa.sefa.produto.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ContextoRepositorio extends JpaRepository<Contexto, Integer> {

    List<Contexto> findByProduto(Produto produto);
}
