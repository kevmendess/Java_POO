package com.mycompany.gerenciamentorequisitos.service;

import com.mycompany.gerenciamentorequisitos.enums.StatusProjeto;
import com.mycompany.gerenciamentorequisitos.enums.TipoUsuario;
import com.mycompany.gerenciamentorequisitos.exception.RegraNegocioException;
import com.mycompany.gerenciamentorequisitos.model.GenovaDatabase;
import com.mycompany.gerenciamentorequisitos.model.Projeto;
import com.mycompany.gerenciamentorequisitos.model.Usuario;
import com.mycompany.gerenciamentorequisitos.repository.GenovaRepository;
import com.mycompany.gerenciamentorequisitos.repository.JsonRepository;
import java.util.ArrayList;
import java.util.List;

public class ProjetoService {

    private final GenovaRepository repository;

    public ProjetoService() {
        this(JsonRepository.getInstance());
    }

    public ProjetoService(GenovaRepository repository) {
        this.repository = repository;
    }

    public List<Projeto> listarProjetos() {
        return new ArrayList<>(repository.carregar().getProjetos());
    }

    public Projeto buscarPorId(int id) {
        for (Projeto projeto : repository.carregar().getProjetos()) {
            if (projeto.getId() == id) {
                return projeto;
            }
        }
        return null;
    }

    public void cadastrarProjeto(Projeto projeto) {

        Sessao.exigir(TipoUsuario::podeGerenciarProjetos, "cadastrar projetos");

        GenovaDatabase dados = repository.carregar();

        validar(projeto.getNome(), projeto.getDescricao(),
                projeto.getStatus(), projeto.getResponsavel(), dados);

        int proximoId = dados.getProjetos().stream()
                .mapToInt(Projeto::getId).max().orElse(0) + 1;

        projeto.setId(proximoId);
        projeto.setNome(projeto.getNome().trim());
        projeto.setDescricao(projeto.getDescricao().trim());
        projeto.setResponsavel(usuarioCanonico(dados, projeto.getResponsavel()));

        dados.getProjetos().add(projeto);
        repository.salvar(dados);
    }

    public void atualizarProjeto(int id, String nome, String descricao,
            StatusProjeto status, Usuario responsavel) {

        Sessao.exigir(TipoUsuario::podeGerenciarProjetos, "editar projetos");

        GenovaDatabase dados = repository.carregar();
        Projeto projeto = obter(dados, id);

        validar(nome, descricao, status, responsavel, dados);

        projeto.setNome(nome.trim());
        projeto.setDescricao(descricao.trim());
        projeto.setStatus(status);
        projeto.setResponsavel(usuarioCanonico(dados, responsavel));

        repository.salvar(dados);
    }

    /** Exclui o projeto junto com todos os seus requisitos. */
    public void excluirProjeto(int id) {

        Sessao.exigir(TipoUsuario::podeGerenciarProjetos, "excluir projetos");

        GenovaDatabase dados = repository.carregar();
        Projeto projeto = obter(dados, id);

        dados.getProjetos().remove(projeto);
        repository.salvar(dados);
    }

    // ------------------------------------------------------------------

    private Projeto obter(GenovaDatabase dados, int id) {
        for (Projeto projeto : dados.getProjetos()) {
            if (projeto.getId() == id) {
                return projeto;
            }
        }
        throw new RegraNegocioException("Projeto não encontrado.");
    }

    private void validar(String nome, String descricao, StatusProjeto status,
            Usuario responsavel, GenovaDatabase dados) {

        if (nome == null || nome.trim().length() < 3) {
            throw new RegraNegocioException(
                    "Informe o nome do projeto (mínimo de 3 caracteres).");
        }

        if (descricao == null || descricao.isBlank()) {
            throw new RegraNegocioException("Informe a descrição do projeto.");
        }

        if (status == null) {
            throw new RegraNegocioException("Selecione o status do projeto.");
        }

        if (responsavel == null || usuarioCanonico(dados, responsavel) == null) {
            throw new RegraNegocioException("Selecione um responsável válido.");
        }
    }

    private Usuario usuarioCanonico(GenovaDatabase dados, Usuario usuario) {
        for (Usuario existente : dados.getUsuarios()) {
            if (existente.getId() == usuario.getId()) {
                return existente;
            }
        }
        return null;
    }
}
