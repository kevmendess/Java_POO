package com.mycompany.gerenciamentorequisitos.exception;

/**
 * O perfil do usuário logado não permite a operação solicitada.
 */
public class AcessoNegadoException extends RegraNegocioException {

    public AcessoNegadoException(String mensagem) {
        super(mensagem);
    }
}
