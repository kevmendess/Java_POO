package com.mycompany.gerenciamentorequisitos.views;

import com.mycompany.gerenciamentorequisitos.Main;
import com.mycompany.gerenciamentorequisitos.model.Projeto;
import com.mycompany.gerenciamentorequisitos.model.Usuario;
import com.mycompany.gerenciamentorequisitos.service.AutenticacaoService;
import com.mycompany.gerenciamentorequisitos.service.Sessao;
import com.mycompany.gerenciamentorequisitos.utils.EstilosUI;
import com.mycompany.gerenciamentorequisitos.utils.Mensagens;
import java.awt.CardLayout;

public class TelaPrincipal extends javax.swing.JFrame {

    private static final String TELA_DASHBOARD = "dashboard";
    private static final String TELA_PROJETOS = "projetos";
    private static final String TELA_REQUISITOS = "requisitos";
    private static final String TELA_HISTORICO = "historico";
    private static final String TELA_USUARIOS = "usuarios";
    private static final String TELA_DETALHES = "detalhesProjeto";

    private TelaDashboard telaDashboard;
    private TelaProjetos telaProjetos;
    private TelaRequisitos telaRequisitos;
    private TelaHistorico telaHistorico;
    private TelaUsuarios telaUsuarios;
    private TelaDetalhesProjeto telaDetalhes;

    public TelaPrincipal() {
        initComponents();

        javax.swing.JScrollPane scrConteudo =
                new javax.swing.JScrollPane(pnlConteudo);

        scrConteudo.setVerticalScrollBarPolicy(
                javax.swing.JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrConteudo.setHorizontalScrollBarPolicy(
                javax.swing.JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrConteudo.getVerticalScrollBar().setUnitIncrement(16);
        scrConteudo.setBorder(null);

        // Substitui o painel central pelo painel com rolagem
        pnlPrincipal.remove(pnlConteudo);
        pnlPrincipal.add(scrConteudo, java.awt.BorderLayout.CENTER);

        setTitle("GenNOVA - Gerenciamento de Requisitos");
        setExtendedState(javax.swing.JFrame.MAXIMIZED_BOTH);
        setLocationRelativeTo(null);
        setMinimumSize(new java.awt.Dimension(1000, 650));

        EstilosUI.painelFundo(pnlPrincipal);
        pnlMenuLateral.setBackground(EstilosUI.MENU);

        lblLogo.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 22));
        lblLogo.setForeground(java.awt.Color.WHITE);
        lblLogo.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 0, 25, 0));

        for (javax.swing.JButton botao : new javax.swing.JButton[]{
            btnVisaoGeral, btnProjetos, btnRequisitos, btnHistorico, btnUsuarios, btnSair}) {

            EstilosUI.botaoMenu(botao);
            configurarBotaoMenu(botao);
        }

        pnlMenuLateral.setBorder(
                javax.swing.BorderFactory.createEmptyBorder(25, 15, 20, 15));

        lblUsuarioLogado.setFont(EstilosUI.NORMAL);
        lblUsuarioLogado.setForeground(new java.awt.Color(190, 205, 222));
        lblUsuarioLogado.setBorder(
                javax.swing.BorderFactory.createEmptyBorder(30, 12, 8, 12));

        Usuario usuario = Sessao.getUsuario();
        if (usuario != null) {
            lblUsuarioLogado.setText("<html><b>" + escapar(usuario.getNome())
                    + "</b><br>" + usuario.getTipoUsuario().getRotulo() + "</html>");
        }

        // Somente o gerente de projeto gerencia usuários
        btnUsuarios.setVisible(Sessao.podeGerenciarUsuarios());

        configurarTelas();
    }

    private String escapar(String texto) {
        return texto.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
    }

    private void configurarBotaoMenu(javax.swing.JButton botao) {

        botao.setMaximumSize(new java.awt.Dimension(Integer.MAX_VALUE, 45));
        botao.setAlignmentX(java.awt.Component.LEFT_ALIGNMENT);
        botao.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 12, 10, 12));
    }

    private void configurarTelas() {

        telaDashboard = new TelaDashboard();
        telaProjetos = new TelaProjetos();
        telaRequisitos = new TelaRequisitos();
        telaHistorico = new TelaHistorico();

        pnlConteudo.add(telaDashboard, TELA_DASHBOARD);
        pnlConteudo.add(telaProjetos, TELA_PROJETOS);
        pnlConteudo.add(telaRequisitos, TELA_REQUISITOS);
        pnlConteudo.add(telaHistorico, TELA_HISTORICO);

        if (Sessao.podeGerenciarUsuarios()) {
            telaUsuarios = new TelaUsuarios();
            pnlConteudo.add(telaUsuarios, TELA_USUARIOS);
        }

        mostrar(TELA_DASHBOARD);
    }

    /** Exibe uma tela, atualizando antes os dados que ela mostra. */
    private void mostrar(String tela) {

        if (!TELA_DETALHES.equals(tela)) {
            removerDetalhes();
        }

        switch (tela) {
            case TELA_DASHBOARD:
                telaDashboard.atualizar();
                break;
            case TELA_PROJETOS:
                telaProjetos.atualizar();
                break;
            case TELA_REQUISITOS:
                telaRequisitos.atualizar();
                break;
            case TELA_HISTORICO:
                telaHistorico.atualizar();
                break;
            case TELA_USUARIOS:
                telaUsuarios.atualizar();
                break;
            default:
                break;
        }

        ((CardLayout) pnlConteudo.getLayout()).show(pnlConteudo, tela);
    }

    private void removerDetalhes() {

        if (telaDetalhes != null) {
            pnlConteudo.remove(telaDetalhes);
            telaDetalhes = null;
        }
    }

    public void abrirDetalhesProjeto(Projeto projeto) {

        removerDetalhes();

        telaDetalhes = new TelaDetalhesProjeto(projeto);
        pnlConteudo.add(telaDetalhes, TELA_DETALHES);

        mostrar(TELA_DETALHES);
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlPrincipal = new javax.swing.JPanel();
        pnlMenuLateral = new javax.swing.JPanel();
        lblLogo = new javax.swing.JLabel();
        btnVisaoGeral = new javax.swing.JButton();
        btnProjetos = new javax.swing.JButton();
        btnRequisitos = new javax.swing.JButton();
        btnHistorico = new javax.swing.JButton();
        btnUsuarios = new javax.swing.JButton();
        lblUsuarioLogado = new javax.swing.JLabel();
        btnSair = new javax.swing.JButton();
        pnlConteudo = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        pnlPrincipal.setLayout(new java.awt.BorderLayout());

        pnlMenuLateral.setBackground(java.awt.SystemColor.menu);
        pnlMenuLateral.setPreferredSize(new java.awt.Dimension(220, 100));
        pnlMenuLateral.setLayout(new javax.swing.BoxLayout(pnlMenuLateral, javax.swing.BoxLayout.Y_AXIS));

        lblLogo.setText("GenNOVA");
        pnlMenuLateral.add(lblLogo);

        btnVisaoGeral.setText("Visão Geral");
        btnVisaoGeral.addActionListener(this::btnVisaoGeralActionPerformed);
        pnlMenuLateral.add(btnVisaoGeral);

        btnProjetos.setText("Projetos");
        btnProjetos.addActionListener(this::btnProjetosActionPerformed);
        pnlMenuLateral.add(btnProjetos);

        btnRequisitos.setText("Requisitos");
        btnRequisitos.addActionListener(this::btnRequisitosActionPerformed);
        pnlMenuLateral.add(btnRequisitos);

        btnHistorico.setText("Histórico");
        btnHistorico.addActionListener(this::btnHistoricoActionPerformed);
        pnlMenuLateral.add(btnHistorico);

        btnUsuarios.setText("Usuários");
        btnUsuarios.addActionListener(this::btnUsuariosActionPerformed);
        pnlMenuLateral.add(btnUsuarios);

        lblUsuarioLogado.setText("Usuário");
        pnlMenuLateral.add(lblUsuarioLogado);

        btnSair.setText("Sair");
        btnSair.addActionListener(this::btnSairActionPerformed);
        pnlMenuLateral.add(btnSair);

        pnlPrincipal.add(pnlMenuLateral, java.awt.BorderLayout.WEST);

        pnlConteudo.setBackground(new java.awt.Color(245, 247, 250));
        pnlConteudo.setLayout(new java.awt.CardLayout());
        pnlPrincipal.add(pnlConteudo, java.awt.BorderLayout.CENTER);

        getContentPane().setLayout(new java.awt.BorderLayout());

        getContentPane().add(pnlPrincipal, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnHistoricoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHistoricoActionPerformed
        mostrar(TELA_HISTORICO);
    }//GEN-LAST:event_btnHistoricoActionPerformed

    private void btnProjetosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnProjetosActionPerformed
        mostrar(TELA_PROJETOS);
    }//GEN-LAST:event_btnProjetosActionPerformed

    private void btnRequisitosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRequisitosActionPerformed
        mostrar(TELA_REQUISITOS);
    }//GEN-LAST:event_btnRequisitosActionPerformed

    private void btnSairActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSairActionPerformed
        if (!Mensagens.confirmar(this, "Deseja sair do sistema?")) {
            return;
        }

        new AutenticacaoService().sair();
        dispose();
        Main.abrirLogin();
    }//GEN-LAST:event_btnSairActionPerformed

    private void btnUsuariosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUsuariosActionPerformed
        mostrar(TELA_USUARIOS);
    }//GEN-LAST:event_btnUsuariosActionPerformed

    private void btnVisaoGeralActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVisaoGeralActionPerformed
        mostrar(TELA_DASHBOARD);
    }//GEN-LAST:event_btnVisaoGeralActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnHistorico;
    private javax.swing.JButton btnProjetos;
    private javax.swing.JButton btnSair;
    private javax.swing.JButton btnRequisitos;
    private javax.swing.JButton btnUsuarios;
    private javax.swing.JButton btnVisaoGeral;
    private javax.swing.JLabel lblLogo;
    private javax.swing.JLabel lblUsuarioLogado;
    private javax.swing.JPanel pnlConteudo;
    private javax.swing.JPanel pnlMenuLateral;
    private javax.swing.JPanel pnlPrincipal;
    // End of variables declaration//GEN-END:variables
}
