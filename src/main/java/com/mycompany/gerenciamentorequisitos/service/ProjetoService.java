/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gerenciamentorequisitos.service;

import com.mycompany.gerenciamentorequisitos.model.GenovaDatabase;
import com.mycompany.gerenciamentorequisitos.model.Projeto;
import com.mycompany.gerenciamentorequisitos.repository.JsonRepository;

import java.util.List;

/**
 *
 * @author xnd
 */
public class ProjetoService {
    private final JsonRepository repository;

    public ProjetoService() {
        this.repository = new JsonRepository();
    }

    public List<Projeto> listarProjetos() {
        GenovaDatabase dados = repository.carregar();
        return dados.getProjetos();
    }

    public void cadastrarProjeto(Projeto projeto) {
        GenovaDatabase dados = repository.carregar();

        int proximoId = 1;

        for (Projeto existente : dados.getProjetos()) {
            if (existente.getId() >= proximoId) {
                proximoId = existente.getId() + 1;
            }
        }

        projeto.setId(proximoId);

        dados.getProjetos().add(projeto);

        repository.salvar(dados);
    }
}
