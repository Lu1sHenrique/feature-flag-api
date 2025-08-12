package br.gov.pa.sefa.rh;

public enum TipoLotacao {

    DIRETORIA(0),
    CELULA(1),
    CERAT(2),
    OEAT(3),
    CECOMT(4),
    UECOMT(5),
    CEEAT(6),
    COORDENACAO(7),
    CONTROLE_ESTRATEGICO(8),
    GABINETE(9),
    CONTENCIOSO(10),
    NAO_MAPEADO(99);

    private final Integer codigo;

    TipoLotacao(int codigo) {
        this.codigo = codigo;
    }

    public static TipoLotacao fromCodigo(Integer codigo) {
        for (TipoLotacao tipo : TipoLotacao.values()) {
            if (tipo.getCodigo().equals(codigo)) {
                return tipo;
            }
        }

        return null;
    }

    public Integer getCodigo() {
        return codigo;
    }
}
