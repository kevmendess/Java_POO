package com.mycompany.gerenciamentorequisitos.views;

import com.mycompany.gerenciamentorequisitos.exception.RegraNegocioException;
import com.mycompany.gerenciamentorequisitos.service.Sessao;
import com.mycompany.gerenciamentorequisitos.utils.EstilosUI;
import com.mycompany.gerenciamentorequisitos.utils.Formatos;
import com.mycompany.gerenciamentorequisitos.utils.Mensagens;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import com.mycompany.gerenciamentorequisitos.model.Projeto;
import com.mycompany.gerenciamentorequisitos.service.ProjetoService;

public class TelaProjetos extends javax.swing.JPanel {

    private final ProjetoService projetoService = new ProjetoService();
    private DefaultTableModel modelo;
    private TableRowSorter<DefaultTableModel> ordenador;
    private javax.swing.JTable tabela;

    public TelaProjetos() {
        initComponents();

        tabela = tblProjetos;
        modelo = EstilosUI.modeloSomenteLeitura(
                "ID", "Nome", "Descrição", "Responsável",
                "Criado em", "Status", "Requisitos");
        tblProjetos.setModel(modelo);

        configurarCabecalho();
        EstilosUI.tabela(tblProjetos, scrProjetos);
        configurarBusca();
        configurarAberturaProjeto();

        EstilosUI.campoTexto(txtBuscarProjeto);
        EstilosUI.botaoPrimario(btnNovoProjeto);
        EstilosUI.botaoSecundario(btnMaisInformacoes);
        EstilosUI.botaoSecundario(btnEditarProjeto);
        EstilosUI.botaoPerigo(btnExcluirProjeto);

        atualizar();
    }

    /** Relê os projetos e ajusta os botões ao perfil do usuário logado. */
    public void atualizar() {

        modelo.setRowCount(0);

        for (Projeto projeto : projetoService.listarProjetos()) {

            String responsavel = projeto.getResponsavel() != null
                    ? projeto.getResponsavel().getNome() : "Não definido";

            modelo.addRow(new Object[]{
                projeto.getId(),
                projeto.getNome(),
                projeto.getDescricao(),
                responsavel,
                Formatos.data(projeto.getDataCriacao()),
                projeto.getStatus().getRotulo(),
                projeto.totalRequisitosConcluidos() + "/" + projeto.totalRequisitos()
                        + " concluídos"
            });
        }

        boolean gerente = Sessao.podeGerenciarProjetos();
        btnNovoProjeto.setEnabled(gerente);
        btnEditarProjeto.setEnabled(gerente);
        btnExcluirProjeto.setEnabled(gerente);
    }

    private Projeto projetoSelecionado() {

        int linha = tblProjetos.getSelectedRow();

        if (linha == -1) {
            Mensagens.aviso(this, "Selecione um projeto na tabela.");
            return null;
        }

        int id = Integer.parseInt(modelo.getValueAt(
                tblProjetos.convertRowIndexToModel(linha), 0).toString());

        Projeto projeto = projetoService.buscarPorId(id);

        if (projeto == null) {
            Mensagens.erro(this, "Não foi possível localizar o projeto selecionado.");
            atualizar();
        }

        return projeto;
    }

    private void abrirDetalhes() {

        Projeto projeto = projetoSelecionado();

        if (projeto != null) {
            ((TelaPrincipal) javax.swing.SwingUtilities.getWindowAncestor(this))
                    .abrirDetalhesProjeto(projeto);
        }
    }

    private void configurarAberturaProjeto() {

        tblProjetos.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                if (evt.getClickCount() == 2) {
                    abrirDetalhes();
                }
            }
        });
    }

    private void novoProjeto() {

        java.awt.Frame pai = (java.awt.Frame) javax.swing.SwingUtilities.getWindowAncestor(this);

        TelaCadastroProjeto dialogo = new TelaCadastroProjeto(pai, true);
        dialogo.setVisible(true);

        if (dialogo.isSalvo()) {
            atualizar();
        }
    }

    private void editarProjeto() {

        Projeto projeto = projetoSelecionado();

        if (projeto == null) {
            return;
        }

        java.awt.Frame pai = (java.awt.Frame) javax.swing.SwingUtilities.getWindowAncestor(this);

        TelaCadastroProjeto dialogo = new TelaCadastroProjeto(pai, true, projeto);
        dialogo.setVisible(true);

        if (dialogo.isSalvo()) {
            atualizar();
        }
    }

    private void excluirProjeto() {

        Projeto projeto = projetoSelecionado();

        if (projeto == null) {
            return;
        }

        String aviso = "Excluir o projeto \"" + projeto.getNome() + "\""
                + (projeto.totalRequisitos() > 0
                        ? " e seus " + projeto.totalRequisitos() + " requisito(s)" : "")
                + "?\nEsta ação não pode ser desfeita.";

        if (!Mensagens.confirmar(this, aviso)) {
            return;
        }

        try {
            projetoService.excluirProjeto(projeto.getId());
            atualizar();
        } catch (RegraNegocioException e) {
            Mensagens.aviso(this, e.getMessage());
        }
    }

    private void configurarCabecalho() {

        EstilosUI.painelFundo(this);
        EstilosUI.painelFundo(pnlCabecalho);

        lblTitulo.setText("Projetos");
        lblDescricao.setText("Gerencie os projetos cadastrados no sistema");

        EstilosUI.titulo(lblTitulo);
        EstilosUI.texto(lblDescricao);

        pnlCabecalho.setBorder(javax.swing.BorderFactory.createEmptyBorder(25, 25, 10, 25));
        pnlFerramentas.setBackground(EstilosUI.FUNDO);
        pnlFerramentas.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 25, 15, 25));
        pnlListaProjetos.setBackground(EstilosUI.FUNDO);
        pnlListaProjetos.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 25, 20, 25));

        // A tabela ocupa todo o espaço disponível
        pnlListaProjetos.setLayout(new java.awt.BorderLayout());
        pnlListaProjetos.add(scrProjetos, java.awt.BorderLayout.CENTER);
    }

    private void configurarBusca() {

        ordenador = new TableRowSorter<>(modelo);
        tabela.setRowSorter(ordenador);

        txtBuscarProjeto.setText("");
        txtBuscarProjeto.putClientProperty("JTextField.placeholderText", "Buscar projeto...");

        txtBuscarProjeto.getDocument().addDocumentListener(
                new javax.swing.event.DocumentListener() {

            @Override
            public void insertUpdate(javax.swing.event.DocumentEvent e) {
                filtrar();
            }

            @Override
            public void removeUpdate(javax.swing.event.DocumentEvent e) {
                filtrar();
            }

            @Override
            public void changedUpdate(javax.swing.event.DocumentEvent e) {
                filtrar();
            }
        });
    }

    private void filtrar() {

        String texto = txtBuscarProjeto.getText().trim();

        if (texto.isEmpty()) {
            ordenador.setRowFilter(null);
        } else {
            ordenador.setRowFilter(javax.swing.RowFilter.regexFilter(
                    "(?i)" + java.util.regex.Pattern.quote(texto)));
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
        btnMaisInformacoes = new javax.swing.JButton();
        btnEditarProjeto = new javax.swing.JButton();
        btnExcluirProjeto = new javax.swing.JButton();
        btnNovoProjeto = new javax.swing.JButton();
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

        btnMaisInformacoes.setText("Mais informações");
        btnMaisInformacoes.addActionListener(this::btnMaisInformacoesActionPerformed);

        btnEditarProjeto.setText("Editar");
        btnEditarProjeto.addActionListener(this::btnEditarProjetoActionPerformed);

        btnExcluirProjeto.setText("Excluir");
        btnExcluirProjeto.addActionListener(this::btnExcluirProjetoActionPerformed);

        btnNovoProjeto.setText("Novo projeto");
        btnNovoProjeto.addActionListener(this::btnNovoProjetoActionPerformed);

        javax.swing.GroupLayout pnlFerramentasLayout = new javax.swing.GroupLayout(pnlFerramentas);
        pnlFerramentas.setLayout(pnlFerramentasLayout);
        pnlFerramentasLayout.setHorizontalGroup(
            pnlFerramentasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlFerramentasLayout.createSequentialGroup()
                .addComponent(txtBuscarProjeto, javax.swing.GroupLayout.PREFERRED_SIZE, 215, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnMaisInformacoes)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnEditarProjeto)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnExcluirProjeto)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnNovoProjeto))
        );
        pnlFerramentasLayout.setVerticalGroup(
            pnlFerramentasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlFerramentasLayout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addGroup(pnlFerramentasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtBuscarProjeto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnMaisInformacoes)
                    .addComponent(btnEditarProjeto)
                    .addComponent(btnExcluirProjeto)
                    .addComponent(btnNovoProjeto)))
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

    private void btnEditarProjetoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditarProjetoActionPerformed
        editarProjeto();
    }//GEN-LAST:event_btnEditarProjetoActionPerformed

    private void btnExcluirProjetoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExcluirProjetoActionPerformed
        excluirProjeto();
    }//GEN-LAST:event_btnExcluirProjetoActionPerformed

    private void btnMaisInformacoesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMaisInformacoesActionPerformed
        abrirDetalhes();
    }//GEN-LAST:event_btnMaisInformacoesActionPerformed

    private void btnNovoProjetoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNovoProjetoActionPerformed
        novoProjeto();
    }//GEN-LAST:event_btnNovoProjetoActionPerformed

    private void txtBuscarProjetoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtBuscarProjetoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtBuscarProjetoActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnEditarProjeto;
    private javax.swing.JButton btnExcluirProjeto;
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
