package com.mycompany.gerenciamentorequisitos.enums;

/**
 * Perfis de acesso do sistema e as permissões de cada um.
 *
 * COMUM              -> apenas visualiza projetos, requisitos e histórico
 * GERENTE_DE_PROJETO -> todas as funcionalidades
 * ANALISTA           -> tudo, exceto criar/editar projetos e gerenciar usuários
 * DESENVOLVEDOR      -> como o analista, mas também não exclui requisitos
 */
public enum TipoUsuario {
    COMUM("Comum"),
    GERENTE_DE_PROJETO("Gerente de projeto"),
    ANALISTA("Analista"),
    DESENVOLVEDOR("Desenvolvedor");

    private final String rotulo;

    TipoUsuario(String rotulo) {
        this.rotulo = rotulo;
    }

    public String getRotulo() {
        return rotulo;
    }

    public boolean podeGerenciarUsuarios() {
        return this == GERENTE_DE_PROJETO;
    }

    public boolean podeGerenciarProjetos() {
        return this == GERENTE_DE_PROJETO;
    }

    public boolean podeEditarRequisitos() {
        return this != COMUM;
    }

    public boolean podeExcluirRequisitos() {
        return this == GERENTE_DE_PROJETO || this == ANALISTA;
    }

    @Override
    public String toString() {
        return rotulo;
    }
}
