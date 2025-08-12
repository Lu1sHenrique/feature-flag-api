package br.gov.pa.sefa.produto;

import lombok.Value;

import java.util.List;

@Value
public class ProdutoDTO {
    Integer id;
    String nomeProduto;
    List<Long> responsavelProduto;
}