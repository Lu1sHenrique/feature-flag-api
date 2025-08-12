package br.gov.pa.sefa.produto;

import br.gov.pa.sefa.responsavelproduto.ResponsavelProduto;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(schema = "FEATURE_FLAG", name = "TAB_PRODUTO")
public class Produto {

    @Id
    @Column(name = "TPD_ID")
    private Integer id;

    @Column(name = "TPD_NOME_PRODUTO")
    private String nomeProduto;

    @OneToMany(mappedBy = "idProduto", fetch = FetchType.EAGER)
    private List<ResponsavelProduto> responsavelProduto;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNomeProduto() {
        return nomeProduto;
    }

    public void setNomeProduto(String nomeProduto) {
        this.nomeProduto = nomeProduto;
    }

    public List<ResponsavelProduto> getResponsavelProduto() {
        return responsavelProduto;
    }

    public void setResponsavelProduto(List<ResponsavelProduto> responsavelProduto) {
        this.responsavelProduto = responsavelProduto;
    }
}
