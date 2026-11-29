package com.mycompany.gerenciamentorequisitos.enums;

/**
 * Prioridade de um requisito (da menor para a maior).
 */
public enum Prioridade {
    BAIXA("Baixa"),
    MEDIA("Média"),
    ALTA("Alta");

    private final String rotulo;

    Prioridade(String rotulo) {
        this.rotulo = rotulo;
    }

    public String getRotulo() {
        return rotulo;
    }

    public static Prioridade deRotulo(String rotulo) {
        for (Prioridade prioridade : values()) {
            if (prioridade.rotulo.equals(rotulo)) {
                return prioridade;
            }
        }
        throw new IllegalArgumentException("Prioridade inválida: " + rotulo);
    }

    @Override
    public String toString() {
        return rotulo;
    }
}
