/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gerenciamentorequisitos.model;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author xnd
 */
public class GenovaDatabase {
    private List<Usuario> usuarios;
    private List<Projeto> projetos;

    public GenovaDatabase() {
        this.usuarios = new ArrayList<>();
        this.projetos = new ArrayList<>();
    }

    public List<Usuario> getUsuarios() {
        return usuarios;
    }

    public void setUsuarios(List<Usuario> usuarios) {
        this.usuarios = usuarios;
    }

    public List<Projeto> getProjetos() {
        return projetos;
    }

    public void setProjetos(List<Projeto> projetos) {
        this.projetos = projetos;
    }
}