package br.gov.pa.sefa.utils;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Date;

import static br.gov.pa.sefa.utils.ConversorUtils.dateToString;
import static br.gov.pa.sefa.utils.ConversorUtils.stringToLocalDate;
import static br.gov.pa.sefa.utils.Validador.isDatasValidas;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ValidadorTest {

    @Test
    @DisplayName("Deve validar as datas")
    void isDatasValidasTest() {
        assertTrue(isDatasValidas(stringToLocalDate(dateToString(new Date())), stringToLocalDate("11/10/2025")));
        assertFalse(isDatasValidas(stringToLocalDate("10/10/2024"), stringToLocalDate("11/10/2025")));
        assertFalse(isDatasValidas(stringToLocalDate("11/10/2024"), stringToLocalDate("10/10/2024")));
        assertTrue(isDatasValidas(stringToLocalDate(dateToString(new Date())), stringToLocalDate(dateToString(new Date()))));
    }
}
