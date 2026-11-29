/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JDialog.java to edit this template
 */
package com.mycompany.gerenciamentorequisitos.views;

import com.mycompany.gerenciamentorequisitos.service.UsuarioService;
import com.mycompany.gerenciamentorequisitos.model.Projeto;
import com.mycompany.gerenciamentorequisitos.utils.EstilosUI;
import com.mycompany.gerenciamentorequisitos.enums.StatusProjeto;
import com.mycompany.gerenciamentorequisitos.model.Usuario;

import javax.swing.DefaultListModel;
import javax.swing.JList;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.JPopupMenu;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

import java.util.List;
/**
 *
 * @author kevin
 */
public class TelaCadastroProjeto extends javax.swing.JDialog {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(TelaCadastroProjeto.class.getName());
    private Projeto projetoCadastrado;
    
    private final UsuarioService usuarioService = new UsuarioService();

    private Usuario usuarioResponsavelSelecionado;

    private JPopupMenu popupUsuarios;
    private JTextField txtPesquisarUsuario;
    private JList<Usuario> listaUsuarios;
    private DefaultListModel<Usuario> modeloUsuarios;

    /**
     * Creates new form TelaCadastroProjeto
     */
    public TelaCadastroProjeto(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        
        configurarPopupUsuarios();

        lblTitulo.setText("Novo projeto");

        configurarEstilos();

        setTitle("Cadastro de Projeto");
        setResizable(false);
        setLocationRelativeTo(parent);
    }

    private void configurarEstilos() {

        getContentPane().setBackground(EstilosUI.FUNDO);

        EstilosUI.titulo(lblTitulo);

        EstilosUI.texto(lblNome);
        EstilosUI.texto(lblDescricao);
        EstilosUI.texto(lblResponsavel);
        EstilosUI.texto(lblStatus);

        EstilosUI.campoTexto(txtNome);
        EstilosUI.campoTexto(txtResponsavel);

        EstilosUI.botaoPrimario(btnCadastrar);
        EstilosUI.botaoSecundario(btnCancelar);

        cmbStatus.setFont(EstilosUI.NORMAL);
    }
    
    private void configurarPopupUsuarios() {

        popupUsuarios = new JPopupMenu();

        txtPesquisarUsuario = new JTextField();
        txtPesquisarUsuario.setFont(EstilosUI.NORMAL);
        txtPesquisarUsuario.setToolTipText("Pesquisar usuário pelo nome");

        modeloUsuarios = new DefaultListModel<>();
        listaUsuarios = new JList<>(modeloUsuarios);

        listaUsuarios.setFont(EstilosUI.NORMAL);
        listaUsuarios.setSelectionMode(
                javax.swing.ListSelectionModel.SINGLE_SELECTION
        );

        javax.swing.JPanel painel = new javax.swing.JPanel(
                new java.awt.BorderLayout(0, 8)
        );

        painel.setBorder(
                javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10)
        );

        painel.setPreferredSize(new java.awt.Dimension(300, 220));

        painel.add(txtPesquisarUsuario, java.awt.BorderLayout.NORTH);

        painel.add(
                new JScrollPane(listaUsuarios),
                java.awt.BorderLayout.CENTER
        );

        popupUsuarios.add(painel);

        txtPesquisarUsuario.getDocument().addDocumentListener(
                new DocumentListener() {

            @Override
            public void insertUpdate(DocumentEvent e) {
                filtrarUsuarios();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                filtrarUsuarios();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                filtrarUsuarios();
            }
        });

        listaUsuarios.addMouseListener(new java.awt.event.MouseAdapter() {

            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                if (e.getClickCount() == 1) {
                    selecionarUsuario();
                }
            }
        });

        listaUsuarios.addKeyListener(new java.awt.event.KeyAdapter() {

            @Override
            public void keyPressed(java.awt.event.KeyEvent e) {
                if (e.getKeyCode() == java.awt.event.KeyEvent.VK_ENTER) {
                    selecionarUsuario();
                }
            }
        });
    }
    
    private void exibirPopupUsuarios() {
        modeloUsuarios.clear();

        List<Usuario> usuarios = usuarioService.listarUsuarios();

        if (usuarios.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(
                    this,
                    "Nenhum usuário cadastrado no sistema.",
                    "Atenção",
                    javax.swing.JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        txtPesquisarUsuario.setText("");

        for (Usuario usuario : usuarios) {
            modeloUsuarios.addElement(usuario);
        }

        popupUsuarios.show(
                btnSelecionarResponsavel,
                0,
                btnSelecionarResponsavel.getHeight()
        );

        txtPesquisarUsuario.requestFocusInWindow();
    }
    
    private void filtrarUsuarios() {
        String pesquisa = txtPesquisarUsuario.getText()
                .trim()
                .toLowerCase();

        modeloUsuarios.clear();

        for (Usuario usuario : usuarioService.listarUsuarios()) {

            if (usuario.getNome().toLowerCase().contains(pesquisa)) {
                modeloUsuarios.addElement(usuario);
            }
        }
    }
    
    private void selecionarUsuario() {
        Usuario selecionado = listaUsuarios.getSelectedValue();

        if (selecionado == null) {
            return;
        }

        usuarioResponsavelSelecionado = selecionado;

        txtResponsavel.setText(selecionado.getNome());

        popupUsuarios.setVisible(false);
    }

    private void cadastrarProjeto() {

        String nome = txtNome.getText().trim();
        String descricao = txtDescricao.getText().trim();

        if (nome.isEmpty() || descricao.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(
                    this,
                    "Preencha todos os campos!",
                    "Atenção",
                    javax.swing.JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        if (usuarioResponsavelSelecionado == null) {
            javax.swing.JOptionPane.showMessageDialog(
                    this,
                    "Selecione um responsável para o projeto.",
                    "Atenção",
                    javax.swing.JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        StatusProjeto status = obterStatusSelecionado();

        Projeto novoProjeto = new Projeto(
                0,
                nome,
                descricao,
                status,
                usuarioResponsavelSelecionado
        );

        this.projetoCadastrado = novoProjeto;

        javax.swing.JOptionPane.showMessageDialog(
                this,
                "Projeto cadastrado com sucesso!",
                "Cadastro concluído",
                javax.swing.JOptionPane.INFORMATION_MESSAGE
        );

        dispose();
    }

    private StatusProjeto obterStatusSelecionado() {

        String status = this.cmbStatus.getSelectedItem().toString();

        switch (status) {
            case "Planejamento":
                return StatusProjeto.PLANEJAMENTO;

            case "Em andamento":
                return StatusProjeto.EM_ANDAMENTO;

            case "Em pausa":
                return StatusProjeto.EM_PAUSA;

            case "Concluído":
                return StatusProjeto.CONCLUIDO;

            case "Cancelado":
                return StatusProjeto.CANCELADO;

            default:
                throw new IllegalArgumentException("Status inválido.");
        }
    }

    public Projeto getProjetoCadastrado() {
        return projetoCadastrado;
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitulo = new javax.swing.JLabel();
        lblNome = new javax.swing.JLabel();
        txtNome = new javax.swing.JTextField();
        lblDescricao = new javax.swing.JLabel();
        lblResponsavel = new javax.swing.JLabel();
        txtResponsavel = new javax.swing.JTextField();
        lblStatus = new javax.swing.JLabel();
        cmbStatus = new javax.swing.JComboBox<>();
        btnCancelar = new javax.swing.JButton();
        btnCadastrar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtDescricao = new javax.swing.JTextArea();
        btnSelecionarResponsavel = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        lblTitulo.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblTitulo.setText("Cadastro de projetos");

        lblNome.setText("Nome");

        txtNome.setForeground(new java.awt.Color(153, 153, 153));
        txtNome.setToolTipText("");
        txtNome.addActionListener(this::txtNomeActionPerformed);

        lblDescricao.setText("Descrição");

        lblResponsavel.setText("Responsável");

        txtResponsavel.setEditable(false);
        txtResponsavel.setText("Nenhum usuário selecionado");
        txtResponsavel.setToolTipText("");
        txtResponsavel.addActionListener(this::txtResponsavelActionPerformed);

        lblStatus.setText("Status");

        cmbStatus.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Planejamento", "Em andamento", "Em pausa", "Concluído", "Cancelado" }));
        cmbStatus.addActionListener(this::cmbStatusActionPerformed);

        btnCancelar.setText("Cancelar");
        btnCancelar.addActionListener(this::btnCancelarActionPerformed);

        btnCadastrar.setBackground(new java.awt.Color(21, 128, 61));
        btnCadastrar.setForeground(new java.awt.Color(255, 255, 255));
        btnCadastrar.setText("Cadastrar projeto");
        btnCadastrar.addActionListener(this::btnCadastrarActionPerformed);

        txtDescricao.setColumns(20);
        txtDescricao.setForeground(new java.awt.Color(153, 153, 153));
        txtDescricao.setRows(5);
        jScrollPane1.setViewportView(txtDescricao);

        btnSelecionarResponsavel.setText("Selecionar");
        btnSelecionarResponsavel.setToolTipText("Pesquisar usuários cadastrados");
        btnSelecionarResponsavel.addActionListener(this::btnSelecionarResponsavelActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(53, 53, 53)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblDescricao)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addGap(0, 0, Short.MAX_VALUE)
                                .addComponent(btnCancelar)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btnCadastrar)
                                .addGap(20, 20, 20))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 268, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addContainerGap(33, Short.MAX_VALUE))))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(lblStatus, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(cmbStatus, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(lblResponsavel)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtResponsavel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnSelecionarResponsavel))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(lblNome, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtNome, javax.swing.GroupLayout.PREFERRED_SIZE, 189, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(0, 0, Short.MAX_VALUE))))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lblTitulo)
                .addGap(113, 113, 113))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addComponent(lblTitulo)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblNome)
                    .addComponent(txtNome, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(26, 26, 26)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblDescricao)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(22, 22, 22)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblResponsavel)
                    .addComponent(txtResponsavel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSelecionarResponsavel))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblStatus)
                    .addComponent(cmbStatus, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 61, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnCadastrar)
                    .addComponent(btnCancelar))
                .addGap(18, 18, 18))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtNomeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNomeActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNomeActionPerformed

    private void txtResponsavelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtResponsavelActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtResponsavelActionPerformed

    private void btnCancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelarActionPerformed
        dispose();
    }//GEN-LAST:event_btnCancelarActionPerformed

    private void cmbStatusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbStatusActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbStatusActionPerformed

    private void btnCadastrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCadastrarActionPerformed
        cadastrarProjeto();

    }//GEN-LAST:event_btnCadastrarActionPerformed

    private void btnSelecionarResponsavelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSelecionarResponsavelActionPerformed
        // TODO add your handling code here:
        exibirPopupUsuarios();
    }//GEN-LAST:event_btnSelecionarResponsavelActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the dialog */
        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                TelaCadastroProjeto dialog = new TelaCadastroProjeto(new javax.swing.JFrame(), true);
                dialog.addWindowListener(new java.awt.event.WindowAdapter() {
                    @Override
                    public void windowClosing(java.awt.event.WindowEvent e) {
                        System.exit(0);
                    }
                });
                dialog.setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCadastrar;
    private javax.swing.JButton btnCancelar;
    private javax.swing.JButton btnSelecionarResponsavel;
    private javax.swing.JComboBox<String> cmbStatus;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblDescricao;
    private javax.swing.JLabel lblNome;
    private javax.swing.JLabel lblResponsavel;
    private javax.swing.JLabel lblStatus;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JTextArea txtDescricao;
    private javax.swing.JTextField txtNome;
    private javax.swing.JTextField txtResponsavel;
    // End of variables declaration//GEN-END:variables
}
