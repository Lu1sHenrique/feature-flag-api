package br.gov.pa.sefa.contexto;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import static org.springframework.http.ResponseEntity.ok;

@RestController
@RequestMapping("contexto")
public class ContextoRecurso {

    private final ContextoServico contextoServico;

    public ContextoRecurso(ContextoServico contextoServico) {
        this.contextoServico = contextoServico;
    }

    @GetMapping
    public ResponseEntity<List<ContextoDTO>> buscarTodos() {
        return ok(contextoServico.buscarTodos().stream().map(ContextoConversor::toDTO).toList());
    }
}
