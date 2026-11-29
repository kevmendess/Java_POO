/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package com.mycompany.gerenciamentorequisitos.views;

import com.mycompany.gerenciamentorequisitos.model.Usuario;
import com.mycompany.gerenciamentorequisitos.service.DashboardService;
import com.mycompany.gerenciamentorequisitos.service.EntradaHistorico;
import com.mycompany.gerenciamentorequisitos.service.HistoricoService;
import com.mycompany.gerenciamentorequisitos.service.ResumoGeral;
import com.mycompany.gerenciamentorequisitos.service.Sessao;
import com.mycompany.gerenciamentorequisitos.utils.EstilosUI;
import com.mycompany.gerenciamentorequisitos.utils.Formatos;
import javax.swing.JLabel;
import javax.swing.JPanel;

/**
 *
 * @author kevin
 */
public class TelaDashboard extends javax.swing.JPanel {

    private final DashboardService dashboardService = new DashboardService();
    private final HistoricoService historicoService = new HistoricoService();

    /**
     * Creates new form TelaDashboard
     */
    public TelaDashboard() {
        initComponents();
        pnlCabecalho.setBorder(
                javax.swing.BorderFactory.createEmptyBorder(
                        25, 25, 0, 25
                )
        );

        pnlEstatisticas.setBorder(
                javax.swing.BorderFactory.createEmptyBorder(
                        0, 25, 0, 25
                )
        );

   
        pnlTituloAtividades.setBorder(
                javax.swing.BorderFactory.createEmptyBorder(
                        0, 25, 10, 25
                )
        );

        pnlListaAtividades.setBorder(
                javax.swing.BorderFactory.createEmptyBorder(
                        5, 25, 20, 25
                )
        );

        EstilosUI.painelFundo(this);
        EstilosUI.painelFundo(pnlDashboard);

        EstilosUI.titulo(lblTitulo);
        EstilosUI.texto(lblDescricao);

        pnlCabecalho.setBackground(EstilosUI.FUNDO);
        pnlEstatisticas.setBackground(EstilosUI.FUNDO);
        pnlAtividades.setBackground(EstilosUI.FUNDO);

        configurarCard(
                pnlCardProjetos,
                lblIconeProjetos,
                lblValorProjetos,
                lblDescricaoProjetos,
                new java.awt.Color(36, 84, 127)
        );

        configurarCard(
                pnlCardRequisitos,
                lblIconeRequisitos,
                lblValorRequisitos,
                lblDescricaoRequisitos,
                new java.awt.Color(40, 99, 68)
        );

        configurarCard(
                pnlCardUsuarios,
                lblIconeUsuarios,
                lblValorUsuarios,
                lblDescricaoUsuarios,
                new java.awt.Color(128, 93, 39)
        );

        configurarCard(
                pnlCardAlteracoes,
                lblIconeAlteracoes,
                lblValorAlteracoes,
                lblDescricaoAlteracoes,
                new java.awt.Color(99, 66, 138)
        );

        pnlTituloAtividades.setBackground(EstilosUI.FUNDO);
        EstilosUI.subtitulo(lblTituloAtividades);

        atualizar();
    }

    private void configurarCard(
            javax.swing.JPanel painel,
            javax.swing.JLabel icone,
            javax.swing.JLabel valor,
            javax.swing.JLabel descricao,
            java.awt.Color corValor) {

        painel.setBorder(
                javax.swing.BorderFactory.createCompoundBorder(
                        javax.swing.BorderFactory.createLineBorder(
                                EstilosUI.BORDA, 1
                        ),
                        javax.swing.BorderFactory.createEmptyBorder(
                                18, 18, 18, 18
                        )
                )
        );

        painel.setLayout(
                new javax.swing.BoxLayout(
                        painel, javax.swing.BoxLayout.Y_AXIS
                )
        );

        icone.setFont(new java.awt.Font(
                "Segoe UI", java.awt.Font.BOLD, 12
        ));
        icone.setForeground(EstilosUI.TEXTO_SECUNDARIO);
        icone.setAlignmentX(java.awt.Component.LEFT_ALIGNMENT);

        valor.setFont(new java.awt.Font(
                "Segoe UI", java.awt.Font.BOLD, 30
        ));
        valor.setForeground(corValor);
        valor.setAlignmentX(java.awt.Component.LEFT_ALIGNMENT);

        descricao.setFont(EstilosUI.NORMAL);
        descricao.setForeground(EstilosUI.TEXTO_SECUNDARIO);
        descricao.setAlignmentX(java.awt.Component.LEFT_ALIGNMENT);
    }

    private void adicionarAtividade(
            String titulo,
            String detalhes,
            String horario) {

        JPanel atividade = new JPanel(new java.awt.BorderLayout(15, 0));

        atividade.setBackground(EstilosUI.CARTAO);

        atividade.setBorder(
                javax.swing.BorderFactory.createCompoundBorder(
                        javax.swing.BorderFactory.createLineBorder(
                                EstilosUI.BORDA, 1
                        ),
                        javax.swing.BorderFactory.createEmptyBorder(
                                15, 20, 15, 20
                        )
                )
        );

        // Informações da atividade
        JPanel informacoes = new JPanel();
        informacoes.setBackground(EstilosUI.CARTAO);
        informacoes.setLayout(
                new javax.swing.BoxLayout(
                        informacoes, javax.swing.BoxLayout.Y_AXIS
                )
        );

        JLabel lblTitulo = new JLabel(titulo);
        lblTitulo.setFont(EstilosUI.BOTAO);
        lblTitulo.setForeground(EstilosUI.TEXTO);

        JLabel lblDetalhes = new JLabel(detalhes);
        lblDetalhes.setFont(EstilosUI.NORMAL);
        lblDetalhes.setForeground(EstilosUI.TEXTO_SECUNDARIO);

        informacoes.add(lblTitulo);
        informacoes.add(javax.swing.Box.createVerticalStrut(5));
        informacoes.add(lblDetalhes);

        // Horário
        JLabel lblHorario = new JLabel(horario);
        lblHorario.setFont(EstilosUI.NORMAL);
        lblHorario.setForeground(EstilosUI.TEXTO_SECUNDARIO);

        atividade.add(informacoes, java.awt.BorderLayout.CENTER);
        atividade.add(lblHorario, java.awt.BorderLayout.EAST);

        atividade.setMaximumSize(
                new java.awt.Dimension(Integer.MAX_VALUE, 85)
        );

        atividade.setAlignmentX(java.awt.Component.LEFT_ALIGNMENT);

        pnlListaAtividades.add(atividade);
        pnlListaAtividades.add(
                javax.swing.Box.createVerticalStrut(10)
        );
    }

    /** Atualiza os totais e as atividades recentes com os dados atuais. */
    public void atualizar() {

        ResumoGeral resumo = dashboardService.resumir();

        lblValorProjetos.setText(String.valueOf(resumo.getProjetos()));
        lblValorRequisitos.setText(String.valueOf(resumo.getRequisitos()));
        lblValorUsuarios.setText(String.valueOf(resumo.getUsuarios()));
        lblValorAlteracoes.setText(String.valueOf(resumo.getAlteracoes()));

        Usuario usuario = Sessao.getUsuario();
        lblDescricao.setText(usuario == null
                ? "Acompanhe as informações gerais do sistema"
                : "Olá, " + usuario.getNome() + ". Acompanhe as informações gerais do sistema.");

        pnlListaAtividades.removeAll();

        java.util.List<EntradaHistorico> recentes = historicoService.recentes(5);

        if (recentes.isEmpty()) {
            adicionarAtividade(
                    "Nenhuma atividade registrada ainda",
                    "As alterações feitas nos requisitos aparecerão aqui.",
                    "");
        }

        for (EntradaHistorico entrada : recentes) {
            adicionarAtividade(
                    entrada.getRequisito().getIdRequisito() + " — "
                            + entrada.getRequisito().getTitulo(),
                    entrada.getAlteracao().getDescricaoMudanca() + "  •  "
                            + Formatos.textoOuTraco(entrada.getAlteracao().getNomeUsuario())
                            + "  •  " + entrada.getProjeto().getNome(),
                    Formatos.dataHora(entrada.getAlteracao().getDataHora()));
        }

        pnlListaAtividades.revalidate();
        pnlListaAtividades.repaint();
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlDashboard = new javax.swing.JPanel();
        pnlCabecalho = new javax.swing.JPanel();
        lblTitulo = new javax.swing.JLabel();
        lblDescricao = new javax.swing.JLabel();
        pnlCorpo = new javax.swing.JPanel();
        pnlEstatisticas = new javax.swing.JPanel();
        pnlCardProjetos = new javax.swing.JPanel();
        lblIconeProjetos = new javax.swing.JLabel();
        lblValorProjetos = new javax.swing.JLabel();
        lblDescricaoProjetos = new javax.swing.JLabel();
        pnlCardRequisitos = new javax.swing.JPanel();
        lblIconeRequisitos = new javax.swing.JLabel();
        lblValorRequisitos = new javax.swing.JLabel();
        lblDescricaoRequisitos = new javax.swing.JLabel();
        pnlCardUsuarios = new javax.swing.JPanel();
        lblIconeUsuarios = new javax.swing.JLabel();
        lblValorUsuarios = new javax.swing.JLabel();
        lblDescricaoUsuarios = new javax.swing.JLabel();
        pnlCardAlteracoes = new javax.swing.JPanel();
        lblIconeAlteracoes = new javax.swing.JLabel();
        lblValorAlteracoes = new javax.swing.JLabel();
        lblDescricaoAlteracoes = new javax.swing.JLabel();
        pnlAtividades = new javax.swing.JPanel();
        pnlTituloAtividades = new javax.swing.JPanel();
        lblTituloAtividades = new javax.swing.JLabel();
        pnlListaAtividades = new javax.swing.JPanel();

        setBackground(new java.awt.Color(242, 247, 250));
        setLayout(new java.awt.BorderLayout());

        pnlDashboard.setBackground(new java.awt.Color(242, 247, 250));
        pnlDashboard.setLayout(new java.awt.BorderLayout());

        lblTitulo.setText("Visão Geral");

        lblDescricao.setText("Acompanhe as informações gerais do sistema");

        javax.swing.GroupLayout pnlCabecalhoLayout = new javax.swing.GroupLayout(pnlCabecalho);
        pnlCabecalho.setLayout(pnlCabecalhoLayout);
        pnlCabecalhoLayout.setHorizontalGroup(
            pnlCabecalhoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlCabecalhoLayout.createSequentialGroup()
                .addGroup(pnlCabecalhoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTitulo)
                    .addComponent(lblDescricao))
                .addGap(0, 602, Short.MAX_VALUE))
        );
        pnlCabecalhoLayout.setVerticalGroup(
            pnlCabecalhoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlCabecalhoLayout.createSequentialGroup()
                .addComponent(lblTitulo)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblDescricao)
                .addContainerGap(42, Short.MAX_VALUE))
        );

        pnlDashboard.add(pnlCabecalho, java.awt.BorderLayout.NORTH);

        pnlCorpo.setLayout(new java.awt.BorderLayout());

        pnlEstatisticas.setBackground(new java.awt.Color(242, 247, 250));
        pnlEstatisticas.setLayout(new java.awt.GridLayout(1, 4, 15, 0));

        pnlCardProjetos.setBackground(new java.awt.Color(232, 241, 250));
        pnlCardProjetos.setLayout(new javax.swing.BoxLayout(pnlCardProjetos, javax.swing.BoxLayout.Y_AXIS));

        lblIconeProjetos.setText("PROJETOS");
        pnlCardProjetos.add(lblIconeProjetos);

        lblValorProjetos.setText("0");
        pnlCardProjetos.add(lblValorProjetos);

        lblDescricaoProjetos.setText("Projetos cadastrados");
        pnlCardProjetos.add(lblDescricaoProjetos);

        pnlEstatisticas.add(pnlCardProjetos);

        pnlCardRequisitos.setBackground(new java.awt.Color(233, 243, 238));
        pnlCardRequisitos.setLayout(new javax.swing.BoxLayout(pnlCardRequisitos, javax.swing.BoxLayout.Y_AXIS));

        lblIconeRequisitos.setText("REQUISITOS");
        pnlCardRequisitos.add(lblIconeRequisitos);

        lblValorRequisitos.setText("0");
        pnlCardRequisitos.add(lblValorRequisitos);

        lblDescricaoRequisitos.setText("Requisitos registrados");
        pnlCardRequisitos.add(lblDescricaoRequisitos);

        pnlEstatisticas.add(pnlCardRequisitos);

        pnlCardUsuarios.setBackground(new java.awt.Color(245, 239, 228));
        pnlCardUsuarios.setLayout(new javax.swing.BoxLayout(pnlCardUsuarios, javax.swing.BoxLayout.Y_AXIS));

        lblIconeUsuarios.setText("USUÁRIOS");
        pnlCardUsuarios.add(lblIconeUsuarios);

        lblValorUsuarios.setText("0");
        pnlCardUsuarios.add(lblValorUsuarios);

        lblDescricaoUsuarios.setText("Usuários cadastrados");
        pnlCardUsuarios.add(lblDescricaoUsuarios);

        pnlEstatisticas.add(pnlCardUsuarios);

        pnlCardAlteracoes.setBackground(new java.awt.Color(240, 235, 247));
        pnlCardAlteracoes.setLayout(new javax.swing.BoxLayout(pnlCardAlteracoes, javax.swing.BoxLayout.Y_AXIS));

        lblIconeAlteracoes.setText("ALTERAÇÕES");
        pnlCardAlteracoes.add(lblIconeAlteracoes);

        lblValorAlteracoes.setText("24");
        pnlCardAlteracoes.add(lblValorAlteracoes);

        lblDescricaoAlteracoes.setText("Modificações registradas");
        pnlCardAlteracoes.add(lblDescricaoAlteracoes);

        pnlEstatisticas.add(pnlCardAlteracoes);

        pnlCorpo.add(pnlEstatisticas, java.awt.BorderLayout.NORTH);

        pnlAtividades.setLayout(new java.awt.BorderLayout());

        lblTituloAtividades.setText("Atividades recentes");

        javax.swing.GroupLayout pnlTituloAtividadesLayout = new javax.swing.GroupLayout(pnlTituloAtividades);
        pnlTituloAtividades.setLayout(pnlTituloAtividadesLayout);
        pnlTituloAtividadesLayout.setHorizontalGroup(
            pnlTituloAtividadesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlTituloAtividadesLayout.createSequentialGroup()
                .addComponent(lblTituloAtividades)
                .addGap(0, 742, Short.MAX_VALUE))
        );
        pnlTituloAtividadesLayout.setVerticalGroup(
            pnlTituloAtividadesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlTituloAtividadesLayout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addComponent(lblTituloAtividades)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pnlAtividades.add(pnlTituloAtividades, java.awt.BorderLayout.NORTH);

        pnlListaAtividades.setBackground(new java.awt.Color(245, 247, 250));
        pnlListaAtividades.setLayout(new javax.swing.BoxLayout(pnlListaAtividades, javax.swing.BoxLayout.Y_AXIS));
        pnlAtividades.add(pnlListaAtividades, java.awt.BorderLayout.CENTER);

        pnlCorpo.add(pnlAtividades, java.awt.BorderLayout.CENTER);

        pnlDashboard.add(pnlCorpo, java.awt.BorderLayout.CENTER);

        add(pnlDashboard, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel lblDescricao;
    private javax.swing.JLabel lblDescricaoAlteracoes;
    private javax.swing.JLabel lblDescricaoProjetos;
    private javax.swing.JLabel lblDescricaoRequisitos;
    private javax.swing.JLabel lblDescricaoUsuarios;
    private javax.swing.JLabel lblIconeAlteracoes;
    private javax.swing.JLabel lblIconeProjetos;
    private javax.swing.JLabel lblIconeRequisitos;
    private javax.swing.JLabel lblIconeUsuarios;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JLabel lblTituloAtividades;
    private javax.swing.JLabel lblValorAlteracoes;
    private javax.swing.JLabel lblValorProjetos;
    private javax.swing.JLabel lblValorRequisitos;
    private javax.swing.JLabel lblValorUsuarios;
    private javax.swing.JPanel pnlAtividades;
    private javax.swing.JPanel pnlCabecalho;
    private javax.swing.JPanel pnlCardAlteracoes;
    private javax.swing.JPanel pnlCardProjetos;
    private javax.swing.JPanel pnlCardRequisitos;
    private javax.swing.JPanel pnlCardUsuarios;
    private javax.swing.JPanel pnlCorpo;
    private javax.swing.JPanel pnlDashboard;
    private javax.swing.JPanel pnlEstatisticas;
    private javax.swing.JPanel pnlListaAtividades;
    private javax.swing.JPanel pnlTituloAtividades;
    // End of variables declaration//GEN-END:variables

}
