/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package com.mycompany.gerenciamentorequisitos.views;

import com.mycompany.gerenciamentorequisitos.model.Projeto;
import com.mycompany.gerenciamentorequisitos.enums.StatusProjeto;
import com.mycompany.gerenciamentorequisitos.enums.StatusRequisito;
import java.time.format.DateTimeFormatter;

import com.mycompany.gerenciamentorequisitos.utils.EstilosUI;

import com.mycompany.gerenciamentorequisitos.model.Requisito;
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.BorderFactory;

/**
 *
 * @author xnd
 */
public class TelaDetalhesProjeto extends javax.swing.JPanel {

    private final Projeto projeto;
    
    /**
     * Creates new form TelaDetalhesProjeto
     */
    public TelaDetalhesProjeto(Projeto projeto) {
        this.projeto = projeto;

        initComponents();

        configurarListaRequisitos();
        atualizarInformacoesProjeto();
        carregarRequisitos();
    }
    
    public Projeto getProjeto() {
        return projeto;
    }
    
    
    private void atualizarInformacoesProjeto() {

        // Nome do projeto
        txtNomeProjeto.setText(projeto.getNome());

        // Identificação e data de criação
        DateTimeFormatter formatoData =
                DateTimeFormatter.ofPattern("dd/MM/yyyy");

        String dataCriacao = projeto.getDataCriacao() != null
                ? projeto.getDataCriacao().format(formatoData)
                : "Não informada";

        txtSubTitulo.setText(
                "ID " + projeto.getId()
                + " - Criado em " + dataCriacao
        );

        // Status do projeto
        txtStatusProjeto.setText(
                formatarStatusProjeto(projeto.getStatus())
        );

        // Descrição
        txtDescricaoProjeto.setText(
                projeto.getDescricao() != null
                        ? projeto.getDescricao()
                        : "Sem descrição"
        );

        // Responsável
        if (projeto.getResponsavel() != null) {
            txtResponsavelProjeto.setText(
                    projeto.getResponsavel().getNome()
            );
        } else {
            txtResponsavelProjeto.setText("Não definido");
        }

        // Estatísticas dos requisitos
        int totalRequisitos = 0;
        int requisitosConcluidos = 0;

        if (projeto.getRequisitos() != null) {

            for (Requisito requisito : projeto.getRequisitos()) {

                totalRequisitos++;

                if (requisito.getStatus() == StatusRequisito.CONCLUIDO) {
                    requisitosConcluidos++;
                }
            }
        }

        txtNumeroRequisitos.setText(
                String.valueOf(totalRequisitos)
        );

        txtNumeroRequisitosConcluidos.setText(
                String.valueOf(requisitosConcluidos)
        );
    }

    private String formatarStatusProjeto(StatusProjeto status) {

        if (status == null) {
            return "Não definido";
        }

        switch (status) {
            case PLANEJAMENTO:
                return "Planejamento";

            case EM_ANDAMENTO:
                return "Em andamento";

            case EM_PAUSA:
                return "Em pausa";

            case CONCLUIDO:
                return "Concluído";

            case CANCELADO:
                return "Cancelado";

            default:
                return status.toString();
        }
    }

    
    private void configurarListaRequisitos() {

        // Organiza os requisitos verticalmente
        pnlListaRequisitos.setLayout(
                new BoxLayout(pnlListaRequisitos, BoxLayout.Y_AXIS)
        );

        // Espaçamento interno
        pnlListaRequisitos.setBorder(
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        );
        
        pnlListaRequisitos.setAlignmentX(Component.LEFT_ALIGNMENT);

        pnlListaRequisitos.setMinimumSize(
                new Dimension(0, 0)
        );

        // Cores
        pnlListaRequisitos.setBackground(EstilosUI.FUNDO);

        scrRequisitos.setBackground(EstilosUI.FUNDO);

        scrRequisitos.getViewport().setBackground(EstilosUI.FUNDO);

        // Configuração das barras de rolagem
        scrRequisitos.setVerticalScrollBarPolicy(
                javax.swing.JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED
        );

        scrRequisitos.setHorizontalScrollBarPolicy(
                javax.swing.JScrollPane.HORIZONTAL_SCROLLBAR_NEVER
        );

        // Remove a borda padrão
        scrRequisitos.setBorder(null);
        
        scrRequisitos.getViewport().setScrollMode(
            javax.swing.JViewport.BLIT_SCROLL_MODE
        );
    }
    
    
    private void carregarRequisitos() {

        // Limpa a área onde os cards realmente devem aparecer
        pnlListaRequisitos.removeAll();

        if (projeto.getRequisitos() == null
                || projeto.getRequisitos().isEmpty()) {

            JLabel mensagem = new JLabel("Sem requisitos cadastrados.");

            mensagem.setFont(
                    new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 14)
            );

            mensagem.setForeground(EstilosUI.TEXTO_SECUNDARIO);
            mensagem.setAlignmentX(Component.LEFT_ALIGNMENT);

            pnlListaRequisitos.add(mensagem);

        } else {

            // Percorre todos os requisitos do projeto
            for (Requisito requisito : projeto.getRequisitos()) {

                // Cria o card e adiciona à lista
                JPanel card = criarCardRequisito(requisito);

                pnlListaRequisitos.add(card);
                pnlListaRequisitos.add(Box.createVerticalStrut(10));
            }
        }

        // Atualiza a interface
        pnlListaRequisitos.revalidate();
        pnlListaRequisitos.repaint();
        
        atualizarInformacoesProjeto();
    }

    
    private JPanel criarCardRequisito(Requisito requisito) {

        JPanel card = new JPanel(new BorderLayout(5, 5));

        card.setBackground(java.awt.Color.WHITE);
        card.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new java.awt.Color(210, 215, 220)
                        ),
                        BorderFactory.createEmptyBorder(10, 10, 10, 10)
                )
        );

        // Cabeçalho do requisito
        String identificacao = requisito.getIdRequisito()
                + " - "
                + requisito.getTitulo();

        JButton btnExpandir = new JButton(identificacao + "   ▼");

        btnExpandir.setHorizontalAlignment(JButton.LEFT);
        btnExpandir.setFocusPainted(false);

        // Painel com informações adicionais
        JPanel pnlDetalhes = new JPanel();
        pnlDetalhes.setLayout(
                new BoxLayout(pnlDetalhes, BoxLayout.Y_AXIS)
        );

        pnlDetalhes.setBackground(java.awt.Color.WHITE);

        JLabel lblTipo = new JLabel(
                "Tipo: " + requisito.getTipoRequisito()
        );

        JLabel lblPrioridade = new JLabel(
                "Prioridade: " + requisito.getPrioridade()
        );

        JLabel lblStatus = new JLabel(
                "Status: " + requisito.getStatus()
        );

        JTextArea txtDescricao = new JTextArea(
                requisito.getDescricao()
        );

        txtDescricao.setLineWrap(true);
        txtDescricao.setWrapStyleWord(true);
        txtDescricao.setEditable(false);
        txtDescricao.setOpaque(false);
        txtDescricao.setAlignmentX(Component.LEFT_ALIGNMENT);
        

        JLabel lblHistorico = new JLabel(
                "Histórico: " + requisito.getHistorico()
        );

        pnlDetalhes.add(lblTipo);
        pnlDetalhes.add(Box.createVerticalStrut(5));
        pnlDetalhes.add(lblPrioridade);
        pnlDetalhes.add(Box.createVerticalStrut(5));
        pnlDetalhes.add(lblStatus);
        pnlDetalhes.add(Box.createVerticalStrut(10));
        pnlDetalhes.add(new JLabel("Descrição:"));
        pnlDetalhes.add(txtDescricao);
        pnlDetalhes.add(Box.createVerticalStrut(10));
        pnlDetalhes.add(lblHistorico);

        // Começa recolhido
        pnlDetalhes.setVisible(false);

        // Expandir e recolher
        btnExpandir.addActionListener((ActionEvent e) -> {

            boolean expandido = pnlDetalhes.isVisible();

            pnlDetalhes.setVisible(!expandido);

            btnExpandir.setText(
                    identificacao + (expandido ? "   ▼" : "   ▲")
            );

            card.revalidate();
            card.repaint();

            pnlListaRequisitos.revalidate();
            pnlListaRequisitos.repaint();
        });

        card.add(btnExpandir, BorderLayout.NORTH);
        card.add(pnlDetalhes, BorderLayout.CENTER);


        card.setAlignmentX(Component.LEFT_ALIGNMENT);

        card.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, Integer.MAX_VALUE)
        );

        return card;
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
        cabeçalho = new javax.swing.JPanel();
        lblNomeProjeto = new javax.swing.JLabel();
        txtNomeProjeto = new javax.swing.JLabel();
        txtSubTitulo = new javax.swing.JLabel();
        lblStatusProjeto = new javax.swing.JLabel();
        txtStatusProjeto = new javax.swing.JLabel();
        txtInfo1 = new javax.swing.JLabel();
        pnlInformacoes = new javax.swing.JPanel();
        lblInformacoes = new javax.swing.JLabel();
        lblDescricaoProjeto = new javax.swing.JLabel();
        txtDescricaoProjeto = new javax.swing.JLabel();
        lblResponsavelProjeto = new javax.swing.JLabel();
        txtResponsavelProjeto = new javax.swing.JLabel();
        pnlEstatisticas = new javax.swing.JPanel();
        txtNumeroRequisitos = new javax.swing.JLabel();
        lblNumeroRequisitos = new javax.swing.JLabel();
        lblNumeroRequisitosConcluidos = new javax.swing.JLabel();
        txtNumeroRequisitosConcluidos = new javax.swing.JLabel();
        pnlRequisitos = new javax.swing.JPanel();
        lblRequisitos = new javax.swing.JLabel();
        btnNovoRequisito = new javax.swing.JButton();
        scrRequisitos = new javax.swing.JScrollPane();
        pnlListaRequisitos = new javax.swing.JPanel();

        lblNomeProjeto.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblNomeProjeto.setText("Projeto:");

        txtNomeProjeto.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        txtNomeProjeto.setText("...");

        txtSubTitulo.setText("ID ... - Criado em ...");

        lblStatusProjeto.setText("Status");

        txtStatusProjeto.setText("...");

        txtInfo1.setFont(new java.awt.Font("Segoe UI", 0, 10)); // NOI18N
        txtInfo1.setText("Gerencie as informações e os requisitos desse projeto.");

        javax.swing.GroupLayout cabeçalhoLayout = new javax.swing.GroupLayout(cabeçalho);
        cabeçalho.setLayout(cabeçalhoLayout);
        cabeçalhoLayout.setHorizontalGroup(
            cabeçalhoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(cabeçalhoLayout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addGroup(cabeçalhoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(cabeçalhoLayout.createSequentialGroup()
                        .addComponent(txtInfo1)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(cabeçalhoLayout.createSequentialGroup()
                        .addComponent(txtSubTitulo)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(cabeçalhoLayout.createSequentialGroup()
                        .addComponent(lblNomeProjeto)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(txtNomeProjeto)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(lblStatusProjeto)
                        .addGap(18, 18, 18)
                        .addComponent(txtStatusProjeto)
                        .addGap(100, 100, 100))))
        );
        cabeçalhoLayout.setVerticalGroup(
            cabeçalhoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(cabeçalhoLayout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addGroup(cabeçalhoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblNomeProjeto)
                    .addComponent(txtNomeProjeto)
                    .addComponent(txtStatusProjeto)
                    .addComponent(lblStatusProjeto))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtSubTitulo)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtInfo1)
                .addContainerGap(21, Short.MAX_VALUE))
        );

        lblInformacoes.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblInformacoes.setText("Informações");

        lblDescricaoProjeto.setText("Descrição:");

        txtDescricaoProjeto.setText("...");

        lblResponsavelProjeto.setText("Responsável");

        txtResponsavelProjeto.setText("...");

        javax.swing.GroupLayout pnlInformacoesLayout = new javax.swing.GroupLayout(pnlInformacoes);
        pnlInformacoes.setLayout(pnlInformacoesLayout);
        pnlInformacoesLayout.setHorizontalGroup(
            pnlInformacoesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlInformacoesLayout.createSequentialGroup()
                .addGap(7, 7, 7)
                .addGroup(pnlInformacoesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlInformacoesLayout.createSequentialGroup()
                        .addComponent(lblDescricaoProjeto)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(txtDescricaoProjeto))
                    .addComponent(lblInformacoes)
                    .addGroup(pnlInformacoesLayout.createSequentialGroup()
                        .addComponent(lblResponsavelProjeto)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(txtResponsavelProjeto)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        pnlInformacoesLayout.setVerticalGroup(
            pnlInformacoesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlInformacoesLayout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(lblInformacoes)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(pnlInformacoesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblDescricaoProjeto)
                    .addComponent(txtDescricaoProjeto))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(pnlInformacoesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblResponsavelProjeto)
                    .addComponent(txtResponsavelProjeto))
                .addContainerGap(14, Short.MAX_VALUE))
        );

        txtNumeroRequisitos.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        txtNumeroRequisitos.setText("x");

        lblNumeroRequisitos.setText("Requisitos");

        lblNumeroRequisitosConcluidos.setText("Concluídos");

        txtNumeroRequisitosConcluidos.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        txtNumeroRequisitosConcluidos.setText("y");

        javax.swing.GroupLayout pnlEstatisticasLayout = new javax.swing.GroupLayout(pnlEstatisticas);
        pnlEstatisticas.setLayout(pnlEstatisticasLayout);
        pnlEstatisticasLayout.setHorizontalGroup(
            pnlEstatisticasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlEstatisticasLayout.createSequentialGroup()
                .addGroup(pnlEstatisticasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlEstatisticasLayout.createSequentialGroup()
                        .addGap(105, 105, 105)
                        .addComponent(txtNumeroRequisitos))
                    .addGroup(pnlEstatisticasLayout.createSequentialGroup()
                        .addGap(86, 86, 86)
                        .addComponent(lblNumeroRequisitos)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(pnlEstatisticasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlEstatisticasLayout.createSequentialGroup()
                        .addGap(25, 25, 25)
                        .addComponent(txtNumeroRequisitosConcluidos))
                    .addComponent(lblNumeroRequisitosConcluidos))
                .addGap(80, 80, 80))
        );
        pnlEstatisticasLayout.setVerticalGroup(
            pnlEstatisticasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlEstatisticasLayout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(pnlEstatisticasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(pnlEstatisticasLayout.createSequentialGroup()
                        .addComponent(txtNumeroRequisitosConcluidos)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblNumeroRequisitosConcluidos))
                    .addGroup(pnlEstatisticasLayout.createSequentialGroup()
                        .addComponent(txtNumeroRequisitos)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblNumeroRequisitos)))
                .addContainerGap(23, Short.MAX_VALUE))
        );

        lblRequisitos.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblRequisitos.setText("Requisitos");

        btnNovoRequisito.setText("+ Novo Requisito");
        btnNovoRequisito.addActionListener(this::btnNovoRequisitoActionPerformed);

        javax.swing.GroupLayout pnlListaRequisitosLayout = new javax.swing.GroupLayout(pnlListaRequisitos);
        pnlListaRequisitos.setLayout(pnlListaRequisitosLayout);
        pnlListaRequisitosLayout.setHorizontalGroup(
            pnlListaRequisitosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 450, Short.MAX_VALUE)
        );
        pnlListaRequisitosLayout.setVerticalGroup(
            pnlListaRequisitosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 278, Short.MAX_VALUE)
        );

        scrRequisitos.setViewportView(pnlListaRequisitos);

        javax.swing.GroupLayout pnlRequisitosLayout = new javax.swing.GroupLayout(pnlRequisitos);
        pnlRequisitos.setLayout(pnlRequisitosLayout);
        pnlRequisitosLayout.setHorizontalGroup(
            pnlRequisitosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlRequisitosLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlRequisitosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlRequisitosLayout.createSequentialGroup()
                        .addComponent(lblRequisitos)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnNovoRequisito))
                    .addComponent(scrRequisitos))
                .addContainerGap())
        );
        pnlRequisitosLayout.setVerticalGroup(
            pnlRequisitosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlRequisitosLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlRequisitosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblRequisitos)
                    .addComponent(btnNovoRequisito))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(scrRequisitos)
                .addContainerGap())
        );

        javax.swing.GroupLayout pnlPrincipalLayout = new javax.swing.GroupLayout(pnlPrincipal);
        pnlPrincipal.setLayout(pnlPrincipalLayout);
        pnlPrincipalLayout.setHorizontalGroup(
            pnlPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(cabeçalho, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(pnlPrincipalLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(pnlEstatisticas, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(pnlInformacoes, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(pnlPrincipalLayout.createSequentialGroup()
                        .addComponent(pnlRequisitos, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        pnlPrincipalLayout.setVerticalGroup(
            pnlPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlPrincipalLayout.createSequentialGroup()
                .addComponent(cabeçalho, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(pnlEstatisticas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(pnlInformacoes, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(pnlRequisitos, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlPrincipal, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(pnlPrincipal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnNovoRequisitoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNovoRequisitoActionPerformed
        // TODO add your handling code here:
        java.awt.Frame parent = (java.awt.Frame)
            javax.swing.SwingUtilities.getWindowAncestor(this);

        // Abre a tela de cadastro como diálogo modal
        TelaCadastroRequisito dialog =
                new TelaCadastroRequisito(parent, true, projeto);

        dialog.setVisible(true);

        // Recupera o requisito cadastrado
        Requisito novoRequisito = dialog.getRequisitoCadastrado();

        // Verifica se houve um cadastro
        if (novoRequisito != null) {

            // Atualiza a lista do projeto atualmente aberto
            projeto.getRequisitos().add(novoRequisito);

            // Atualiza a interface
            carregarRequisitos();
        }
    }//GEN-LAST:event_btnNovoRequisitoActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnNovoRequisito;
    private javax.swing.JPanel cabeçalho;
    private javax.swing.JLabel lblDescricaoProjeto;
    private javax.swing.JLabel lblInformacoes;
    private javax.swing.JLabel lblNomeProjeto;
    private javax.swing.JLabel lblNumeroRequisitos;
    private javax.swing.JLabel lblNumeroRequisitosConcluidos;
    private javax.swing.JLabel lblRequisitos;
    private javax.swing.JLabel lblResponsavelProjeto;
    private javax.swing.JLabel lblStatusProjeto;
    private javax.swing.JPanel pnlEstatisticas;
    private javax.swing.JPanel pnlInformacoes;
    private javax.swing.JPanel pnlListaRequisitos;
    private javax.swing.JPanel pnlPrincipal;
    private javax.swing.JPanel pnlRequisitos;
    private javax.swing.JScrollPane scrRequisitos;
    private javax.swing.JLabel txtDescricaoProjeto;
    private javax.swing.JLabel txtInfo1;
    private javax.swing.JLabel txtNomeProjeto;
    private javax.swing.JLabel txtNumeroRequisitos;
    private javax.swing.JLabel txtNumeroRequisitosConcluidos;
    private javax.swing.JLabel txtResponsavelProjeto;
    private javax.swing.JLabel txtStatusProjeto;
    private javax.swing.JLabel txtSubTitulo;
    // End of variables declaration//GEN-END:variables
}
