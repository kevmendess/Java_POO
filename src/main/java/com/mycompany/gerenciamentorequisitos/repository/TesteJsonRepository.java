
package com.mycompany.gerenciamentorequisitos.repository;

import com.mycompany.gerenciamentorequisitos.model.GenovaDatabase;

public class TesteJsonRepository {

    public static void main(String[] args) {

        JsonRepository repository = new JsonRepository();

        // Carregar os dados existentes
        GenovaDatabase dados = repository.carregar();

        System.out.println("Dados carregados com sucesso!");
        System.out.println("Usuários: " + dados.getUsuarios().size());
        System.out.println("Projetos: " + dados.getProjetos().size());

        // Salvar os dados novamente
        repository.salvar(dados);

        System.out.println("Dados salvos com sucesso!");

        // Carregar novamente para verificar
        GenovaDatabase dadosVerificados = repository.carregar();

        System.out.println("Verificação concluída!");
        System.out.println("Usuários: " + dadosVerificados.getUsuarios().size());
        System.out.println("Projetos: " + dadosVerificados.getProjetos().size());
    }
}
