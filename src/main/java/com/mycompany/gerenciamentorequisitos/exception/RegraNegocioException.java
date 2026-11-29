package com.mycompany.gerenciamentorequisitos.exception;

/**
 * Violação de uma regra do sistema (campo inválido, registro duplicado etc.).
 * A mensagem é amigável e pode ser exibida diretamente ao usuário.
 */
public class RegraNegocioException extends RuntimeException {

    public RegraNegocioException(String mensagem) {
        super(mensagem);
    }
}
