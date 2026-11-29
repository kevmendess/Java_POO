package com.mycompany.gerenciamentorequisitos.repository;

import com.mycompany.gerenciamentorequisitos.model.GenovaDatabase;

/**
 * Contrato de persistência. Permite trocar o JSON por outra forma de
 * armazenamento (ou por um repositório em memória nos testes).
 */
public interface GenovaRepository {

    GenovaDatabase carregar();

    void salvar(GenovaDatabase dados);
}
