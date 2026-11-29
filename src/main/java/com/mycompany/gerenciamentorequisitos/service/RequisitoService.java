package com.mycompany.gerenciamentorequisitos.service;

import com.mycompany.gerenciamentorequisitos.enums.Prioridade;
import com.mycompany.gerenciamentorequisitos.enums.StatusRequisito;
import com.mycompany.gerenciamentorequisitos.enums.TipoRequisito;
import com.mycompany.gerenciamentorequisitos.enums.TipoUsuario;
import com.mycompany.gerenciamentorequisitos.exception.RegraNegocioException;
import com.mycompany.gerenciamentorequisitos.model.GenovaDatabase;
import com.mycompany.gerenciamentorequisitos.model.HistoricoAlteracoes;
import com.mycompany.gerenciamentorequisitos.model.Projeto;
import com.mycompany.gerenciamentorequisitos.model.Requisito;
import com.mycompany.gerenciamentorequisitos.model.Usuario;
import com.mycompany.gerenciamentorequisitos.repository.GenovaRepository;
import com.mycompany.gerenciamentorequisitos.repository.JsonRepository;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class RequisitoService {

    private final GenovaRepository repository;

    public RequisitoService() {
        this(JsonRepository.getInstance());
    }

    public RequisitoService(GenovaRepository repository) {
        this.repository = repository;
    }

    /** Todos os requisitos de todos os projetos. */
    public List<EntradaRequisito> listarTodos() {

        List<EntradaRequisito> lista = new ArrayList<>();

        for (Projeto projeto : repository.carregar().getProjetos()) {
            for (Requisito requisito : projeto.getRequisitos()) {
                lista.add(new EntradaRequisito(projeto, requisito));
            }
        }

        return lista;
    }

    public void cadastrarRequisito(Projeto projeto, Requisito requisito) {

        Sessao.exigir(TipoUsuario::podeEditarRequisitos, "cadastrar requisitos");

        GenovaDatabase dados = repository.carregar();
        Projeto projetoSalvo = obterProjeto(dados, projeto.getId());

        validar(requisito.getTitulo(), requisito.getDescricao(),
                requisito.getPrioridade());

        TipoRequisito tipo = lerTipo(requisito.getTipoRequisito());

        if (requisito.getStatus() == null) {
            throw new RegraNegocioException("Selecione o status do requisito.");
        }

        LocalDateTime agora = LocalDateTime.now();

        requisito.setTitulo(requisito.getTitulo().trim());
        requisito.setDescricao(requisito.getDescricao().trim());
        requisito.setIdSistema(gerarIdSistema(dados));
        requisito.setIdRequisito(gerarCodigo(projetoSalvo, tipo));
        requisito.setCriadoEm(agora);
        requisito.setAtualizadoEm(agora);
        requisito.setAlteracoes(new ArrayList<>());

        registrar(requisito, "Requisito criado com status \""
                + requisito.getStatus().getRotulo() + "\".");

        projetoSalvo.getRequisitos().add(requisito);
        repository.salvar(dados);
    }

    /** Atualiza título, descrição e prioridade. O tipo (e o código) não mudam. */
    public void atualizarRequisito(int idProjeto, int idSistema,
            String titulo, String descricao, String prioridade) {

        Sessao.exigir(TipoUsuario::podeEditarRequisitos, "editar requisitos");

        GenovaDatabase dados = repository.carregar();
        Requisito requisito = obterRequisito(obterProjeto(dados, idProjeto), idSistema);

        validar(titulo, descricao, prioridade);

        List<String> mudancas = new ArrayList<>();

        if (!Objects.equals(requisito.getTitulo(), titulo.trim())) {
            mudancas.add("título alterado de \"" + requisito.getTitulo()
                    + "\" para \"" + titulo.trim() + "\"");
            requisito.setTitulo(titulo.trim());
        }

        if (!Objects.equals(requisito.getDescricao(), descricao.trim())) {
            mudancas.add("descrição atualizada");
            requisito.setDescricao(descricao.trim());
        }

        if (!Objects.equals(requisito.getPrioridade(), prioridade)) {
            mudancas.add("prioridade alterada de \"" + requisito.getPrioridade()
                    + "\" para \"" + prioridade + "\"");
            requisito.setPrioridade(prioridade);
        }

        if (mudancas.isEmpty()) {
            return;
        }

        String texto = String.join("; ", mudancas);
        registrar(requisito, Character.toUpperCase(texto.charAt(0))
                + texto.substring(1) + ".");

        repository.salvar(dados);
    }

    public void alterarStatus(int idProjeto, int idSistema, StatusRequisito novoStatus) {

        Sessao.exigir(TipoUsuario::podeEditarRequisitos, "alterar o status de requisitos");

        if (novoStatus == null) {
            throw new RegraNegocioException("Selecione o novo status.");
        }

        GenovaDatabase dados = repository.carregar();
        Requisito requisito = obterRequisito(obterProjeto(dados, idProjeto), idSistema);

        if (requisito.getStatus() == novoStatus) {
            return;
        }

        registrar(requisito, "Status alterado de \""
                + requisito.getStatus().getRotulo() + "\" para \""
                + novoStatus.getRotulo() + "\".");

        requisito.setStatus(novoStatus);
        repository.salvar(dados);
    }

    public void excluirRequisito(int idProjeto, int idSistema) {

        Sessao.exigir(TipoUsuario::podeExcluirRequisitos, "excluir requisitos");

        GenovaDatabase dados = repository.carregar();
        Projeto projeto = obterProjeto(dados, idProjeto);
        Requisito requisito = obterRequisito(projeto, idSistema);

        projeto.getRequisitos().remove(requisito);
        repository.salvar(dados);
    }

    // ------------------------------------------------------------------

    private void registrar(Requisito requisito, String descricao) {

        Usuario usuario = Sessao.getUsuario();
        LocalDateTime agora = LocalDateTime.now();

        requisito.getAlteracoes().add(new HistoricoAlteracoes(
                requisito.getIdSistema(),
                usuario != null ? usuario.getId() : 0,
                usuario != null ? usuario.getNome() : "Sistema",
                agora,
                descricao));

        requisito.setAtualizadoEm(agora);
    }

    private void validar(String titulo, String descricao, String prioridade) {

        if (titulo == null || titulo.trim().length() < 3) {
            throw new RegraNegocioException(
                    "Informe o título do requisito (mínimo de 3 caracteres).");
        }

        if (descricao == null || descricao.isBlank()) {
            throw new RegraNegocioException("Informe a descrição do requisito.");
        }

        try {
            Prioridade.deRotulo(prioridade);
        } catch (IllegalArgumentException e) {
            throw new RegraNegocioException("Selecione a prioridade do requisito.");
        }
    }

    private TipoRequisito lerTipo(String rotulo) {
        try {
            return TipoRequisito.deRotulo(rotulo);
        } catch (IllegalArgumentException e) {
            throw new RegraNegocioException("Selecione o tipo do requisito.");
        }
    }

    private Projeto obterProjeto(GenovaDatabase dados, int id) {
        for (Projeto projeto : dados.getProjetos()) {
            if (projeto.getId() == id) {
                return projeto;
            }
        }
        throw new RegraNegocioException("Projeto não encontrado.");
    }

    private Requisito obterRequisito(Projeto projeto, int idSistema) {
        for (Requisito requisito : projeto.getRequisitos()) {
            if (requisito.getIdSistema() == idSistema) {
                return requisito;
            }
        }
        throw new RegraNegocioException("Requisito não encontrado.");
    }

    /** Gera RF001, RNF002, RN003... sequencial por projeto e por tipo. */
    private String gerarCodigo(Projeto projeto, TipoRequisito tipo) {

        String prefixo = tipo.getPrefixo();
        int maior = 0;

        for (Requisito requisito : projeto.getRequisitos()) {

            String codigo = requisito.getIdRequisito();

            if (codigo != null && codigo.startsWith(prefixo)) {
                try {
                    maior = Math.max(maior,
                            Integer.parseInt(codigo.substring(prefixo.length())));
                } catch (NumberFormatException e) {
                    // código fora do padrão: ignora
                }
            }
        }

        return prefixo + String.format("%03d", maior + 1);
    }

    private int gerarIdSistema(GenovaDatabase dados) {

        int maior = 0;

        for (Projeto projeto : dados.getProjetos()) {
            for (Requisito requisito : projeto.getRequisitos()) {
                maior = Math.max(maior, requisito.getIdSistema());
            }
        }

        return maior + 1;
    }
}
