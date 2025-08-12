package br.gov.pa.sefa.produto;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import static org.springframework.http.ResponseEntity.ok;

@RestController
@RequestMapping("produto")
public class ProdutoRecurso {

    private final ProdutoServico produtoServico;

    public ProdutoRecurso(ProdutoServico produtoServico) {
        this.produtoServico = produtoServico;
    }

    @GetMapping
    public ResponseEntity<List<ProdutoDTO>> buscarTodos() {
        return ok(produtoServico.buscarTodos().stream().map(ProdutoConversor::produtoToDTO).toList());
    }
}
