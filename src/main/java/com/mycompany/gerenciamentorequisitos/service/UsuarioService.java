package com.mycompany.gerenciamentorequisitos.service;

import com.mycompany.gerenciamentorequisitos.enums.TipoUsuario;
import com.mycompany.gerenciamentorequisitos.exception.RegraNegocioException;
import com.mycompany.gerenciamentorequisitos.model.GenovaDatabase;
import com.mycompany.gerenciamentorequisitos.model.Projeto;
import com.mycompany.gerenciamentorequisitos.model.Usuario;
import com.mycompany.gerenciamentorequisitos.repository.GenovaRepository;
import com.mycompany.gerenciamentorequisitos.repository.JsonRepository;
import com.mycompany.gerenciamentorequisitos.utils.SenhaUtil;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public class UsuarioService {

    private static final Pattern LOGIN_VALIDO = Pattern.compile("[A-Za-z0-9._-]{3,30}");
    private static final int TAMANHO_MINIMO_SENHA = 4;

    private final GenovaRepository repository;

    public UsuarioService() {
        this(JsonRepository.getInstance());
    }

    public UsuarioService(GenovaRepository repository) {
        this.repository = repository;
    }

    public List<Usuario> listarUsuarios() {
        return new ArrayList<>(repository.carregar().getUsuarios());
    }

    public Usuario buscarPorId(int id) {
        for (Usuario usuario : repository.carregar().getUsuarios()) {
            if (usuario.getId() == id) {
                return usuario;
            }
        }
        return null;
    }

    /**
     * Cadastra um usuário. O campo senha do objeto recebido deve conter a
     * senha digitada; ela é criptografada antes de ser gravada.
     */
    public void cadastrarUsuario(Usuario usuario) {

        Sessao.exigir(TipoUsuario::podeGerenciarUsuarios, "cadastrar usuários");

        GenovaDatabase dados = repository.carregar();

        validarDados(usuario.getNome(), usuario.getLogin(),
                usuario.getTipoUsuario(), dados, null);
        validarSenha(usuario.getSenha());

        int proximoId = dados.getUsuarios().stream()
                .mapToInt(Usuario::getId).max().orElse(0) + 1;

        usuario.setId(proximoId);
        usuario.setNome(usuario.getNome().trim());
        usuario.setLogin(usuario.getLogin().trim());
        usuario.setSenha(SenhaUtil.gerarHash(usuario.getSenha()));

        dados.getUsuarios().add(usuario);
        repository.salvar(dados);
    }

    /**
     * Atualiza um usuário existente.
     *
     * @param novaSenha deixe nulo ou vazio para manter a senha atual
     */
    public void atualizarUsuario(int id, String nome, String login,
            TipoUsuario tipo, String novaSenha) {

        Sessao.exigir(TipoUsuario::podeGerenciarUsuarios, "editar usuários");

        GenovaDatabase dados = repository.carregar();
        Usuario usuario = obter(dados, id);

        validarDados(nome, login, tipo, dados, usuario);

        boolean senhaInformada = novaSenha != null && !novaSenha.isEmpty();
        if (senhaInformada) {
            validarSenha(novaSenha);
        }

        if (usuario.getTipoUsuario() == TipoUsuario.GERENTE_DE_PROJETO
                && tipo != TipoUsuario.GERENTE_DE_PROJETO
                && contarGerentes(dados) <= 1) {
            throw new RegraNegocioException(
                    "O sistema precisa manter pelo menos um gerente de projeto.");
        }

        usuario.setNome(nome.trim());
        usuario.setLogin(login.trim());
        usuario.setTipoUsuario(tipo);

        if (senhaInformada) {
            usuario.setSenha(SenhaUtil.gerarHash(novaSenha));
        }

        repository.salvar(dados);
    }

    public void excluirUsuario(int id) {

        Sessao.exigir(TipoUsuario::podeGerenciarUsuarios, "excluir usuários");

        GenovaDatabase dados = repository.carregar();
        Usuario usuario = obter(dados, id);

        if (Sessao.getUsuario() != null && Sessao.getUsuario().getId() == id) {
            throw new RegraNegocioException(
                    "Você não pode excluir o usuário que está logado.");
        }

        if (usuario.getTipoUsuario() == TipoUsuario.GERENTE_DE_PROJETO
                && contarGerentes(dados) <= 1) {
            throw new RegraNegocioException(
                    "O sistema precisa manter pelo menos um gerente de projeto.");
        }

        for (Projeto projeto : dados.getProjetos()) {
            if (projeto.getResponsavel() != null
                    && projeto.getResponsavel().getId() == id) {
                throw new RegraNegocioException(
                        "O usuário é responsável pelo projeto \"" + projeto.getNome()
                        + "\". Troque o responsável antes de excluí-lo.");
            }
        }

        dados.getUsuarios().remove(usuario);
        repository.salvar(dados);
    }

    // ------------------------------------------------------------------

    private Usuario obter(GenovaDatabase dados, int id) {
        for (Usuario usuario : dados.getUsuarios()) {
            if (usuario.getId() == id) {
                return usuario;
            }
        }
        throw new RegraNegocioException("Usuário não encontrado.");
    }

    private long contarGerentes(GenovaDatabase dados) {
        return dados.getUsuarios().stream()
                .filter(u -> u.getTipoUsuario() == TipoUsuario.GERENTE_DE_PROJETO)
                .count();
    }

    private void validarDados(String nome, String login, TipoUsuario tipo,
            GenovaDatabase dados, Usuario atual) {

        if (nome == null || nome.trim().length() < 3) {
            throw new RegraNegocioException(
                    "Informe o nome do usuário (mínimo de 3 caracteres).");
        }

        if (login == null || !LOGIN_VALIDO.matcher(login.trim()).matches()) {
            throw new RegraNegocioException(
                    "O login deve ter de 3 a 30 caracteres, usando apenas "
                    + "letras, números, ponto, hífen ou sublinhado.");
        }

        if (tipo == null) {
            throw new RegraNegocioException("Selecione o tipo de usuário.");
        }

        for (Usuario existente : dados.getUsuarios()) {
            if (existente != atual
                    && existente.getLogin().equalsIgnoreCase(login.trim())) {
                throw new RegraNegocioException(
                        "Já existe um usuário com o login \"" + login.trim() + "\".");
            }
        }
    }

    private void validarSenha(String senha) {
        if (senha == null || senha.length() < TAMANHO_MINIMO_SENHA) {
            throw new RegraNegocioException(
                    "A senha deve ter pelo menos " + TAMANHO_MINIMO_SENHA + " caracteres.");
        }
    }
}
