package com.mycompany.gerenciamentorequisitos.enums;

/**
 * Classificação do requisito. O prefixo é usado para gerar o código
 * (RF001, RNF002, RN003...).
 */
public enum TipoRequisito {
    FUNCIONAL("Funcional", "RF"),
    NAO_FUNCIONAL("Não Funcional", "RNF"),
    REGRA_DE_NEGOCIO("Regra de Negócio", "RN");

    private final String rotulo;
    private final String prefixo;

    TipoRequisito(String rotulo, String prefixo) {
        this.rotulo = rotulo;
        this.prefixo = prefixo;
    }

    public String getRotulo() {
        return rotulo;
    }

    public String getPrefixo() {
        return prefixo;
    }

    public static TipoRequisito deRotulo(String rotulo) {
        for (TipoRequisito tipo : values()) {
            if (tipo.rotulo.equals(rotulo)) {
                return tipo;
            }
        }
        throw new IllegalArgumentException("Tipo de requisito inválido: " + rotulo);
    }

    @Override
    public String toString() {
        return rotulo;
    }
}
