package com.mycompany.gerenciamentorequisitos.enums;

/**
 * Situação de um projeto. O nome da constante é o que vai para o JSON;
 * o rótulo é o texto exibido nas telas.
 */
public enum StatusProjeto {
    PLANEJAMENTO("Planejamento"),
    EM_ANDAMENTO("Em andamento"),
    EM_PAUSA("Em pausa"),
    CONCLUIDO("Concluído"),
    CANCELADO("Cancelado");

    private final String rotulo;

    StatusProjeto(String rotulo) {
        this.rotulo = rotulo;
    }

    public String getRotulo() {
        return rotulo;
    }

    public static StatusProjeto deRotulo(String rotulo) {
        for (StatusProjeto status : values()) {
            if (status.rotulo.equals(rotulo)) {
                return status;
            }
        }
        throw new IllegalArgumentException("Status de projeto inválido: " + rotulo);
    }

    @Override
    public String toString() {
        return rotulo;
    }
}
