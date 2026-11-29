package com.mycompany.gerenciamentorequisitos.model;

import com.mycompany.gerenciamentorequisitos.enums.StatusRequisito;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Requisito {

    private int idSistema;
    private String idRequisito;
    private String titulo;
    private String descricao;
    private String prioridade;
    private String tipoRequisito;
    private StatusRequisito status;
    private LocalDateTime criadoEm;
    private LocalDateTime atualizadoEm;
    private List<HistoricoAlteracoes> alteracoes = new ArrayList<>();

    public int getIdSistema() {
        return idSistema;
    }

    public void setIdSistema(int idSistema) {
        this.idSistema = idSistema;
    }

    public String getIdRequisito() {
        return idRequisito;
    }

    public void setIdRequisito(String idRequisito) {
        this.idRequisito = idRequisito;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getPrioridade() {
        return prioridade;
    }

    public void setPrioridade(String prioridade) {
        this.prioridade = prioridade;
    }

    public String getTipoRequisito() {
        return tipoRequisito;
    }

    public void setTipoRequisito(String tipoRequisito) {
        this.tipoRequisito = tipoRequisito;
    }

    public StatusRequisito getStatus() {
        return status;
    }

    public void setStatus(StatusRequisito status) {
        this.status = status;
    }

    public LocalDateTime getCriadoEm() {
        return criadoEm;
    }

    public void setCriadoEm(LocalDateTime criadoEm) {
        this.criadoEm = criadoEm;
    }

    public LocalDateTime getAtualizadoEm() {
        return atualizadoEm;
    }

    public void setAtualizadoEm(LocalDateTime atualizadoEm) {
        this.atualizadoEm = atualizadoEm;
    }

    public List<HistoricoAlteracoes> getAlteracoes() {
        return alteracoes;
    }

    public void setAlteracoes(List<HistoricoAlteracoes> alteracoes) {
        this.alteracoes = alteracoes;
    }

    /** Última alteração registrada, ou null se não houver nenhuma. */
    public HistoricoAlteracoes getUltimaAlteracao() {
        if (alteracoes == null || alteracoes.isEmpty()) {
            return null;
        }
        return alteracoes.get(alteracoes.size() - 1);
    }
}
