package br.gov.pa.sefa.contexto;

import br.gov.pa.sefa.produto.ProdutoDTO;
import lombok.Value;

@Value
public class ContextoDTO {
    Integer id;
    ProdutoDTO produto;
    String nomeContexto;
}
