package com.mycompany.gerenciamentorequisitos;

import com.formdev.flatlaf.FlatLightLaf;
import com.mycompany.gerenciamentorequisitos.service.AutenticacaoService;
import com.mycompany.gerenciamentorequisitos.utils.EstilosUI;
import com.mycompany.gerenciamentorequisitos.utils.Mensagens;
import com.mycompany.gerenciamentorequisitos.views.TelaLogin;
import com.mycompany.gerenciamentorequisitos.views.TelaPrincipal;
import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {

        // Tema visual
        FlatLightLaf.setup();
        EstilosUI.configurarTema();

        SwingUtilities.invokeLater(Main::abrirLogin);
    }

    public static void abrirLogin() {

        try {
            AutenticacaoService autenticacao = new AutenticacaoService();
            boolean primeiroAcesso = autenticacao.garantirUsuarioInicial();

            TelaLogin login = new TelaLogin(null, true, primeiroAcesso);
            login.setVisible(true);

            if (login.isAutenticado()) {
                TelaPrincipal principal = new TelaPrincipal();

                principal.setVisible(true);
                principal.setExtendedState(
                        javax.swing.JFrame.MAXIMIZED_BOTH
                );

            } else {
                System.exit(0);
            }

        } catch (IllegalStateException e) {
            Mensagens.erro(null, e.getMessage());
            System.exit(1);
        }
    }
}
