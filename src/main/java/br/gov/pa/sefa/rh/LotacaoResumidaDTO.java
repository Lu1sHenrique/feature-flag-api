package br.gov.pa.sefa.rh;

public class LotacaoResumidaDTO {
    private Integer id;
    private String sigla;
    private String nome;
    private TipoLotacao tipo;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getSigla() {
        return sigla;
    }

    public void setSigla(String sigla) {
        this.sigla = sigla;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public TipoLotacao getTipo() {
        return tipo;
    }

    public void setTipo(TipoLotacao tipo) {
        this.tipo = tipo;
    }
}
