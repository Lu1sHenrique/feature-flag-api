package br.gov.pa.sefa.featureflag;

import java.io.Serializable;


public class AtualizacaoFeatureFlagDTO implements Serializable {
    private String nomeFeature;
    private Integer status;
    private String descricaoFeature;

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

    public String getDescricaoFeature() {
        return descricaoFeature;
    }

    public void setDescricaoFeature(String descricaoFeature) {
        this.descricaoFeature = descricaoFeature;
    }
}