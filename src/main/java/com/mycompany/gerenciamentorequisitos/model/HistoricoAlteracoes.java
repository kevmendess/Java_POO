package com.mycompany.gerenciamentorequisitos.model;

import java.time.LocalDateTime;

/**
 * Registro de uma alteração feita em um requisito.
 * O nome do usuário é guardado junto para o histórico continuar legível
 * mesmo que o usuário seja removido depois.
 */
public class HistoricoAlteracoes {

    private int idRequisito;
    private int idUsuario;
    private String nomeUsuario;
    private LocalDateTime dataHora;
    private String descricaoMudanca;

    public HistoricoAlteracoes() {
    }

    public HistoricoAlteracoes(int idRequisito, int idUsuario, String nomeUsuario,
            LocalDateTime dataHora, String descricaoMudanca) {
        this.idRequisito = idRequisito;
        this.idUsuario = idUsuario;
        this.nomeUsuario = nomeUsuario;
        this.dataHora = dataHora;
        this.descricaoMudanca = descricaoMudanca;
    }

    public int getIdRequisito() {
        return idRequisito;
    }

    public void setIdRequisito(int idRequisito) {
        this.idRequisito = idRequisito;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getNomeUsuario() {
        return nomeUsuario;
    }

    public void setNomeUsuario(String nomeUsuario) {
        this.nomeUsuario = nomeUsuario;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public void setDataHora(LocalDateTime dataHora) {
        this.dataHora = dataHora;
    }

    public String getDescricaoMudanca() {
        return descricaoMudanca;
    }

    public void setDescricaoMudanca(String descricaoMudanca) {
        this.descricaoMudanca = descricaoMudanca;
    }
}
