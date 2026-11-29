/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package com.mycompany.gerenciamentorequisitos.views;

import com.mycompany.gerenciamentorequisitos.utils.EstilosUI;
import com.mycompany.gerenciamentorequisitos.model.Projeto;
import com.mycompany.gerenciamentorequisitos.service.ProjetoService;
import java.time.format.DateTimeFormatter;

/**
 *
 * @author kevin
 */
public class TelaProjetos extends javax.swing.JPanel {

    private javax.swing.table.TableRowSorter<javax.swing.table.DefaultTableModel> ordenador;
    private javax.swing.table.DefaultTableModel modeloTabela;
    private final ProjetoService projetoService;

    /**
     * Creates new form TelaProjetos
     */
    public TelaProjetos() {
        initComponents();
        
        projetoService = new ProjetoService();

        configurarBusca();
        carregarProjetos();

        EstilosUI.painelFundo(this);
        EstilosUI.painelFundo(pnlCabecalho);

        EstilosUI.titulo(lblTitulo);
        EstilosUI.texto(lblDescricao);
        
        EstilosUI.botaoSecundario(btnMaisInformacoes);
        
        configurarTabela();
        
        configurarAberturaProjeto();

        pnlCabecalho.setBorder(
                javax.swing.BorderFactory.createEmptyBorder(
                        25, 25, 10, 25
                )
        );

        EstilosUI.campoTexto(txtBuscarProjeto);
        EstilosUI.botaoPrimario(btnNovoProjeto);

        pnlFerramentas.setBackground(EstilosUI.FUNDO);
        pnlListaProjetos.setBackground(EstilosUI.FUNDO);

        pnlFerramentas.setBorder(
                javax.swing.BorderFactory.createEmptyBorder(
                        10, 25, 15, 25
                )
        );

        pnlListaProjetos.setBorder(
                javax.swing.BorderFactory.createEmptyBorder(
                        10, 25, 20, 25
                )
        );

        pnlListaProjetos.setLayout(new java.awt.BorderLayout(0, 0));

        pnlListaProjetos.add(
                scrProjetos,
                java.awt.BorderLayout.CENTER
        );

        txtBuscarProjeto.setText("");

        txtBuscarProjeto.putClientProperty(
                "JTextField.placeholderText",
                "Buscar projeto..."
        );

    }
    
    private void abrirDetalhesProjetoSelecionado() {

        int linhaSelecionada = tblProjetos.getSelectedRow();

        if (linhaSelecionada == -1) {
            return;
        }

        int linhaModelo = tblProjetos.convertRowIndexToModel(
                linhaSelecionada
        );

        int idProjeto = Integer.parseInt(
                modeloTabela.getValueAt(linhaModelo, 0).toString()
        );

        Projeto projetoSelecionado = null;

        for (Projeto projeto : projetoService.listarProjetos()) {

            if (projeto.getId() == idProjeto) {
                projetoSelecionado = projeto;
                break;
            }
        }

        if (projetoSelecionado == null) {
            javax.swing.JOptionPane.showMessageDialog(
                    this,
                    "Não foi possível localizar o projeto selecionado.",
                    "Erro",
                    javax.swing.JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        TelaPrincipal telaPrincipal = (TelaPrincipal)
                javax.swing.SwingUtilities.getWindowAncestor(this);

        telaPrincipal.abrirDetalhesProjeto(projetoSelecionado);
    }

    private void configurarAberturaProjeto() {

        tblProjetos.addMouseListener(
                new java.awt.event.MouseAdapter() {

            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {

                if (evt.getClickCount() == 2) {
                    abrirDetalhesProjetoSelecionado();
                }
            }
        });
    }
    
    private void carregarProjetos() {

        modeloTabela.setRowCount(0);

        for (Projeto projeto : projetoService.listarProjetos()) {
            adicionarProjetoNaTabela(projeto);
        }
    }

    private void adicionarProjetoNaTabela(Projeto projeto) {

        String nome = projeto.getNome();
        String descricao = projeto.getDescricao();

        String responsavel = projeto.getResponsavel() != null
                ? projeto.getResponsavel().getNome()
                : "Não definido";

        String dataCriacao = projeto.getDataCriacao() != null
                ? projeto.getDataCriacao().format(
                        DateTimeFormatter.ofPattern("dd/MM/yyyy")
                )
                : "Não definida";

        String status = formatarStatus(projeto.getStatus());

        modeloTabela.addRow(new Object[]{
            projeto.getId(),
            nome,
            descricao,
            responsavel,
            dataCriacao,
            status
        });
    }
    
    private int obterProximoId() {
    int maiorId = 0;

    for (int i = 0; i < modeloTabela.getRowCount(); i++) {
        int id = Integer.parseInt(
                modeloTabela.getValueAt(i, 0).toString()
        );

        if (id > maiorId) {
            maiorId = id;
        }
    }

    return maiorId + 1;
}
    
    private String formatarStatus(
        com.mycompany.gerenciamentorequisitos.enums.StatusProjeto status) {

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
            return "Indefinido";
    }
}

    private void abrirCadastroProjeto() {

        java.awt.Frame parent = (java.awt.Frame)
                javax.swing.SwingUtilities.getWindowAncestor(this);

        TelaCadastroProjeto tela = new TelaCadastroProjeto(parent, true);
        tela.setVisible(true);

        Projeto projeto = tela.getProjetoCadastrado();

        if (projeto != null) {
            projetoService.cadastrarProjeto(projeto);
            adicionarProjetoNaTabela(projeto);
        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlCabecalho = new javax.swing.JPanel();
        lblTitulo = new javax.swing.JLabel();
        lblDescricao = new javax.swing.JLabel();
        pnlConteudo = new javax.swing.JPanel();
        pnlFerramentas = new javax.swing.JPanel();
        txtBuscarProjeto = new javax.swing.JTextField();
        btnNovoProjeto = new javax.swing.JButton();
        btnMaisInformacoes = new javax.swing.JButton();
        pnlListaProjetos = new javax.swing.JPanel();
        scrProjetos = new javax.swing.JScrollPane();
        tblProjetos = new javax.swing.JTable();

        setBackground(new java.awt.Color(245, 247, 250));
        setLayout(new java.awt.BorderLayout());

        pnlCabecalho.setBackground(new java.awt.Color(245, 247, 250));

        lblTitulo.setText("Projetos");

        lblDescricao.setText("Gerencie os projetos cadastrados no sistema");

        javax.swing.GroupLayout pnlCabecalhoLayout = new javax.swing.GroupLayout(pnlCabecalho);
        pnlCabecalho.setLayout(pnlCabecalhoLayout);
        pnlCabecalhoLayout.setHorizontalGroup(
            pnlCabecalhoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlCabecalhoLayout.createSequentialGroup()
                .addGroup(pnlCabecalhoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblDescricao)
                    .addComponent(lblTitulo))
                .addGap(0, 228, Short.MAX_VALUE))
        );
        pnlCabecalhoLayout.setVerticalGroup(
            pnlCabecalhoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlCabecalhoLayout.createSequentialGroup()
                .addComponent(lblTitulo)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblDescricao)
                .addContainerGap(62, Short.MAX_VALUE))
        );

        add(pnlCabecalho, java.awt.BorderLayout.PAGE_START);

        pnlConteudo.setLayout(new java.awt.BorderLayout());

        txtBuscarProjeto.setText("Buscar projeto...");
        txtBuscarProjeto.addActionListener(this::txtBuscarProjetoActionPerformed);

        btnNovoProjeto.setText("Novo projeto");
        btnNovoProjeto.addActionListener(this::btnNovoProjetoActionPerformed);

        btnMaisInformacoes.setText("Mais Informações");
        btnMaisInformacoes.addActionListener(this::btnMaisInformacoesActionPerformed);

        javax.swing.GroupLayout pnlFerramentasLayout = new javax.swing.GroupLayout(pnlFerramentas);
        pnlFerramentas.setLayout(pnlFerramentasLayout);
        pnlFerramentasLayout.setHorizontalGroup(
            pnlFerramentasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlFerramentasLayout.createSequentialGroup()
                .addComponent(txtBuscarProjeto, javax.swing.GroupLayout.PREFERRED_SIZE, 215, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 13, Short.MAX_VALUE)
                .addComponent(btnMaisInformacoes)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnNovoProjeto))
        );
        pnlFerramentasLayout.setVerticalGroup(
            pnlFerramentasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlFerramentasLayout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addGroup(pnlFerramentasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtBuscarProjeto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnNovoProjeto)
                    .addComponent(btnMaisInformacoes)))
        );

        pnlConteudo.add(pnlFerramentas, java.awt.BorderLayout.NORTH);

        tblProjetos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Nome", "Descricao", "Responsavel", "Data de criação", "Status"
            }
        ));
        scrProjetos.setViewportView(tblProjetos);

        javax.swing.GroupLayout pnlListaProjetosLayout = new javax.swing.GroupLayout(pnlListaProjetos);
        pnlListaProjetos.setLayout(pnlListaProjetosLayout);
        pnlListaProjetosLayout.setHorizontalGroup(
            pnlListaProjetosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(scrProjetos)
        );
        pnlListaProjetosLayout.setVerticalGroup(
            pnlListaProjetosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlListaProjetosLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(scrProjetos)
                .addContainerGap())
        );

        pnlConteudo.add(pnlListaProjetos, java.awt.BorderLayout.CENTER);

        add(pnlConteudo, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    private void txtBuscarProjetoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtBuscarProjetoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtBuscarProjetoActionPerformed

    private void btnNovoProjetoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNovoProjetoActionPerformed
        // TODO add your handling code here:
        abrirCadastroProjeto();
    }//GEN-LAST:event_btnNovoProjetoActionPerformed

    private void btnMaisInformacoesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMaisInformacoesActionPerformed
        // TODO add your handling code here:
        
        abrirDetalhesProjetoSelecionado();
    }//GEN-LAST:event_btnMaisInformacoesActionPerformed
    private void configurarTabela() {

        tblProjetos.setFont(EstilosUI.NORMAL);
        tblProjetos.setForeground(EstilosUI.TEXTO);
        tblProjetos.setBackground(EstilosUI.CARTAO);

        tblProjetos.setRowHeight(38);

        tblProjetos.setShowGrid(true);
        tblProjetos.setGridColor(EstilosUI.BORDA);

        tblProjetos.setSelectionBackground(
                new java.awt.Color(232, 241, 250)
        );

        tblProjetos.setSelectionForeground(
                EstilosUI.TEXTO
        );

        tblProjetos.setFillsViewportHeight(true);

        // Cabeçalho
        javax.swing.table.JTableHeader cabecalho
                = tblProjetos.getTableHeader();

        cabecalho.setFont(EstilosUI.BOTAO);
        cabecalho.setBackground(EstilosUI.MENU);
        cabecalho.setForeground(java.awt.Color.WHITE);
        cabecalho.setPreferredSize(
                new java.awt.Dimension(0, 42)
        );

        // Painel de rolagem
        scrProjetos.setBorder(
                javax.swing.BorderFactory.createLineBorder(
                        EstilosUI.BORDA
                )
        );
    }

    private void filtrarProjetos() {

        String texto = txtBuscarProjeto.getText().trim();

        if (texto.isEmpty()) {
            ordenador.setRowFilter(null);
        } else {
            ordenador.setRowFilter(
                    javax.swing.RowFilter.regexFilter(
                            "(?i)" + java.util.regex.Pattern.quote(texto)
                    )
            );
        }
    }

    private void configurarBusca() {

        modeloTabela = (javax.swing.table.DefaultTableModel) tblProjetos.getModel();

        ordenador = new javax.swing.table.TableRowSorter<>(modeloTabela);

        tblProjetos.setRowSorter(ordenador);

        txtBuscarProjeto.getDocument().addDocumentListener(
                new javax.swing.event.DocumentListener() {

            @Override
            public void insertUpdate(javax.swing.event.DocumentEvent e) {
                filtrarProjetos();
            }

            @Override
            public void removeUpdate(javax.swing.event.DocumentEvent e) {
                filtrarProjetos();
            }

            @Override
            public void changedUpdate(javax.swing.event.DocumentEvent e) {
                filtrarProjetos();
            }
        }
        );
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnMaisInformacoes;
    private javax.swing.JButton btnNovoProjeto;
    private javax.swing.JLabel lblDescricao;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JPanel pnlCabecalho;
    private javax.swing.JPanel pnlConteudo;
    private javax.swing.JPanel pnlFerramentas;
    private javax.swing.JPanel pnlListaProjetos;
    private javax.swing.JScrollPane scrProjetos;
    private javax.swing.JTable tblProjetos;
    private javax.swing.JTextField txtBuscarProjeto;
    // End of variables declaration//GEN-END:variables
}
