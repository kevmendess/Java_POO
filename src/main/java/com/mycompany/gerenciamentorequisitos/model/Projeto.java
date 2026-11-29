package com.mycompany.gerenciamentorequisitos.model;

import com.mycompany.gerenciamentorequisitos.enums.StatusProjeto;
import com.mycompany.gerenciamentorequisitos.enums.StatusRequisito;
import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;

public class Projeto {

    private int id;
    private String nome;
    private String descricao;
    private StatusProjeto status;
    private List<Requisito> requisitos;
    private Usuario responsavel;
    private LocalDate dataCriacao;

    public Projeto(int id, String nome, String descricao,
            StatusProjeto status, Usuario responsavel) {

        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
        this.status = status;
        this.responsavel = responsavel;
        this.requisitos = new ArrayList<>();
        this.dataCriacao = LocalDate.now();
    }

    public Projeto() {
        this.requisitos = new ArrayList<>();
    }

    public LocalDate getDataCriacao() {
        return dataCriacao;
    }

    public void setDataCriacao(LocalDate dataCriacao) {
        this.dataCriacao = dataCriacao;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public StatusProjeto getStatus() {
        return status;
    }

    public void setStatus(StatusProjeto status) {
        this.status = status;
    }

    public List<Requisito> getRequisitos() {
        return requisitos;
    }

    public void setRequisitos(List<Requisito> requisitos) {
        this.requisitos = requisitos;
    }

    public Usuario getResponsavel() {
        return responsavel;
    }

    public void setResponsavel(Usuario responsavel) {
        this.responsavel = responsavel;
    }

    /** Quantidade total de requisitos do projeto. */
    public int totalRequisitos() {
        return requisitos == null ? 0 : requisitos.size();
    }

    /** Quantidade de requisitos já concluídos. */
    public long totalRequisitosConcluidos() {
        if (requisitos == null) {
            return 0;
        }
        return requisitos.stream()
                .filter(r -> r.getStatus() == StatusRequisito.CONCLUIDO)
                .count();
    }

    @Override
    public String toString() {
        return nome;
    }
}
