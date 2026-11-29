package com.mycompany.gerenciamentorequisitos.repository;

import com.mycompany.gerenciamentorequisitos.enums.StatusProjeto;
import com.mycompany.gerenciamentorequisitos.model.GenovaDatabase;
import com.mycompany.gerenciamentorequisitos.model.Projeto;
import com.mycompany.gerenciamentorequisitos.model.Requisito;
import com.mycompany.gerenciamentorequisitos.model.Usuario;
import com.mycompany.gerenciamentorequisitos.utils.SenhaUtil;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/**
 * Ajusta os dados lidos do JSON: listas nulas, senhas antigas em texto puro
 * e responsáveis de projeto apontando para o mesmo objeto de usuário.
 */
final class NormalizadorDados {

    private NormalizadorDados() {
    }

    static GenovaDatabase normalizar(GenovaDatabase dados) {

        if (dados.getUsuarios() == null) {
            dados.setUsuarios(new ArrayList<>());
        }
        if (dados.getProjetos() == null) {
            dados.setProjetos(new ArrayList<>());
        }

        Map<Integer, Usuario> usuariosPorId = new HashMap<>();

        for (Usuario usuario : dados.getUsuarios()) {
            usuariosPorId.put(usuario.getId(), usuario);

            // Migração: senhas gravadas em texto puro passam a ser hash
            if (usuario.getSenha() != null
                    && !SenhaUtil.estaCodificada(usuario.getSenha())) {
                usuario.setSenha(SenhaUtil.gerarHash(usuario.getSenha()));
            }
        }

        for (Projeto projeto : dados.getProjetos()) {

            if (projeto.getRequisitos() == null) {
                projeto.setRequisitos(new ArrayList<>());
            }
            if (projeto.getStatus() == null) {
                projeto.setStatus(StatusProjeto.PLANEJAMENTO);
            }

            Usuario responsavel = projeto.getResponsavel();
            if (responsavel != null) {
                Usuario canonico = usuariosPorId.get(responsavel.getId());
                projeto.setResponsavel(canonico != null ? canonico : responsavel);
            }

            for (Requisito requisito : projeto.getRequisitos()) {
                if (requisito.getAlteracoes() == null) {
                    requisito.setAlteracoes(new ArrayList<>());
                }
                if (requisito.getCriadoEm() == null) {
                    requisito.setCriadoEm(LocalDateTime.now());
                }
                if (requisito.getAtualizadoEm() == null) {
                    requisito.setAtualizadoEm(requisito.getCriadoEm());
                }
            }
        }

        return dados;
    }
}
