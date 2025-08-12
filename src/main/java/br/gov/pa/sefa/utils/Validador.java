package br.gov.pa.sefa.utils;

import br.gov.pa.sefa.validacao.excecoes.ValidacaoException;

import java.time.LocalDate;

public class Validador {

    private Validador() {
        throw new ValidacaoException("Classe de utlidade");
    }

    public static boolean isDatasValidas(LocalDate dataInicio, LocalDate dataFim) {
        LocalDate dataAtual = LocalDate.now();
        if (dataInicio.isBefore(dataAtual)) {
            return false;
        }
        return !dataFim.isBefore(dataInicio);
    }

}
