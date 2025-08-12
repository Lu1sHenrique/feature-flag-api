package br.gov.pa.sefa.responsavelproduto;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import static org.springframework.http.ResponseEntity.ok;


@RestController
@RequestMapping("responsavel-produto")
public class ResponsavelProdutoRecurso {
    private final ResponsavelProdutoServico servico;

    public ResponsavelProdutoRecurso(ResponsavelProdutoServico servico) {
        this.servico = servico;
    }

    @GetMapping
    public ResponseEntity<List<ResponsavelProdutoDTO>> buscar(ResponsavelProdutoFiltroDTO filtroDTO) {
        return ok(servico.buscar(filtroDTO).stream().map(ResponsavelProdutoConversor::toDTO).toList());
    }
}
