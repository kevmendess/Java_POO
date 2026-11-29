package com.mycompany.gerenciamentorequisitos.service;

import com.mycompany.gerenciamentorequisitos.enums.TipoUsuario;
import com.mycompany.gerenciamentorequisitos.exception.RegraNegocioException;
import com.mycompany.gerenciamentorequisitos.model.GenovaDatabase;
import com.mycompany.gerenciamentorequisitos.model.Usuario;
import com.mycompany.gerenciamentorequisitos.repository.GenovaRepository;
import com.mycompany.gerenciamentorequisitos.repository.JsonRepository;
import com.mycompany.gerenciamentorequisitos.utils.SenhaUtil;

public class AutenticacaoService {

    public static final String LOGIN_PADRAO = "admin";
    public static final String SENHA_PADRAO = "admin123";

    private final GenovaRepository repository;

    public AutenticacaoService() {
        this(JsonRepository.getInstance());
    }

    public AutenticacaoService(GenovaRepository repository) {
        this.repository = repository;
    }

    /**
     * Garante que exista pelo menos um gerente de projeto, para que o
     * sistema nunca fique sem ninguém capaz de cadastrar usuários.
     *
     * @return true se o usuário padrão precisou ser criado
     */
    public boolean garantirUsuarioInicial() {

        GenovaDatabase dados = repository.carregar();

        for (Usuario usuario : dados.getUsuarios()) {
            if (usuario.getTipoUsuario() == TipoUsuario.GERENTE_DE_PROJETO) {
                return false;
            }
        }

        int proximoId = dados.getUsuarios().stream()
                .mapToInt(Usuario::getId).max().orElse(0) + 1;

        Usuario admin = new Usuario();
        admin.setId(proximoId);
        admin.setNome("Administrador");
        admin.setLogin(LOGIN_PADRAO);
        admin.setSenha(SenhaUtil.gerarHash(SENHA_PADRAO));
        admin.setTipoUsuario(TipoUsuario.GERENTE_DE_PROJETO);

        dados.getUsuarios().add(admin);
        repository.salvar(dados);

        return true;
    }

    public Usuario autenticar(String login, String senha) {

        if (login == null || login.isBlank() || senha == null || senha.isEmpty()) {
            throw new RegraNegocioException("Informe o login e a senha.");
        }

        for (Usuario usuario : repository.carregar().getUsuarios()) {
            if (usuario.getLogin() != null
                    && usuario.getLogin().equalsIgnoreCase(login.trim())
                    && SenhaUtil.verificar(senha, usuario.getSenha())) {

                Sessao.iniciar(usuario);
                return usuario;
            }
        }

        throw new RegraNegocioException("Login ou senha inválidos.");
    }

    public void sair() {
        Sessao.encerrar();
    }
}
