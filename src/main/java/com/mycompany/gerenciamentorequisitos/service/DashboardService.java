package com.mycompany.gerenciamentorequisitos.service;

import com.mycompany.gerenciamentorequisitos.model.GenovaDatabase;
import com.mycompany.gerenciamentorequisitos.model.Projeto;
import com.mycompany.gerenciamentorequisitos.model.Requisito;
import com.mycompany.gerenciamentorequisitos.repository.GenovaRepository;
import com.mycompany.gerenciamentorequisitos.repository.JsonRepository;

public class DashboardService {

    private final GenovaRepository repository;

    public DashboardService() {
        this(JsonRepository.getInstance());
    }

    public DashboardService(GenovaRepository repository) {
        this.repository = repository;
    }

    public ResumoGeral resumir() {

        GenovaDatabase dados = repository.carregar();

        int requisitos = 0;
        int alteracoes = 0;

        for (Projeto projeto : dados.getProjetos()) {
            requisitos += projeto.getRequisitos().size();

            for (Requisito requisito : projeto.getRequisitos()) {
                alteracoes += requisito.getAlteracoes().size();
            }
        }

        return new ResumoGeral(dados.getProjetos().size(), requisitos,
                dados.getUsuarios().size(), alteracoes);
    }
}
