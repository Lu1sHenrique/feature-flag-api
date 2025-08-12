package br.gov.pa.sefa.utils;

import br.gov.pa.sefa.validacao.excecoes.ValidacaoException;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Date;

public class ConversorUtils {

    private static final String FOMATO_DATA = "dd/MM/yyyy";

    private ConversorUtils() {
        throw new UnsupportedOperationException("Esta é uma classe utilitária e não pode ser instanciada");
    }

    public static String dateToString(Date data) {
        SimpleDateFormat sdf = new SimpleDateFormat(FOMATO_DATA);
        return sdf.format(data);
    }

    public static Date stringToDate(String data) {
        try {
            SimpleDateFormat formatter = new SimpleDateFormat(FOMATO_DATA);
            return formatter.parse(data);
        }catch (ParseException e){
            throw new ValidacaoException("Erro ao converter string para date", e);
        }
    }

    public static LocalDate stringToLocalDate(String data) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(FOMATO_DATA);
        return LocalDate.parse(data, formatter);
    }


}
