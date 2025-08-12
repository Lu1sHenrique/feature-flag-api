package br.gov.pa.sefa.rh;

public class VinculoFuncionarioDTO {
    private Integer id;
    private LotacaoResumidaDTO lotacao;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public LotacaoResumidaDTO getLotacao() {
        return lotacao;
    }

    public void setLotacao(LotacaoResumidaDTO lotacao) {
        this.lotacao = lotacao;
    }
}
