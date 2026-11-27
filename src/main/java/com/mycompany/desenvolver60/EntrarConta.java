/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mycompany.desenvolver60;

import java.awt.Color;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;

/**
 *
 * @author steph
 */
public class EntrarConta extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(EntrarConta.class.getName());
    private boolean senhaVisivel = false;
    private javax.swing.JPopupMenu menuPrincipal;
   
        private void criarMenu() {

        menuPrincipal = new javax.swing.JPopupMenu();
        menuPrincipal.setBorder(null);

        javax.swing.JPanel painelMenu = new javax.swing.JPanel();

        painelMenu.setBackground(new java.awt.Color(94, 164, 166));
        painelMenu.setPreferredSize(new java.awt.Dimension(230, 330));
        painelMenu.setMinimumSize(new java.awt.Dimension(230, 330));
        painelMenu.setMaximumSize(new java.awt.Dimension(230, 330));
        menuPrincipal.setPreferredSize(new java.awt.Dimension(230, 330));

        painelMenu.setLayout(
                new javax.swing.BoxLayout(
                        painelMenu,
                        javax.swing.BoxLayout.Y_AXIS
                )
        );

        javax.swing.JButton btnInicio
                = criarBotaoMenu("INÍCIO");

        javax.swing.JButton btnAtividades
                = criarBotaoMenu("ATIVIDADES");

        javax.swing.JButton btnAjuda
                = criarBotaoMenu("AJUDA");

        javax.swing.JButton btnSair
                = criarBotaoMenu("SAIR");

        btnInicio.setAlignmentX(java.awt.Component.CENTER_ALIGNMENT);
        btnAtividades.setAlignmentX(java.awt.Component.CENTER_ALIGNMENT);
        btnAjuda.setAlignmentX(java.awt.Component.CENTER_ALIGNMENT);
        btnSair.setAlignmentX(java.awt.Component.CENTER_ALIGNMENT);

        //destacar o selecionado :0
        btnInicio.setForeground(new java.awt.Color(20, 82, 84));
        btnInicio.setContentAreaFilled(false);
        btnInicio.setOpaque(true);
        btnInicio.setBorderPainted(false);

        btnInicio.setBorder(
                javax.swing.BorderFactory.createLineBorder(
                        new java.awt.Color(246, 211, 71),
                        3,
                        true
                )
        );

        painelMenu.add(javax.swing.Box.createVerticalStrut(35));

        painelMenu.add(btnInicio);
        painelMenu.add(javax.swing.Box.createVerticalStrut(12));

        painelMenu.add(btnAtividades);
        painelMenu.add(javax.swing.Box.createVerticalStrut(12));

        painelMenu.add(btnAjuda);
        painelMenu.add(javax.swing.Box.createVerticalStrut(15));

        javax.swing.JSeparator separador
                = new javax.swing.JSeparator();

        separador.setMaximumSize(
                new java.awt.Dimension(190, 3)
        );

        painelMenu.add(separador);
        painelMenu.add(javax.swing.Box.createVerticalStrut(15));

        painelMenu.add(btnSair);

        btnInicio.addActionListener(e -> {
            menuPrincipal.setVisible(false);
            this.dispose();
            Janela1 janela = new Janela1();
            janela.setVisible(true);
        });
   
        btnAtividades.addActionListener(e -> {
            menuPrincipal.setVisible(false);
            this.dispose();
            Modulos janela = new Modulos();
            janela.setVisible(true);
        });

        btnAjuda.addActionListener(e -> {
            menuPrincipal.setVisible(false);

            this.dispose();
            Ajuda janela = new Ajuda();
            janela.setVisible(true);
        });

        btnSair.addActionListener(e -> {

            int resposta
                    = javax.swing.JOptionPane.showConfirmDialog(
                            this,
                            "Deseja realmente sair do aplicativo?",
                            "Sair",
                            javax.swing.JOptionPane.YES_NO_OPTION
                    );

            if (resposta == javax.swing.JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        });

        menuPrincipal.add(painelMenu);
    }

    private javax.swing.JButton criarBotaoMenu(String texto) {

        javax.swing.JButton botaoMenu
                = new javax.swing.JButton(texto);

        botaoMenu.setMaximumSize(
                new java.awt.Dimension(190, 48)
        );

        botaoMenu.setPreferredSize(
                new java.awt.Dimension(190, 48)
        );

        botaoMenu.setFont(
                new java.awt.Font(
                        "Times New Roman",
                        java.awt.Font.BOLD,
                        22
                )
        );

        botaoMenu.setForeground(java.awt.Color.WHITE);

        botaoMenu.setBackground(
                new java.awt.Color(94, 164, 166)
        );

        botaoMenu.setBorderPainted(false);
        botaoMenu.setFocusPainted(false);
        botaoMenu.setContentAreaFilled(false);

        botaoMenu.setCursor(
                java.awt.Cursor.getPredefinedCursor(
                        java.awt.Cursor.HAND_CURSOR
                )
        );

        return botaoMenu;
    }
    
    public EntrarConta() {
        initComponents();
        setResizable(false);
        setLocationRelativeTo(null);
        
        criarMenu();
        
        getContentPane().setBackground(new Color(244, 232, 184));
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        btnMenu = new javax.swing.JButton();
        roundedPanel1 = new com.mycompany.desenvolver60.RoundedPanel();
        jLabelC = new javax.swing.JLabel();
        roundedPanel2 = new com.mycompany.desenvolver60.RoundedPanel();
        label23 = new javax.swing.JLabel();
        cadastroBnt = new com.mycompany.desenvolver60.RoundedButton();
        SenhaL = new javax.swing.JPasswordField();
        EmailL = new javax.swing.JTextField();
        btnVerSenha = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setPreferredSize(new java.awt.Dimension(549, 765));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/Design sem nome (4) (2) (1).png"))); // NOI18N

        jPanel2.setBackground(new java.awt.Color(106, 195, 198));
        jPanel2.setForeground(new java.awt.Color(106, 195, 198));

        btnMenu.setBackground(new java.awt.Color(106, 195, 198));
        btnMenu.setForeground(new java.awt.Color(255, 255, 255));
        btnMenu.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/menu_30dp_FFFFFF_FILL0_wght400_GRAD0_opsz24.png"))); // NOI18N
        btnMenu.setBorderPainted(false);
        btnMenu.setContentAreaFilled(false);
        btnMenu.setFocusPainted(false);
        btnMenu.addActionListener(this::btnMenuActionPerformed);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(198, 198, 198))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(btnMenu, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(btnMenu, javax.swing.GroupLayout.PREFERRED_SIZE, 57, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        roundedPanel1.setBackground(new java.awt.Color(106, 195, 198));

        jLabelC.setFont(new java.awt.Font("Segoe UI", 1, 28)); // NOI18N
        jLabelC.setForeground(new java.awt.Color(255, 255, 255));
        jLabelC.setText("Entre com sua conta");

        roundedPanel2.setBackground(new java.awt.Color(106, 195, 198));

        label23.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        label23.setForeground(new java.awt.Color(20, 82, 84));
        label23.setText("Preencha com seus dados");

        cadastroBnt.setBackground(new java.awt.Color(246, 211, 71));
        cadastroBnt.setBorder(null);
        cadastroBnt.setForeground(new java.awt.Color(20, 82, 84));
        cadastroBnt.setText("Entrar");
        cadastroBnt.setToolTipText("Clique aqui para iniciar as atividades");
        cadastroBnt.setBorderPainted(true);
        cadastroBnt.setDebugGraphicsOptions(javax.swing.DebugGraphics.NONE_OPTION);
        cadastroBnt.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        cadastroBnt.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                cadastroBntMouseClicked(evt);
            }
        });
        cadastroBnt.addActionListener(this::cadastroBntActionPerformed);

        SenhaL.setBorder(javax.swing.BorderFactory.createTitledBorder("Senha"));
        SenhaL.addActionListener(this::SenhaLActionPerformed);

        EmailL.setBorder(javax.swing.BorderFactory.createTitledBorder("E-mail"));
        EmailL.setName(""); // NOI18N
        EmailL.addActionListener(this::EmailLActionPerformed);

        javax.swing.GroupLayout roundedPanel2Layout = new javax.swing.GroupLayout(roundedPanel2);
        roundedPanel2.setLayout(roundedPanel2Layout);
        roundedPanel2Layout.setHorizontalGroup(
            roundedPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(roundedPanel2Layout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addGroup(roundedPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(label23, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(EmailL, javax.swing.GroupLayout.DEFAULT_SIZE, 272, Short.MAX_VALUE)
                    .addComponent(SenhaL))
                .addContainerGap())
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, roundedPanel2Layout.createSequentialGroup()
                .addContainerGap(94, Short.MAX_VALUE)
                .addComponent(cadastroBnt, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(76, 76, 76))
        );
        roundedPanel2Layout.setVerticalGroup(
            roundedPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(roundedPanel2Layout.createSequentialGroup()
                .addGap(51, 51, 51)
                .addComponent(label23)
                .addGap(29, 29, 29)
                .addComponent(EmailL, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(34, 34, 34)
                .addComponent(SenhaL, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(cadastroBnt, javax.swing.GroupLayout.PREFERRED_SIZE, 52, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(135, Short.MAX_VALUE))
        );

        btnVerSenha.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/visibility_16dp_000000_FILL0_wght400_GRAD0_opsz20 (1)_1.png"))); // NOI18N
        btnVerSenha.addActionListener(this::btnVerSenhaActionPerformed);

        javax.swing.GroupLayout roundedPanel1Layout = new javax.swing.GroupLayout(roundedPanel1);
        roundedPanel1.setLayout(roundedPanel1Layout);
        roundedPanel1Layout.setHorizontalGroup(
            roundedPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(roundedPanel1Layout.createSequentialGroup()
                .addGap(33, 33, 33)
                .addGroup(roundedPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(btnVerSenha, javax.swing.GroupLayout.PREFERRED_SIZE, 19, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabelC, javax.swing.GroupLayout.PREFERRED_SIZE, 304, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(11, Short.MAX_VALUE))
            .addGroup(roundedPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(roundedPanel1Layout.createSequentialGroup()
                    .addGap(9, 9, 9)
                    .addComponent(roundedPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(9, Short.MAX_VALUE)))
        );
        roundedPanel1Layout.setVerticalGroup(
            roundedPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(roundedPanel1Layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(jLabelC)
                .addGap(170, 170, 170)
                .addComponent(btnVerSenha, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(roundedPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(roundedPanel1Layout.createSequentialGroup()
                    .addContainerGap()
                    .addComponent(roundedPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addGap(94, 94, 94)
                .addComponent(roundedPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(49, 49, 49)
                .addComponent(roundedPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 394, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 73, Short.MAX_VALUE)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 298, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnMenuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMenuActionPerformed
        menuPrincipal.show(
                btnMenu,
                0,
                btnMenu.getHeight()
        );
    }//GEN-LAST:event_btnMenuActionPerformed

    private void btnVerSenhaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVerSenhaActionPerformed

        if (senhaVisivel) {
            SenhaL.setEchoChar('•');
            senhaVisivel = false;
        } else {
            SenhaL.setEchoChar((char) 0);
            senhaVisivel = true;
        }
    }//GEN-LAST:event_btnVerSenhaActionPerformed

    private void EmailLActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_EmailLActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_EmailLActionPerformed

    private void SenhaLActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SenhaLActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_SenhaLActionPerformed

    private void cadastroBntActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cadastroBntActionPerformed
        String email = EmailL.getText().trim();
    String senha = new String(SenhaL.getPassword());

    if (email.isEmpty() || senha.isEmpty()) {
        JOptionPane.showMessageDialog(
            this,
            "Preencha o e-mail e a senha."
        );
        return;
    }

    String sql = "SELECT id, verificado FROM dadosCadastro "
               + "WHERE email = ? AND senha = ?";

    try (
        Connection conexao = Conexao.conectar();
        PreparedStatement stmt = conexao.prepareStatement(sql)
    ) {

        stmt.setString(1, email);
        stmt.setString(2, senha);

        try (ResultSet resultado = stmt.executeQuery()) {

            if (!resultado.next()) {
                JOptionPane.showMessageDialog(
                    this,
                    "E-mail ou senha incorretos."
                );
                return;
            }

            if (!resultado.getBoolean("verificado")) {
                JOptionPane.showMessageDialog(
                    this,
                    "Seu e-mail ainda não foi verificado."
                );
                return;
            }

            int idUsuario = resultado.getInt("id");

            SessaoUsuario.iniciarSessao(idUsuario);

            this.dispose();
            Modulos janela = new Modulos();
            janela.setVisible(true);
        }

    } catch (SQLException e) {

        JOptionPane.showMessageDialog(
            this,
            "Erro ao acessar o banco de dados: " + e.getMessage()
        );

        e.printStackTrace();
    }
        
    }//GEN-LAST:event_cadastroBntActionPerformed

    private void cadastroBntMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_cadastroBntMouseClicked

    }//GEN-LAST:event_cadastroBntMouseClicked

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

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new EntrarConta().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField EmailL;
    private javax.swing.JPasswordField SenhaL;
    private javax.swing.JButton btnMenu;
    private javax.swing.JButton btnVerSenha;
    private com.mycompany.desenvolver60.RoundedButton cadastroBnt;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabelC;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JLabel label23;
    private com.mycompany.desenvolver60.RoundedPanel roundedPanel1;
    private com.mycompany.desenvolver60.RoundedPanel roundedPanel2;
    // End of variables declaration//GEN-END:variables
}
