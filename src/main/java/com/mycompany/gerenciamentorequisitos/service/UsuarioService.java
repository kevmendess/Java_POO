/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gerenciamentorequisitos.service;

import com.mycompany.gerenciamentorequisitos.model.GenovaDatabase;
import com.mycompany.gerenciamentorequisitos.model.Usuario;
import com.mycompany.gerenciamentorequisitos.repository.JsonRepository;
import java.util.List;

/**
 *
 * @author xnd
 */
public class UsuarioService {

    private final JsonRepository repository;

    public UsuarioService() {
        this.repository = new JsonRepository();
    }

    public List<Usuario> listarUsuarios() {
        GenovaDatabase dados = repository.carregar();
        return dados.getUsuarios();
    }

    public void cadastrarUsuario(Usuario usuario) {
        GenovaDatabase dados = repository.carregar();

        int proximoId = 1;

        for (Usuario existente : dados.getUsuarios()) {
            if (existente.getId() >= proximoId) {
                proximoId = existente.getId() + 1;
            }
        }

        usuario.setId(proximoId);

        dados.getUsuarios().add(usuario);

        repository.salvar(dados);
    }
}