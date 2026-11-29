package com.mycompany.gerenciamentorequisitos.utils;

import java.awt.Component;
import javax.swing.JOptionPane;

/**
 * Atalhos para os diálogos padrão do Swing (JOptionPane),
 * mantendo títulos e ícones consistentes em todo o sistema.
 */
public final class Mensagens {

    private Mensagens() {
    }

    public static void informacao(Component pai, String mensagem) {
        JOptionPane.showMessageDialog(pai, mensagem, "GenNOVA",
                JOptionPane.INFORMATION_MESSAGE);
    }

    public static void aviso(Component pai, String mensagem) {
        JOptionPane.showMessageDialog(pai, mensagem, "Atenção",
                JOptionPane.WARNING_MESSAGE);
    }

    public static void erro(Component pai, String mensagem) {
        JOptionPane.showMessageDialog(pai, mensagem, "Erro",
                JOptionPane.ERROR_MESSAGE);
    }

    public static boolean confirmar(Component pai, String mensagem) {
        return JOptionPane.showConfirmDialog(pai, mensagem, "Confirmação",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE) == JOptionPane.YES_OPTION;
    }
}
