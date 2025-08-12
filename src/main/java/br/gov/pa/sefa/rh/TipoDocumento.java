package br.gov.pa.sefa.rh;

public enum TipoDocumento {

    CPF(0),
    CNPJ(1),
    PASSAPORTE(2),
    MATRICULA_FUNCIONAL(3),
    COD_ORGAO(4),
    COD_PRESTADOR_SERVICO(5),
    COD_INSTITUICAO_ENSINO(6);

    private final Integer codigo;

    TipoDocumento(int codigo) {
        this.codigo = codigo;
    }

    public static TipoDocumento fromCodigo(Integer codigo) {
        for (TipoDocumento tipo : TipoDocumento.values()) {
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
