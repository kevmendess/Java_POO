package com.mycompany.gerenciamentorequisitos;

import com.formdev.flatlaf.FlatLightLaf;
import com.mycompany.gerenciamentorequisitos.telas.Usuarios.TelaLogin;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class Main {

    public static void main(String[] args) {

        // Configuração do tema
        FlatLightLaf.setup();

        // Personalização geral
        UIManager.put("Component.arc", 10);
        UIManager.put("Button.arc", 10);
        UIManager.put("TextComponent.arc", 8);

        // Inicialização da aplicação
        SwingUtilities.invokeLater(() -> {
            new TelaLogin().setVisible(true);
        });
    }
}