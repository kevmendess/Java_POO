package com.mycompany.gerenciamentorequisitos.service;

/** Totais exibidos na tela de visão geral. */
public class ResumoGeral {

    private final int projetos;
    private final int requisitos;
    private final int usuarios;
    private final int alteracoes;

    public ResumoGeral(int projetos, int requisitos, int usuarios, int alteracoes) {
        this.projetos = projetos;
        this.requisitos = requisitos;
        this.usuarios = usuarios;
        this.alteracoes = alteracoes;
    }

    public int getProjetos() {
        return projetos;
    }

    public int getRequisitos() {
        return requisitos;
    }

    public int getUsuarios() {
        return usuarios;
    }

    public int getAlteracoes() {
        return alteracoes;
    }
}
