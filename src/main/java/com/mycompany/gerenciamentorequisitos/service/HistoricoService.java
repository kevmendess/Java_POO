package com.mycompany.gerenciamentorequisitos.service;

import com.mycompany.gerenciamentorequisitos.model.HistoricoAlteracoes;
import com.mycompany.gerenciamentorequisitos.model.Projeto;
import com.mycompany.gerenciamentorequisitos.model.Requisito;
import com.mycompany.gerenciamentorequisitos.repository.GenovaRepository;
import com.mycompany.gerenciamentorequisitos.repository.JsonRepository;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class HistoricoService {

    private final GenovaRepository repository;

    public HistoricoService() {
        this(JsonRepository.getInstance());
    }

    public HistoricoService(GenovaRepository repository) {
        this.repository = repository;
    }

    /** Todas as alterações de todos os requisitos, da mais recente para a mais antiga. */
    public List<EntradaHistorico> listarTudo() {

        List<EntradaHistorico> lista = new ArrayList<>();

        for (Projeto projeto : repository.carregar().getProjetos()) {
            for (Requisito requisito : projeto.getRequisitos()) {
                for (HistoricoAlteracoes alteracao : requisito.getAlteracoes()) {
                    lista.add(new EntradaHistorico(projeto, requisito, alteracao));
                }
            }
        }

        lista.sort(Comparator.comparing(
                (EntradaHistorico e) -> e.getAlteracao().getDataHora(),
                Comparator.nullsFirst(Comparator.<LocalDateTime>naturalOrder()))
                .reversed());

        return lista;
    }

    public List<EntradaHistorico> recentes(int quantidade) {

        List<EntradaHistorico> todas = listarTudo();

        return todas.size() <= quantidade
                ? todas : new ArrayList<>(todas.subList(0, quantidade));
    }
}
