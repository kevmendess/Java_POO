package com.mycompany.gerenciamentorequisitos.enums;

/**
 * Situação de um requisito ao longo do seu ciclo de vida.
 */
public enum StatusRequisito {
    ANALISE("Em análise"),
    REVISAO("Em revisão"),
    CONCLUIDO("Concluído"),
    APROVADO("Aprovado"),
    REJEITADO("Rejeitado"),
    DESENVOLVIMENTO("Em desenvolvimento");

    private final String rotulo;

    StatusRequisito(String rotulo) {
        this.rotulo = rotulo;
    }

    public String getRotulo() {
        return rotulo;
    }

    public static StatusRequisito deRotulo(String rotulo) {
        for (StatusRequisito status : values()) {
            if (status.rotulo.equals(rotulo)) {
                return status;
            }
        }
        throw new IllegalArgumentException("Status de requisito inválido: " + rotulo);
    }

    @Override
    public String toString() {
        return rotulo;
    }
}
