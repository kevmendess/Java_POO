package com.mycompany.gerenciamentorequisitos.service;

import com.mycompany.gerenciamentorequisitos.enums.TipoUsuario;
import com.mycompany.gerenciamentorequisitos.exception.AcessoNegadoException;
import com.mycompany.gerenciamentorequisitos.model.Usuario;
import java.util.function.Predicate;

/**
 * Guarda o usuário logado e centraliza a checagem de permissões.
 */
public final class Sessao {

    private static Usuario usuarioLogado;

    private Sessao() {
    }

    public static void iniciar(Usuario usuario) {
        usuarioLogado = usuario;
    }

    public static void encerrar() {
        usuarioLogado = null;
    }

    public static Usuario getUsuario() {
        return usuarioLogado;
    }

    public static boolean estaLogado() {
        return usuarioLogado != null;
    }

    public static TipoUsuario getTipo() {
        return usuarioLogado == null ? null : usuarioLogado.getTipoUsuario();
    }

    public static boolean permite(Predicate<TipoUsuario> regra) {
        TipoUsuario tipo = getTipo();
        return tipo != null && regra.test(tipo);
    }

    public static boolean podeGerenciarUsuarios() {
        return permite(TipoUsuario::podeGerenciarUsuarios);
    }

    public static boolean podeGerenciarProjetos() {
        return permite(TipoUsuario::podeGerenciarProjetos);
    }

    public static boolean podeEditarRequisitos() {
        return permite(TipoUsuario::podeEditarRequisitos);
    }

    public static boolean podeExcluirRequisitos() {
        return permite(TipoUsuario::podeExcluirRequisitos);
    }

    /** Lança AcessoNegadoException se o perfil atual não cumprir a regra. */
    public static void exigir(Predicate<TipoUsuario> regra, String acao) {
        if (!permite(regra)) {
            String perfil = getTipo() == null ? "sem login" : getTipo().getRotulo();
            throw new AcessoNegadoException(
                    "Seu perfil (" + perfil + ") não permite " + acao + ".");
        }
    }
}
