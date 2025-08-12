package br.gov.pa.sefa.contexto;

import br.gov.pa.sefa.produto.Produto;

import jakarta.persistence.*;

@Entity
@Table(schema = "FEATURE_FLAG", name = "TAB_CONTEXTO")
public class Contexto {
    @Id
    @Column(name = "TPD_ID")
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "TPD_ID_PRODUTO")
    private Produto produto;

    @Column(name = "TPD_NOME_CONTEXTO")
    private String nomeContexto;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Produto getProduto() {
        return produto;
    }

    public void setProduto(Produto produto) {
        this.produto = produto;
    }

    public String getNomeContexto() {
        return nomeContexto;
    }

    public void setNomeContexto(String nomeContexto) {
        this.nomeContexto = nomeContexto;
    }
}
