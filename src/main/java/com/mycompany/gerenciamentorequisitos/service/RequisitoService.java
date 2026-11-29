/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gerenciamentorequisitos.service;

import com.mycompany.gerenciamentorequisitos.model.GenovaDatabase;
import com.mycompany.gerenciamentorequisitos.model.Projeto;
import com.mycompany.gerenciamentorequisitos.model.Requisito;
import com.mycompany.gerenciamentorequisitos.repository.JsonRepository;

/**
 *
 * @author xnd
 */
public class RequisitoService {

    private final JsonRepository repository;

    public RequisitoService() {
        this.repository = new JsonRepository();
    }
    
    private String gerarIdRequisito(
        Projeto projeto,
        String tipoRequisito
    ) {
        String prefixo;

        switch (tipoRequisito) {
            case "Funcional":
                prefixo = "RF";
                break;

            case "Não Funcional":
                prefixo = "RNF";
                break;

            case "Regra de Negócio":
                prefixo = "RN";
                break;

            default:
                throw new IllegalArgumentException(
                        "Tipo de requisito inválido."
                );
        }

        int maiorNumero = 0;

        for (Requisito requisito : projeto.getRequisitos()) {

            String id = requisito.getIdRequisito();

            if (id != null && id.startsWith(prefixo)) {

                String numero = id.substring(prefixo.length());

                int valor = Integer.parseInt(numero);

                if (valor > maiorNumero) {
                    maiorNumero = valor;
                }
            }
        }

        return prefixo + String.format("%03d", maiorNumero + 1);
    }
    
    private int gerarIdSistema(GenovaDatabase dados) {

        int maiorId = 0;

        for (Projeto projeto : dados.getProjetos()) {

            for (Requisito requisito : projeto.getRequisitos()) {

                if (requisito.getIdSistema() > maiorId) {
                    maiorId = requisito.getIdSistema();
                }
            }
        }

        return maiorId + 1;
    }
    
    public void cadastrarRequisito(
        Projeto projeto,
        Requisito requisito
    ) {
        GenovaDatabase dados = repository.carregar();

        Projeto projetoSalvo = null;

        for (Projeto existente : dados.getProjetos()) {

            if (existente.getId() == projeto.getId()) {
                projetoSalvo = existente;
                break;
            }
        }

        if (projetoSalvo == null) {
            throw new IllegalArgumentException(
                    "Projeto não encontrado."
            );
        }

        int idSistema = gerarIdSistema(dados);

        String idRequisito = gerarIdRequisito(
                projetoSalvo,
                requisito.getTipoRequisito()
        );

        requisito.setIdSistema(idSistema);
        requisito.setIdRequisito(idRequisito);

        requisito.setHistorico(
                "Requisito criado. Status inicial: "
                + requisito.getStatus()
        );

        projetoSalvo.getRequisitos().add(requisito);

        repository.salvar(dados);
    }
}
