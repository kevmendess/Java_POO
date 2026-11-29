package com.mycompany.gerenciamentorequisitos.utils;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Formatação padronizada de datas e textos exibidos nas telas.
 */
public final class Formatos {

    private static final DateTimeFormatter DATA = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final DateTimeFormatter DATA_HORA = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    private Formatos() {
    }

    public static String data(LocalDate data) {
        return data == null ? "—" : data.format(DATA);
    }

    public static String dataHora(LocalDateTime dataHora) {
        return dataHora == null ? "—" : dataHora.format(DATA_HORA);
    }

    public static String textoOuTraco(String texto) {
        return texto == null || texto.isBlank() ? "—" : texto;
    }
}
