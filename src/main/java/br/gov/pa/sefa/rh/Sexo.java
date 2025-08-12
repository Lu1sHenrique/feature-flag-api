package br.gov.pa.sefa.rh;

public enum Sexo {

    MASCULINO(0),
    FEMININO(1),
    NAO_INFORMADO(2);

    private final Integer codigo;

    Sexo(int codigo) {
        this.codigo = codigo;
    }

    public static Sexo fromCodigo(Integer codigo) {
        for (Sexo tipo : Sexo.values()) {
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
