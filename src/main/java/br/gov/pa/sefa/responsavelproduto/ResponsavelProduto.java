package br.gov.pa.sefa.responsavelproduto;

import br.gov.pa.sefa.produto.Produto;

import jakarta.persistence.*;

@Entity
@Table(schema = "FEATURE_FLAG", name = "TAB_RESPONSAVEL_PRODUTO")
public class ResponsavelProduto {

    @Id
    @Column(name = "TRP_ID")
    private Integer id;

    @Column(name = "TRP_MATRICULA", columnDefinition = "VARCHAR2(20)")
    private Long matricula;

    @ManyToOne
    @JoinColumn(name = "TRP_ID_PRODUTO", nullable = false)
    private Produto idProduto;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Produto getIdProduto() {
        return idProduto;
    }

    public void setIdProduto(Produto idProduto) {
        this.idProduto = idProduto;
    }

    public Long getMatricula() {
        return matricula;
    }

    public void setMatricula(Long matricula) {
        this.matricula = matricula;
    }
}
