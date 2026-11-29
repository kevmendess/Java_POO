package com.mycompany.gerenciamentorequisitos.utils;

import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

/**
 * Criptografia de senhas (PBKDF2 com sal aleatório), usando apenas o JDK.
 * Formato armazenado: pbkdf2$iteracoes$sal$hash
 */
public final class SenhaUtil {

    private static final String PREFIXO = "pbkdf2";
    private static final int ITERACOES = 65_536;
    private static final int TAMANHO_SAL = 16;
    private static final int TAMANHO_HASH_BITS = 256;

    private SenhaUtil() {
    }

    public static String gerarHash(String senha) {
        byte[] sal = new byte[TAMANHO_SAL];
        new SecureRandom().nextBytes(sal);
        byte[] hash = derivar(senha, sal, ITERACOES);

        return PREFIXO + "$" + ITERACOES + "$"
                + Base64.getEncoder().encodeToString(sal) + "$"
                + Base64.getEncoder().encodeToString(hash);
    }

    public static boolean verificar(String senha, String armazenada) {
        if (senha == null || !estaCodificada(armazenada)) {
            return false;
        }

        String[] partes = armazenada.split("\\$");
        int iteracoes = Integer.parseInt(partes[1]);
        byte[] sal = Base64.getDecoder().decode(partes[2]);
        byte[] esperado = Base64.getDecoder().decode(partes[3]);

        return MessageDigest.isEqual(esperado, derivar(senha, sal, iteracoes));
    }

    /** Indica se o texto já está no formato de hash (e não é uma senha pura). */
    public static boolean estaCodificada(String valor) {
        return valor != null
                && valor.startsWith(PREFIXO + "$")
                && valor.split("\\$").length == 4;
    }

    private static byte[] derivar(String senha, byte[] sal, int iteracoes) {
        try {
            PBEKeySpec spec = new PBEKeySpec(
                    senha.toCharArray(), sal, iteracoes, TAMANHO_HASH_BITS);
            return SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256")
                    .generateSecret(spec).getEncoded();
        } catch (GeneralSecurityException e) {
            throw new IllegalStateException("Não foi possível processar a senha.", e);
        }
    }
}
