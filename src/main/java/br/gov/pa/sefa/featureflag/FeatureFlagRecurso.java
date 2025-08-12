package br.gov.pa.sefa.featureflag;

import io.swagger.v3.oas.annotations.Parameter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import static org.springframework.http.ResponseEntity.noContent;
import static org.springframework.http.ResponseEntity.ok;

@RestController
@RequestMapping("feature-flag")
public class FeatureFlagRecurso {

    private final FeatureFlagServico servico;

    private final FeatureFlagConversor featureFlagConversor;

    private final String headerMatricula;

    public FeatureFlagRecurso(FeatureFlagServico servico, FeatureFlagConversor featureFlagConversor, @Value(value = "${api-gateway.header-matricula}") String headerMatricula) {
        this.servico = servico;
        this.featureFlagConversor = featureFlagConversor;
        this.headerMatricula = headerMatricula;
    }

    @GetMapping
    @Parameter(name = "page", example = "0", description = "Pagina a ser carregada")
    @Parameter(name = "size", example = "10", description = "Quantidade de registros")
    @Parameter(name = "sort", example = "dataRegistro", description = "Ordenacao dos registros")
    public ResponseEntity<Page<FeatureFlagDTO>> buscar(FeatureFlagFiltroDTO filtroDto, @Parameter(hidden = true) Pageable pageable) {
        return ok(new PageImpl<>(servico.buscar(filtroDto, pageable).stream().map(featureFlagConversor::toDTO).toList()));
    }

    @GetMapping("todos")
    public ResponseEntity<Page<FeatureFlagDTO>> buscarTodos(HttpServletRequest request) {
        String matricula = request.getHeader(headerMatricula);
        return ok(new PageImpl<>(servico.buscarTodos(matricula).stream().map(featureFlagConversor::toDTO).toList()));
    }

    @DeleteMapping("{idFeature}")
    public ResponseEntity<String> excluir(@PathVariable Integer idFeature) {
        servico.deletar(idFeature);
        return noContent().build();
    }

    @PutMapping
    public ResponseEntity<FeatureFlagDTO> atualizar(Integer idFeature, @RequestBody AtualizacaoFeatureFlagDTO feature) {
        return ok(featureFlagConversor.toDTO(servico.atualizar(idFeature, feature).get(0)));
    }

    @PostMapping
    public ResponseEntity<FeatureFlagDTO> incluir(@Valid @RequestBody FeatureFlagRequestDTO flag, HttpServletRequest request) {
        String matricula = request.getHeader(headerMatricula);
        return new ResponseEntity<>(featureFlagConversor.toDTO(servico.salvar(featureFlagConversor.toEntity(flag, matricula), matricula)), HttpStatus.CREATED);
    }

    @GetMapping("check-permissao")
    public ResponseEntity<Boolean> checkPermissao(HttpServletRequest request) {
        String matricula = request.getHeader(headerMatricula);
        return new ResponseEntity<>(servico.checkPermissao(matricula), HttpStatus.OK);
    }
}
