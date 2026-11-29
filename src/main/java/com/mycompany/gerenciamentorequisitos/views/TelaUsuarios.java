package com.mycompany.gerenciamentorequisitos.views;

import com.mycompany.gerenciamentorequisitos.exception.RegraNegocioException;
import com.mycompany.gerenciamentorequisitos.service.Sessao;
import com.mycompany.gerenciamentorequisitos.utils.EstilosUI;
import com.mycompany.gerenciamentorequisitos.utils.Formatos;
import com.mycompany.gerenciamentorequisitos.utils.Mensagens;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import com.mycompany.gerenciamentorequisitos.model.Usuario;
import com.mycompany.gerenciamentorequisitos.service.UsuarioService;

public class TelaUsuarios extends javax.swing.JPanel {

    private final UsuarioService usuarioService = new UsuarioService();
    private DefaultTableModel modelo;
    private TableRowSorter<DefaultTableModel> ordenador;
    private javax.swing.JTable tabela;

    public TelaUsuarios() {
        initComponents();

        tabela = tblUsuarios;
        modelo = EstilosUI.modeloSomenteLeitura("ID", "Nome", "Login", "Perfil");
        tblUsuarios.setModel(modelo);

        configurarCabecalho();
        EstilosUI.tabela(tblUsuarios, scrUsuarios);
        configurarBusca();

        EstilosUI.campoTexto(txtBuscarUsuario);
        EstilosUI.botaoPrimario(btnNovoUsuario);
        EstilosUI.botaoSecundario(btnEditarUsuario);
        EstilosUI.botaoPerigo(btnExcluirUsuario);

        atualizar();
    }

    /** Relê os usuários e ajusta os botões ao perfil do usuário logado. */
    public void atualizar() {

        modelo.setRowCount(0);

        for (Usuario usuario : usuarioService.listarUsuarios()) {
            modelo.addRow(new Object[]{
                usuario.getId(),
                usuario.getNome(),
                usuario.getLogin(),
                usuario.getTipoUsuario()
            });
        }

        boolean gerente = Sessao.podeGerenciarUsuarios();
        btnNovoUsuario.setEnabled(gerente);
        btnEditarUsuario.setEnabled(gerente);
        btnExcluirUsuario.setEnabled(gerente);
    }

    private Usuario usuarioSelecionado() {

        int linha = tblUsuarios.getSelectedRow();

        if (linha == -1) {
            Mensagens.aviso(this, "Selecione um usuário na tabela.");
            return null;
        }

        int id = Integer.parseInt(modelo.getValueAt(
                tblUsuarios.convertRowIndexToModel(linha), 0).toString());

        Usuario usuario = usuarioService.buscarPorId(id);

        if (usuario == null) {
            Mensagens.erro(this, "Não foi possível localizar o usuário selecionado.");
            atualizar();
        }

        return usuario;
    }

    private void novoUsuario() {

        java.awt.Frame pai = (java.awt.Frame) javax.swing.SwingUtilities.getWindowAncestor(this);

        TelaCadastroUsuario dialogo = new TelaCadastroUsuario(pai, true);
        dialogo.setVisible(true);

        if (dialogo.isSalvo()) {
            atualizar();
        }
    }

    private void editarUsuario() {

        Usuario usuario = usuarioSelecionado();

        if (usuario == null) {
            return;
        }

        java.awt.Frame pai = (java.awt.Frame) javax.swing.SwingUtilities.getWindowAncestor(this);

        TelaCadastroUsuario dialogo = new TelaCadastroUsuario(pai, true, usuario);
        dialogo.setVisible(true);

        if (dialogo.isSalvo()) {
            atualizar();
        }
    }

    private void excluirUsuario() {

        Usuario usuario = usuarioSelecionado();

        if (usuario == null) {
            return;
        }

        if (!Mensagens.confirmar(this, "Excluir o usuário \"" + usuario.getNome() + "\"?")) {
            return;
        }

        try {
            usuarioService.excluirUsuario(usuario.getId());
            atualizar();
        } catch (RegraNegocioException e) {
            Mensagens.aviso(this, e.getMessage());
        }
    }

    private void configurarCabecalho() {

        EstilosUI.painelFundo(this);
        EstilosUI.painelFundo(pnlCabecalho);

        lblTitulo.setText("Gerenciamento de Usuários");
        lblDescricao.setText("Visualize e gerencie os usuários cadastrados no sistema.");

        EstilosUI.titulo(lblTitulo);
        EstilosUI.texto(lblDescricao);

        pnlCabecalho.setBorder(javax.swing.BorderFactory.createEmptyBorder(25, 25, 10, 25));
        pnlFerramentas.setBackground(EstilosUI.FUNDO);
        pnlFerramentas.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 25, 15, 25));
        pnlListaUsuarios.setBackground(EstilosUI.FUNDO);
        pnlListaUsuarios.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 25, 20, 25));

        // A tabela ocupa todo o espaço disponível
        pnlListaUsuarios.setLayout(new java.awt.BorderLayout());
        pnlListaUsuarios.add(scrUsuarios, java.awt.BorderLayout.CENTER);
    }

    private void configurarBusca() {

        ordenador = new TableRowSorter<>(modelo);
        tabela.setRowSorter(ordenador);

        txtBuscarUsuario.setText("");
        txtBuscarUsuario.putClientProperty("JTextField.placeholderText", "Buscar usuário...");

        txtBuscarUsuario.getDocument().addDocumentListener(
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

        String texto = txtBuscarUsuario.getText().trim();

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
        txtBuscarUsuario = new javax.swing.JTextField();
        btnEditarUsuario = new javax.swing.JButton();
        btnExcluirUsuario = new javax.swing.JButton();
        btnNovoUsuario = new javax.swing.JButton();
        pnlListaUsuarios = new javax.swing.JPanel();
        scrUsuarios = new javax.swing.JScrollPane();
        tblUsuarios = new javax.swing.JTable();

        setBackground(new java.awt.Color(245, 247, 250));
        setLayout(new java.awt.BorderLayout());

        pnlCabecalho.setBackground(new java.awt.Color(245, 247, 250));

        lblTitulo.setText("Usuários");

        lblDescricao.setText("Verifique os Usuários cadastrados no sistema");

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

        txtBuscarUsuario.setText("Buscar Usuário...");
        txtBuscarUsuario.addActionListener(this::txtBuscarUsuarioActionPerformed);

        btnEditarUsuario.setText("Editar");
        btnEditarUsuario.addActionListener(this::btnEditarUsuarioActionPerformed);

        btnExcluirUsuario.setText("Excluir");
        btnExcluirUsuario.addActionListener(this::btnExcluirUsuarioActionPerformed);

        btnNovoUsuario.setText("Novo usuário");
        btnNovoUsuario.addActionListener(this::btnNovoUsuarioActionPerformed);

        javax.swing.GroupLayout pnlFerramentasLayout = new javax.swing.GroupLayout(pnlFerramentas);
        pnlFerramentas.setLayout(pnlFerramentasLayout);
        pnlFerramentasLayout.setHorizontalGroup(
            pnlFerramentasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlFerramentasLayout.createSequentialGroup()
                .addComponent(txtBuscarUsuario, javax.swing.GroupLayout.DEFAULT_SIZE, 351, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnEditarUsuario)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnExcluirUsuario)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnNovoUsuario))
        );
        pnlFerramentasLayout.setVerticalGroup(
            pnlFerramentasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlFerramentasLayout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addGroup(pnlFerramentasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtBuscarUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnEditarUsuario)
                    .addComponent(btnExcluirUsuario)
                    .addComponent(btnNovoUsuario)))
        );


        pnlConteudo.add(pnlFerramentas, java.awt.BorderLayout.NORTH);

        tblUsuarios.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {},
                {}
            },
            new String [] {

            }
        ));
        scrUsuarios.setViewportView(tblUsuarios);

        javax.swing.GroupLayout pnlListaUsuariosLayout = new javax.swing.GroupLayout(pnlListaUsuarios);
        pnlListaUsuarios.setLayout(pnlListaUsuariosLayout);
        pnlListaUsuariosLayout.setHorizontalGroup(
            pnlListaUsuariosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(scrUsuarios)
        );
        pnlListaUsuariosLayout.setVerticalGroup(
            pnlListaUsuariosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlListaUsuariosLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(scrUsuarios)
                .addContainerGap())
        );

        pnlConteudo.add(pnlListaUsuarios, java.awt.BorderLayout.CENTER);

        add(pnlConteudo, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    private void btnEditarUsuarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditarUsuarioActionPerformed
        editarUsuario();
    }//GEN-LAST:event_btnEditarUsuarioActionPerformed

    private void btnExcluirUsuarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExcluirUsuarioActionPerformed
        excluirUsuario();
    }//GEN-LAST:event_btnExcluirUsuarioActionPerformed

    private void btnNovoUsuarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNovoUsuarioActionPerformed
        novoUsuario();
    }//GEN-LAST:event_btnNovoUsuarioActionPerformed

    private void txtBuscarUsuarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtBuscarUsuarioActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtBuscarUsuarioActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnEditarUsuario;
    private javax.swing.JButton btnExcluirUsuario;
    private javax.swing.JButton btnNovoUsuario;
    private javax.swing.JLabel lblDescricao;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JPanel pnlCabecalho;
    private javax.swing.JPanel pnlConteudo;
    private javax.swing.JPanel pnlFerramentas;
    private javax.swing.JPanel pnlListaUsuarios;
    private javax.swing.JScrollPane scrUsuarios;
    private javax.swing.JTable tblUsuarios;
    private javax.swing.JTextField txtBuscarUsuario;
    // End of variables declaration//GEN-END:variables
}
