package com.mycompany.gerenciamentorequisitos;

import com.formdev.flatlaf.FlatLightLaf;
import com.mycompany.gerenciamentorequisitos.views.TelaPrincipal;
import com.mycompany.gerenciamentorequisitos.utils.EstilosUI;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class Main {

    public static void main(String[] args) {

        // Configuração do tema
        FlatLightLaf.setup();

        // Personalização geral
        EstilosUI.configurarTema();

        // Inicialização da aplicação
        SwingUtilities.invokeLater(() -> {
            new TelaPrincipal().setVisible(true);
        });
    }
}