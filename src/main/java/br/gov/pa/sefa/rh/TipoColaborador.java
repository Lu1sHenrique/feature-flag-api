package br.gov.pa.sefa.rh;

public enum TipoColaborador {
    SERVIDOR_PUBLICO(4),
    TERCEIRIZADO(5);

    private final Integer codigo;

    TipoColaborador(int codigo) {
        this.codigo = codigo;
    }

    public static TipoColaborador fromCodigo(Integer codigo) {
        for (TipoColaborador tipo : TipoColaborador.values()) {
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
