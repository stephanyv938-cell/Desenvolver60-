
package com.mycompany.desenvolver60;

import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPopupMenu;
import javax.swing.JSeparator;

public class TelaComMenu extends TelaBase {

    public enum ItemMenu {
        INICIO,
        ATIVIDADES,
        AJUDA,
    }

    protected JPopupMenu menuPrincipal;

    protected void criarMenu(ItemMenu itemDestacado) {

        menuPrincipal = new JPopupMenu();
        menuPrincipal.setBorder(null);

        JPanel painelMenu = new JPanel();

        painelMenu.setBackground(new Color(94, 164, 166));
        painelMenu.setPreferredSize(new Dimension(230, 430));
        painelMenu.setMinimumSize(new Dimension(230, 430));
        painelMenu.setMaximumSize(new Dimension(230, 430));

        menuPrincipal.setPreferredSize(new Dimension(230, 430));

        painelMenu.setLayout(new BoxLayout(painelMenu, BoxLayout.Y_AXIS));

        JButton btnInicio = criarBotaoMenu("INÍCIO");
        JButton btnAtividades = criarBotaoMenu("ATIVIDADES");
        JButton btnAjuda = criarBotaoMenu("AJUDA");
        JButton btnSair = criarBotaoMenu("SAIR");

        btnInicio.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnAtividades.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnAjuda.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnSair.setAlignmentX(Component.CENTER_ALIGNMENT);

        switch (itemDestacado) {
            case INICIO -> destacarItem(btnInicio);

            case ATIVIDADES -> destacarItem(btnAtividades);
                
                

            case AJUDA -> destacarItem(btnAjuda);
        }

        painelMenu.add(Box.createVerticalStrut(20));

        painelMenu.add(btnInicio);
        painelMenu.add(Box.createVerticalStrut(10));

        painelMenu.add(btnAtividades);
        painelMenu.add(Box.createVerticalStrut(10));

        painelMenu.add(btnAjuda);
        painelMenu.add(Box.createVerticalStrut(15));

        JSeparator separador = new JSeparator();
        separador.setMaximumSize(new Dimension(190, 3));

        painelMenu.add(separador);
        painelMenu.add(Box.createVerticalStrut(15));

        painelMenu.add(btnSair);
        
        btnInicio.addActionListener(e -> {
            menuPrincipal.setVisible(false);
            irParaInicio();
        });

        btnAtividades.addActionListener(e -> {
            menuPrincipal.setVisible(false);
            irParaAtividades();
        });

        btnAjuda.addActionListener(e -> {
            menuPrincipal.setVisible(false);

            this.dispose();
            Ajuda janela = new Ajuda();
            janela.setVisible(true);
        });

        btnSair.addActionListener(e -> {

            int resposta = JOptionPane.showConfirmDialog(
                    this,
                    "Deseja realmente sair do aplicativo?",
                    "Sair",
                    JOptionPane.YES_NO_OPTION
            );

            if (resposta == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        });

        menuPrincipal.add(painelMenu);
    }

    protected void irParaInicio() {
        this.dispose();
        Janela1 janela = new Janela1();
        janela.setVisible(true);
    }

    protected void irParaAtividades() {
        this.dispose();
        Modulos janela = new Modulos();
        janela.setVisible(true);
    }
    
    private void destacarItem(JButton botao) {

        botao.setEnabled(false);
        botao.setBackground(new Color(246, 211, 71));
        botao.setForeground(new Color(20, 82, 84));
        botao.setContentAreaFilled(false);
        botao.setOpaque(true);
        botao.setBorderPainted(false);

        botao.setBorder(
                BorderFactory.createLineBorder(
                        new Color(246, 211, 71),
                        3,
                        true
                )
        );
    }

    private JButton criarBotaoMenu(String texto) {

        JButton botaoMenu = new JButton(texto);

        botaoMenu.setMaximumSize(new Dimension(190, 48));
        botaoMenu.setPreferredSize(new Dimension(190, 48));

        botaoMenu.setFont(new Font("Times New Roman", Font.BOLD, 19));

        botaoMenu.setForeground(Color.WHITE);
        botaoMenu.setBackground(new Color(94, 164, 166));

        botaoMenu.setBorderPainted(false);
        botaoMenu.setFocusPainted(false);
        botaoMenu.setContentAreaFilled(false);

        botaoMenu.setCursor(
                Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
        );

        return botaoMenu;
    }
}

