package com.mycompany.gerenciamentorequisitos.views;

import com.mycompany.gerenciamentorequisitos.exception.RegraNegocioException;
import com.mycompany.gerenciamentorequisitos.service.Sessao;
import com.mycompany.gerenciamentorequisitos.utils.EstilosUI;
import com.mycompany.gerenciamentorequisitos.utils.Formatos;
import com.mycompany.gerenciamentorequisitos.utils.Mensagens;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import com.mycompany.gerenciamentorequisitos.enums.StatusRequisito;
import com.mycompany.gerenciamentorequisitos.model.HistoricoAlteracoes;
import com.mycompany.gerenciamentorequisitos.model.Projeto;
import com.mycompany.gerenciamentorequisitos.model.Requisito;
import com.mycompany.gerenciamentorequisitos.service.EntradaRequisito;
import com.mycompany.gerenciamentorequisitos.service.ProjetoService;
import com.mycompany.gerenciamentorequisitos.service.RequisitoService;
import java.util.ArrayList;
import java.util.List;

public class TelaRequisitos extends javax.swing.JPanel {

    private static final String TODOS_PROJETOS = "Todos os projetos";

    private final RequisitoService requisitoService = new RequisitoService();
    private final ProjetoService projetoService = new ProjetoService();

    private DefaultTableModel modelo;
    private TableRowSorter<DefaultTableModel> ordenador;
    private javax.swing.JTable tabela;

    // Projetos exibidos no filtro (posição i do combo = i + 1) e linhas da tabela
    private List<Projeto> projetosFiltro = new ArrayList<>();
    private List<EntradaRequisito> linhas = new ArrayList<>();
    private boolean carregandoFiltro;

    public TelaRequisitos() {
        initComponents();

        tabela = tblRequisitos;
        modelo = EstilosUI.modeloSomenteLeitura(
                "Código", "Projeto", "Título", "Tipo",
                "Prioridade", "Status", "Atualizado em");
        tblRequisitos.setModel(modelo);

        configurarCabecalho();
        EstilosUI.tabela(tblRequisitos, scrRequisitos);
        configurarBusca();

        EstilosUI.campoTexto(txtBuscarRequisito);
        cmbProjeto.setFont(EstilosUI.NORMAL);
        EstilosUI.botaoPrimario(btnNovoRequisito);
        EstilosUI.botaoSecundario(btnAlterarStatus);
        EstilosUI.botaoSecundario(btnEditarRequisito);
        EstilosUI.botaoPerigo(btnExcluirRequisito);

        tblRequisitos.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                if (evt.getClickCount() == 2) {
                    mostrarDetalhes();
                }
            }
        });

        atualizar();
    }

    /** Relê projetos e requisitos e ajusta os botões ao perfil logado. */
    public void atualizar() {

        recarregarFiltroProjetos();
        recarregarTabela();

        boolean edita = Sessao.podeEditarRequisitos();
        btnNovoRequisito.setEnabled(edita);
        btnEditarRequisito.setEnabled(edita);
        btnAlterarStatus.setEnabled(edita);
        btnExcluirRequisito.setEnabled(Sessao.podeExcluirRequisitos());
    }

    private Projeto projetoFiltrado() {

        int indice = cmbProjeto.getSelectedIndex();

        return indice <= 0 || indice > projetosFiltro.size()
                ? null : projetosFiltro.get(indice - 1);
    }

    private void recarregarFiltroProjetos() {

        Projeto anterior = projetoFiltrado();

        carregandoFiltro = true;

        projetosFiltro = projetoService.listarProjetos();

        String[] itens = new String[projetosFiltro.size() + 1];
        itens[0] = TODOS_PROJETOS;

        int selecionado = 0;

        for (int i = 0; i < projetosFiltro.size(); i++) {
            Projeto projeto = projetosFiltro.get(i);
            itens[i + 1] = projeto.getNome() + " (#" + projeto.getId() + ")";

            if (anterior != null && anterior.getId() == projeto.getId()) {
                selecionado = i + 1;
            }
        }

        cmbProjeto.setModel(new javax.swing.DefaultComboBoxModel<>(itens));
        cmbProjeto.setSelectedIndex(selecionado);

        carregandoFiltro = false;
    }

    private void recarregarTabela() {

        Projeto filtro = projetoFiltrado();

        modelo.setRowCount(0);
        linhas = new ArrayList<>();

        for (EntradaRequisito entrada : requisitoService.listarTodos()) {

            if (filtro != null && entrada.getProjeto().getId() != filtro.getId()) {
                continue;
            }

            Requisito r = entrada.getRequisito();
            linhas.add(entrada);

            modelo.addRow(new Object[]{
                r.getIdRequisito(),
                entrada.getProjeto().getNome(),
                r.getTitulo(),
                r.getTipoRequisito(),
                r.getPrioridade(),
                r.getStatus().getRotulo(),
                Formatos.dataHora(r.getAtualizadoEm())
            });
        }
    }

    private EntradaRequisito requisitoSelecionado() {

        int linha = tblRequisitos.getSelectedRow();

        if (linha == -1) {
            Mensagens.aviso(this, "Selecione um requisito na tabela.");
            return null;
        }

        return linhas.get(tblRequisitos.convertRowIndexToModel(linha));
    }

    private java.awt.Frame janelaPai() {
        return (java.awt.Frame) javax.swing.SwingUtilities.getWindowAncestor(this);
    }

    private void novoRequisito() {

        Projeto projeto = projetoFiltrado();

        if (projeto == null && projetosFiltro.size() == 1) {
            projeto = projetosFiltro.get(0);
        }

        if (projeto == null) {
            Mensagens.aviso(this, projetosFiltro.isEmpty()
                    ? "Cadastre um projeto antes de criar requisitos."
                    : "Selecione um projeto no filtro para cadastrar o requisito.");
            return;
        }

        TelaCadastroRequisito dialogo = new TelaCadastroRequisito(janelaPai(), true, projeto);
        dialogo.setVisible(true);

        if (dialogo.isSalvo()) {
            atualizar();
        }
    }

    private void editarRequisito() {

        EntradaRequisito entrada = requisitoSelecionado();

        if (entrada == null) {
            return;
        }

        TelaCadastroRequisito dialogo = new TelaCadastroRequisito(
                janelaPai(), true, entrada.getProjeto(), entrada.getRequisito());
        dialogo.setVisible(true);

        if (dialogo.isSalvo()) {
            atualizar();
        }
    }

    private void alterarStatus() {

        EntradaRequisito entrada = requisitoSelecionado();

        if (entrada == null) {
            return;
        }

        Requisito r = entrada.getRequisito();

        Object escolha = javax.swing.JOptionPane.showInputDialog(
                this,
                "Novo status para " + r.getIdRequisito() + " - " + r.getTitulo() + ":",
                "Alterar status",
                javax.swing.JOptionPane.QUESTION_MESSAGE,
                null,
                StatusRequisito.values(),
                r.getStatus());

        if (escolha == null) {
            return;
        }

        try {
            requisitoService.alterarStatus(entrada.getProjeto().getId(),
                    r.getIdSistema(), (StatusRequisito) escolha);
            atualizar();
        } catch (RegraNegocioException e) {
            Mensagens.aviso(this, e.getMessage());
        }
    }

    private void excluirRequisito() {

        EntradaRequisito entrada = requisitoSelecionado();

        if (entrada == null) {
            return;
        }

        Requisito r = entrada.getRequisito();

        if (!Mensagens.confirmar(this, "Excluir o requisito " + r.getIdRequisito()
                + " - " + r.getTitulo() + "?\nEsta ação não pode ser desfeita.")) {
            return;
        }

        try {
            requisitoService.excluirRequisito(entrada.getProjeto().getId(), r.getIdSistema());
            atualizar();
        } catch (RegraNegocioException e) {
            Mensagens.aviso(this, e.getMessage());
        }
    }

    /** Mostra os dados completos e as últimas alterações do requisito. */
    private void mostrarDetalhes() {

        EntradaRequisito entrada = requisitoSelecionado();

        if (entrada == null) {
            return;
        }

        Requisito r = entrada.getRequisito();

        String descricao = r.getDescricao();
        if (descricao.length() > 600) {
            descricao = descricao.substring(0, 600) + "...";
        }

        StringBuilder texto = new StringBuilder();
        texto.append("Projeto: ").append(entrada.getProjeto().getNome()).append('\n');
        texto.append("Tipo: ").append(r.getTipoRequisito())
                .append("   Prioridade: ").append(r.getPrioridade())
                .append("   Status: ").append(r.getStatus().getRotulo()).append('\n');
        texto.append("Criado em: ").append(Formatos.dataHora(r.getCriadoEm()))
                .append("   Atualizado em: ").append(Formatos.dataHora(r.getAtualizadoEm()))
                .append("\n\nDescrição:\n").append(descricao)
                .append("\n\nHistórico (mais recentes primeiro):\n");

        List<HistoricoAlteracoes> historico = r.getAlteracoes();
        int limite = 8;

        for (int i = historico.size() - 1; i >= 0 && historico.size() - i <= limite; i--) {
            HistoricoAlteracoes h = historico.get(i);
            texto.append("• ").append(Formatos.dataHora(h.getDataHora()))
                    .append(" — ").append(Formatos.textoOuTraco(h.getNomeUsuario()))
                    .append(": ").append(h.getDescricaoMudanca()).append('\n');
        }

        if (historico.size() > limite) {
            texto.append("(+ ").append(historico.size() - limite)
                    .append(" anteriores — veja a tela Histórico)");
        }

        javax.swing.JOptionPane.showMessageDialog(this, texto.toString(),
                r.getIdRequisito() + " - " + r.getTitulo(),
                javax.swing.JOptionPane.INFORMATION_MESSAGE);
    }

    private void configurarCabecalho() {

        EstilosUI.painelFundo(this);
        EstilosUI.painelFundo(pnlCabecalho);

        lblTitulo.setText("Requisitos");
        lblDescricao.setText("Consulte e gerencie os requisitos de todos os projetos");

        EstilosUI.titulo(lblTitulo);
        EstilosUI.texto(lblDescricao);

        pnlCabecalho.setBorder(javax.swing.BorderFactory.createEmptyBorder(25, 25, 10, 25));
        pnlFerramentas.setBackground(EstilosUI.FUNDO);
        pnlFerramentas.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 25, 15, 25));
        pnlListaRequisitos.setBackground(EstilosUI.FUNDO);
        pnlListaRequisitos.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 25, 20, 25));

        // A tabela ocupa todo o espaço disponível
        pnlListaRequisitos.setLayout(new java.awt.BorderLayout());
        pnlListaRequisitos.add(scrRequisitos, java.awt.BorderLayout.CENTER);
    }

    private void configurarBusca() {

        ordenador = new TableRowSorter<>(modelo);
        tabela.setRowSorter(ordenador);

        txtBuscarRequisito.setText("");
        txtBuscarRequisito.putClientProperty("JTextField.placeholderText", "Buscar requisito...");

        txtBuscarRequisito.getDocument().addDocumentListener(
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

        String texto = txtBuscarRequisito.getText().trim();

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
        txtBuscarRequisito = new javax.swing.JTextField();
        cmbProjeto = new javax.swing.JComboBox<>();
        btnAlterarStatus = new javax.swing.JButton();
        btnEditarRequisito = new javax.swing.JButton();
        btnExcluirRequisito = new javax.swing.JButton();
        btnNovoRequisito = new javax.swing.JButton();
        pnlListaRequisitos = new javax.swing.JPanel();
        scrRequisitos = new javax.swing.JScrollPane();
        tblRequisitos = new javax.swing.JTable();

        setBackground(new java.awt.Color(245, 247, 250));
        setLayout(new java.awt.BorderLayout());

        pnlCabecalho.setBackground(new java.awt.Color(245, 247, 250));

        lblTitulo.setText("Requisitos");

        lblDescricao.setText("Consulte e gerencie os requisitos de todos os projetos");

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

        txtBuscarRequisito.setText("Buscar requisito...");
        txtBuscarRequisito.addActionListener(this::txtBuscarRequisitoActionPerformed);

        cmbProjeto.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Todos os projetos" }));
        cmbProjeto.addActionListener(this::cmbProjetoActionPerformed);

        btnAlterarStatus.setText("Alterar status");
        btnAlterarStatus.addActionListener(this::btnAlterarStatusActionPerformed);

        btnEditarRequisito.setText("Editar");
        btnEditarRequisito.addActionListener(this::btnEditarRequisitoActionPerformed);

        btnExcluirRequisito.setText("Excluir");
        btnExcluirRequisito.addActionListener(this::btnExcluirRequisitoActionPerformed);

        btnNovoRequisito.setText("Novo requisito");
        btnNovoRequisito.addActionListener(this::btnNovoRequisitoActionPerformed);

        javax.swing.GroupLayout pnlFerramentasLayout = new javax.swing.GroupLayout(pnlFerramentas);
        pnlFerramentas.setLayout(pnlFerramentasLayout);
        pnlFerramentasLayout.setHorizontalGroup(
            pnlFerramentasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlFerramentasLayout.createSequentialGroup()
                .addComponent(txtBuscarRequisito, javax.swing.GroupLayout.DEFAULT_SIZE, 150, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(cmbProjeto, javax.swing.GroupLayout.PREFERRED_SIZE, 210, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnAlterarStatus)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnEditarRequisito)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnExcluirRequisito)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnNovoRequisito))
        );
        pnlFerramentasLayout.setVerticalGroup(
            pnlFerramentasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlFerramentasLayout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addGroup(pnlFerramentasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtBuscarRequisito, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmbProjeto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnAlterarStatus)
                    .addComponent(btnEditarRequisito)
                    .addComponent(btnExcluirRequisito)
                    .addComponent(btnNovoRequisito)))
        );


        pnlConteudo.add(pnlFerramentas, java.awt.BorderLayout.NORTH);

        tblRequisitos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {},
                {}
            },
            new String [] {

            }
        ));
        scrRequisitos.setViewportView(tblRequisitos);

        javax.swing.GroupLayout pnlListaRequisitosLayout = new javax.swing.GroupLayout(pnlListaRequisitos);
        pnlListaRequisitos.setLayout(pnlListaRequisitosLayout);
        pnlListaRequisitosLayout.setHorizontalGroup(
            pnlListaRequisitosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(scrRequisitos)
        );
        pnlListaRequisitosLayout.setVerticalGroup(
            pnlListaRequisitosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlListaRequisitosLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(scrRequisitos)
                .addContainerGap())
        );

        pnlConteudo.add(pnlListaRequisitos, java.awt.BorderLayout.CENTER);

        add(pnlConteudo, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    private void btnAlterarStatusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAlterarStatusActionPerformed
        alterarStatus();
    }//GEN-LAST:event_btnAlterarStatusActionPerformed

    private void btnEditarRequisitoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditarRequisitoActionPerformed
        editarRequisito();
    }//GEN-LAST:event_btnEditarRequisitoActionPerformed

    private void btnExcluirRequisitoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExcluirRequisitoActionPerformed
        excluirRequisito();
    }//GEN-LAST:event_btnExcluirRequisitoActionPerformed

    private void btnNovoRequisitoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNovoRequisitoActionPerformed
        novoRequisito();
    }//GEN-LAST:event_btnNovoRequisitoActionPerformed

    private void cmbProjetoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbProjetoActionPerformed
        if (!carregandoFiltro) {
            recarregarTabela();
        }
    }//GEN-LAST:event_cmbProjetoActionPerformed

    private void txtBuscarRequisitoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtBuscarRequisitoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtBuscarRequisitoActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAlterarStatus;
    private javax.swing.JButton btnEditarRequisito;
    private javax.swing.JButton btnExcluirRequisito;
    private javax.swing.JButton btnNovoRequisito;
    private javax.swing.JComboBox<String> cmbProjeto;
    private javax.swing.JLabel lblDescricao;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JPanel pnlCabecalho;
    private javax.swing.JPanel pnlConteudo;
    private javax.swing.JPanel pnlFerramentas;
    private javax.swing.JPanel pnlListaRequisitos;
    private javax.swing.JScrollPane scrRequisitos;
    private javax.swing.JTable tblRequisitos;
    private javax.swing.JTextField txtBuscarRequisito;
    // End of variables declaration//GEN-END:variables
}
