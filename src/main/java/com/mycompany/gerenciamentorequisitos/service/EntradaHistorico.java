package com.mycompany.gerenciamentorequisitos.service;

import com.mycompany.gerenciamentorequisitos.model.HistoricoAlteracoes;
import com.mycompany.gerenciamentorequisitos.model.Projeto;
import com.mycompany.gerenciamentorequisitos.model.Requisito;

/** Uma alteração do histórico com o requisito e o projeto de origem. */
public class EntradaHistorico {

    private final Projeto projeto;
    private final Requisito requisito;
    private final HistoricoAlteracoes alteracao;

    public EntradaHistorico(Projeto projeto, Requisito requisito,
            HistoricoAlteracoes alteracao) {
        this.projeto = projeto;
        this.requisito = requisito;
        this.alteracao = alteracao;
    }

    public Projeto getProjeto() {
        return projeto;
    }

    public Requisito getRequisito() {
        return requisito;
    }

    public HistoricoAlteracoes getAlteracao() {
        return alteracao;
    }
}
