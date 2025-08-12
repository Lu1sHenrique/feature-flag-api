package br.gov.pa.sefa.contexto;

import br.gov.pa.sefa.produto.Produto;
import br.gov.pa.sefa.validacao.excecoes.ValidacaoException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ContextoServico {
    private final ContextoRepositorio repositorio;

    public ContextoServico(ContextoRepositorio repositorio) {
        this.repositorio = repositorio;
    }

    public List<Contexto> buscarTodos(){
        return repositorio.findAll();
    }

    public Contexto buscar(Integer id){
        return repositorio.findById(id).orElseThrow(() -> new ValidacaoException("Não foi possivel encontrar contexto para o id: " + id));
    }

    public List<Contexto> buscarContextoByProduto(Produto produto){
        return repositorio.findByProduto(produto);
    }
}
