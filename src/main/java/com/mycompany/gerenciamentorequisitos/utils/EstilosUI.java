package com.mycompany.gerenciamentorequisitos.utils;

import java.awt.Color;
import java.awt.Font;
import java.awt.Insets;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.JTable;
import javax.swing.JScrollPane;
import javax.swing.BorderFactory;

public final class EstilosUI {

    // =====================================
    // PALETA DE CORES
    // =====================================
    public static final Color FUNDO = new Color(245, 247, 250);
    public static final Color CARTAO = new Color(255, 255, 255);

    public static final Color MENU = new Color(36, 59, 83);
    public static final Color PRIMARIA = new Color(57, 120, 184);
    public static final Color PRIMARIA_HOVER = new Color(43, 99, 157);

    public static final Color TEXTO = new Color(36, 59, 83);
    public static final Color TEXTO_SECUNDARIO = new Color(102, 112, 133);

    public static final Color BORDA = new Color(220, 229, 238);
    public static final Color SELECAO = new Color(232, 241, 250);
    public static final Color PERIGO = new Color(192, 57, 43);

    // =====================================
    // TIPOGRAFIA
    // =====================================
    public static final Font TITULO
            = new Font("Segoe UI", Font.BOLD, 24);

    public static final Font SUBTITULO
            = new Font("Segoe UI", Font.BOLD, 16);

    public static final Font NORMAL
            = new Font("Segoe UI", Font.PLAIN, 13);

    public static final Font BOTAO
            = new Font("Segoe UI", Font.BOLD, 13);

    // =====================================
    // CONFIGURAÇÃO GLOBAL
    // =====================================
    public static void configurarTema() {

        javax.swing.UIManager.put("defaultFont", NORMAL);

        javax.swing.UIManager.put("Component.arc", 10);
        javax.swing.UIManager.put("Button.arc", 10);
        javax.swing.UIManager.put("TextComponent.arc", 8);

        javax.swing.UIManager.put(
                "Button.margin",
                new Insets(9, 16, 9, 16)
        );

    }

    // =====================================
    // ESTILOS DE COMPONENTES
    // =====================================
    // Botão principal
    public static void botaoPrimario(JButton botao) {

        botao.setBackground(PRIMARIA);
        botao.setForeground(Color.WHITE);
        botao.setFont(BOTAO);
        botao.setFocusPainted(false);
        botao.setCursor(new java.awt.Cursor(
                java.awt.Cursor.HAND_CURSOR
        ));

    }

    // Botão secundário
    public static void botaoSecundario(JButton botao) {

        botao.setBackground(CARTAO);
        botao.setForeground(TEXTO);
        botao.setFont(BOTAO);
        botao.setFocusPainted(false);
        botao.setCursor(new java.awt.Cursor(
                java.awt.Cursor.HAND_CURSOR
        ));

    }

    // Título
    public static void titulo(JLabel label) {

        label.setFont(TITULO);
        label.setForeground(TEXTO);

    }

    // Subtítulo
    public static void subtitulo(JLabel label) {

        label.setFont(SUBTITULO);
        label.setForeground(TEXTO);

    }

    // Texto comum
    public static void texto(JLabel label) {

        label.setFont(NORMAL);
        label.setForeground(TEXTO_SECUNDARIO);

    }

    // Painel de fundo
    public static void painelFundo(JPanel painel) {

        painel.setBackground(FUNDO);

    }

    // Painel de cartão
    public static void painelCartao(JPanel painel) {

        painel.setBackground(CARTAO);
        painel.setBorder(
                BorderFactory.createEmptyBorder(16, 16, 16, 16)
        );

    }

    // Campo de texto
    public static void campoTexto(JTextField campo) {

        campo.setFont(NORMAL);
        campo.setForeground(TEXTO);
        campo.setBackground(CARTAO);

    }


    // Botão de ação destrutiva (excluir)
    public static void botaoPerigo(JButton botao) {

        botao.setBackground(CARTAO);
        botao.setForeground(PERIGO);
        botao.setFont(BOTAO);
        botao.setFocusPainted(false);
        botao.setCursor(new java.awt.Cursor(
                java.awt.Cursor.HAND_CURSOR
        ));
    }

    // Aparência padrão das tabelas do sistema
    public static void tabela(JTable tabela, JScrollPane rolagem) {

        tabela.setFont(NORMAL);
        tabela.setForeground(TEXTO);
        tabela.setBackground(CARTAO);
        tabela.setRowHeight(38);
        tabela.setShowGrid(true);
        tabela.setGridColor(BORDA);
        tabela.setSelectionBackground(SELECAO);
        tabela.setSelectionForeground(TEXTO);
        tabela.setFillsViewportHeight(true);
        tabela.getTableHeader().setReorderingAllowed(false);
        tabela.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);

        javax.swing.table.JTableHeader cabecalho = tabela.getTableHeader();
        cabecalho.setFont(BOTAO);
        cabecalho.setBackground(MENU);
        cabecalho.setForeground(Color.WHITE);
        cabecalho.setPreferredSize(new java.awt.Dimension(0, 42));

        rolagem.setBorder(BorderFactory.createLineBorder(BORDA));
    }

    // Modelo de tabela somente leitura
    public static javax.swing.table.DefaultTableModel modeloSomenteLeitura(String... colunas) {
        return new javax.swing.table.DefaultTableModel(colunas, 0) {
            @Override
            public boolean isCellEditable(int linha, int coluna) {
                return false;
            }
        };
    }

    public static void botaoMenu(JButton botao) {

        botao.setBackground(MENU);
        botao.setForeground(Color.WHITE);
        botao.setFont(BOTAO);
        botao.setFocusPainted(false);
        botao.setBorderPainted(false);
        botao.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        botao.setCursor(new java.awt.Cursor(
                java.awt.Cursor.HAND_CURSOR
        ));
    }
}
