package com.mycompany.gerenciamentorequisitos.service;

import com.mycompany.gerenciamentorequisitos.model.Projeto;
import com.mycompany.gerenciamentorequisitos.model.Requisito;

/** Um requisito junto com o projeto ao qual pertence. */
public class EntradaRequisito {

    private final Projeto projeto;
    private final Requisito requisito;

    public EntradaRequisito(Projeto projeto, Requisito requisito) {
        this.projeto = projeto;
        this.requisito = requisito;
    }

    public Projeto getProjeto() {
        return projeto;
    }

    public Requisito getRequisito() {
        return requisito;
    }
}
