package br.gov.pa.sefa.featureflag;

import br.gov.pa.sefa.contexto.Contexto;
import jakarta.persistence.*;

import java.util.Date;

@Entity
@Table(schema = "FEATURE_FLAG", name = "TAB_FEATURES")
public class FeatureFlag {

    @Id
    @SequenceGenerator(name = "FEATURE_FLAG.SEQ_FEATURE_FLAG", sequenceName = "FEATURE_FLAG.SEQ_FEATURE_FLAG", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "FEATURE_FLAG.SEQ_FEATURE_FLAG")
    @Column(name = "TFT_ID", insertable = false)
    private Integer id;

    @Column(name = "TFT_NOME_FEATURE")
    private String nomeFeature;

    @Column(name = "TFT_STATUS")
    private Integer status;

    @Column(name = "TFT_DATA_REGISTRO", columnDefinition = "DATE")
    private Date dataRegistro;

    @Column(name = "TFT_NOME_USUARIO_REGISTRO")
    private String nomeUsuarioRegistro;

    @Column(name = "TFT_DATA_INICIO", columnDefinition = "DATE")
    private Date dataInicioFeature;

    @Column(name = "TFT_DATA_FIM", columnDefinition = "DATE")
    private Date dataFimFeature;

    @Column(name = "TFT_DESCRICAO_FEATURE")
    private String descricaoFeature;

    @ManyToOne
    @JoinColumn(name = "TFT_ID_PRODUTO", nullable = false)
    private Contexto contexto;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNomeFeature() {
        return nomeFeature;
    }

    public void setNomeFeature(String nomeFeature) {
        this.nomeFeature = nomeFeature;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public Date getDataRegistro() {
        return dataRegistro;
    }

    public void setDataRegistro(Date dataRegistro) {
        this.dataRegistro = dataRegistro;
    }

    public String getNomeUsuarioRegistro() {
        return nomeUsuarioRegistro;
    }

    public void setNomeUsuarioRegistro(String nomeUsuarioRegistro) {
        this.nomeUsuarioRegistro = nomeUsuarioRegistro;
    }

    public Date getDataInicioFeature() {
        return dataInicioFeature;
    }

    public void setDataInicioFeature(Date dataInicioFeature) {
        this.dataInicioFeature = dataInicioFeature;
    }

    public Date getDataFimFeature() {
        return dataFimFeature;
    }

    public void setDataFimFeature(Date dataFimFeature) {
        this.dataFimFeature = dataFimFeature;
    }

    public String getDescricaoFeature() {
        return descricaoFeature;
    }

    public void setDescricaoFeature(String descricaoFeature) {
        this.descricaoFeature = descricaoFeature;
    }

    public Contexto getContexto() {
        return contexto;
    }

    public void setContexto(Contexto contexto) {
        this.contexto = contexto;
    }
}
