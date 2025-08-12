package br.gov.pa.sefa.responsavelproduto;

import org.springframework.stereotype.Service;

import java.util.List;

import static br.gov.pa.sefa.responsavelproduto.ResponsavelProdutoEspecificacao.buscarMatricula;

@Service
public class ResponsavelProdutoServico {
    private final ResponsavelProdutoRepositorio repositorio;

    public ResponsavelProdutoServico(ResponsavelProdutoRepositorio repositorio) {
        this.repositorio = repositorio;
    }

    public List<ResponsavelProduto> buscar(ResponsavelProdutoFiltroDTO filtroDTO) {
        return repositorio.findAll(buscarMatricula(filtroDTO));

    }
}
