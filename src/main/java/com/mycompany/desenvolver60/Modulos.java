
package com.mycompany.desenvolver60;

import java.awt.Color;
import com.mycompany.desenvolver60.modulo1.Modulo1;
import com.mycompany.desenvolver60.modulo3.modulo3_1;
import com.mycompany.desenvolver60.modulo5.Modulo5_1;
import com.mycompany.desenvolver60.modulos.modulo2.Modulos2_1;
import com.mycompany.desenvolver60.modulos.modulo4.Modulo4_1;
import com.mycompany.desenvolver60.modulos.modulo4x2.Modulo4x2_1;


public class Modulos extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Modulos.class.getName());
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
        btnAtividades.setEnabled(false);
        btnAtividades.setBackground(new java.awt.Color(246, 211, 71));
        btnAtividades.setForeground(new java.awt.Color(20, 82, 84));
        btnAtividades.setContentAreaFilled(false);
        btnAtividades.setOpaque(true);
        btnAtividades.setBorderPainted(false);

        btnAtividades.setBorder(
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
            
        });

        btnAjuda.addActionListener(e -> {
            menuPrincipal.setVisible(false);

            javax.swing.JOptionPane.showMessageDialog(
                    this,
                    "Aqui ficará a área de ajuda."
            );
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
    
    public Modulos(){
        initComponents();
        jScrollPane1.setVerticalScrollBarPolicy(
        javax.swing.JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);      
        criarMenu();       
        setResizable(false);
        setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(244,232,184));
        jScrollPane1.setBackground(new Color(244,232,184));
        jPanel1.setBackground(new Color(244,232,184));
        labelBV.setText("<html>Bem-Vindo(a) ao <br> Desenvolver60+ </br> </html");
        labelFF.setFont(FonteUtil.carregarFonte("LeagueSpartan-VariableFont_wght.ttf", 16f));
        labelVa.setFont(FonteUtil.carregarFonte("LeagueSpartan-VariableFont_wght.ttf", 16f));
        labelFI.setFont(FonteUtil.carregarFonte("LeagueSpartan-VariableFont_wght.ttf", 16f));
        labelFI.setText("<html><b>FICAMOS FELIZES POR TER VOCÊ AQUI!</b></html>");
        labelFF.setText("<html><b> ESTA APLICAÇÃO FOI FEITA PARA </b><b>AJUDAR VOCÊ A USAR A</b><b>TECNOLOGIA DE FORMA SIMPLES, NO </b><b>SEU TEMPO E SEM MEDO DE ERRAR.</b></html>");
        labelVa.setText("<html><b>VAMOS CAMINHAR JUNTOS,</b> <b>PASSO A PASSO, PARA QUE</b><b>VOCÊ SE SINTA CADA VEZ</b><b>MAIS CONFIANTE E SEGURO(A) NO MUNDO DIGITAL.</b></html>");
        btnM6.setFont(FonteUtil.carregarFonte("LeagueSpartan-VariableFont_wght.ttf", 16f));
        btnM6.setText("<html><b>MÓDULO 1: CADASTRO EM SISTEMAS</b></html>");
        btnM3.setFont(FonteUtil.carregarFonte("LeagueSpartan-VariableFont_wght.ttf", 16f));
        btnM3.setText("<html><b>MÓDULO 2: WHATSAPP</b></html>");
        btnM4.setFont(FonteUtil.carregarFonte("LeagueSpartan-VariableFont_wght.ttf", 16f));
        btnM4.setText("<html><b>MÓDULO 3: NAVEGAÇÃO DA INTERNET</b></html>");
        btnM7.setFont(FonteUtil.carregarFonte("LeagueSpartan-VariableFont_wght.ttf", 16f));
        btnM7.setText("<html><b>MÓDULO 4: RECONHECENDO AMEAÇAS</b></html>");
        btnM2.setFont(FonteUtil.carregarFonte("LeagueSpartan-VariableFont_wght.ttf", 16f));
        btnM2.setText("<html><b>MÓDULO 4.2: PROTEGENDO SEUS DADOS</b></html>");
        btnM5.setFont(FonteUtil.carregarFonte("LeagueSpartan-VariableFont_wght.ttf", 16f));
        btnM5.setText("<html><b>MÓDULO 5: APLICATIVOS</b></html>"); 
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jSeparator1 = new javax.swing.JSeparator();
        jPanel2 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        btnMenu = new javax.swing.JButton();
        btnAudio = new javax.swing.JButton();
        labelBV = new javax.swing.JLabel();
        labelFF = new javax.swing.JLabel();
        labelVa = new javax.swing.JLabel();
        labelFI = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jPanel1 = new javax.swing.JPanel();
        btnM2 = new com.mycompany.desenvolver60.RoundedButton();
        btnM6 = new com.mycompany.desenvolver60.RoundedButton();
        btnM3 = new com.mycompany.desenvolver60.RoundedButton();
        btnM4 = new com.mycompany.desenvolver60.RoundedButton();
        btnM7 = new com.mycompany.desenvolver60.RoundedButton();
        btnM5 = new com.mycompany.desenvolver60.RoundedButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(106, 195, 198));
        jPanel2.setForeground(new java.awt.Color(106, 195, 198));

        btnMenu.setBackground(new java.awt.Color(106, 195, 198));
        btnMenu.setForeground(new java.awt.Color(255, 255, 255));
        btnMenu.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/menu_30dp_FFFFFF_FILL0_wght400_GRAD0_opsz24.png"))); // NOI18N
        btnMenu.setBorderPainted(false);
        btnMenu.setContentAreaFilled(false);
        btnMenu.setFocusPainted(false);
        btnMenu.addActionListener(this::btnMenuActionPerformed);

        btnAudio.setBackground(new java.awt.Color(0, 204, 204));
        btnAudio.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/select_to_speak_24dp_FFFFFF_FILL0_wght400_GRAD0_opsz24.png"))); // NOI18N
        btnAudio.setToolTipText("Ler a página");
        btnAudio.setBorder(null);
        btnAudio.setBorderPainted(false);
        btnAudio.setContentAreaFilled(false);
        btnAudio.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnAudio.setFocusPainted(false);
        btnAudio.addActionListener(this::btnAudioActionPerformed);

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
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnAudio, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(28, 28, 28))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnAudio, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(btnMenu, javax.swing.GroupLayout.PREFERRED_SIZE, 57, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel3))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );

        getContentPane().add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 549, -1));

        labelBV.setFont(new java.awt.Font("Abril Fatface", 0, 40)); // NOI18N
        labelBV.setForeground(new java.awt.Color(20, 82, 84));
        labelBV.setText("Bem-Vindo(a) ao Desenvolver60+");
        getContentPane().add(labelBV, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 110, 410, 120));

        labelFF.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        labelFF.setText("FICAMOS FELIZES POR TER VOCê AQUI!");
        getContentPane().add(labelFF, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 270, 400, 120));

        labelVa.setText("VAMOS");
        getContentPane().add(labelVa, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 380, 340, 80));

        labelFI.setText("Ficamos");
        getContentPane().add(labelFI, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 260, 340, -1));

        jScrollPane1.setBorder(null);
        jScrollPane1.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane1.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
        jScrollPane1.setPreferredSize(new java.awt.Dimension(550, 200));

        jPanel1.setPreferredSize(new java.awt.Dimension(550, 700));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btnM2.setBackground(new java.awt.Color(246, 211, 71));
        btnM2.setForeground(new java.awt.Color(20, 82, 84));
        btnM2.setText("MÓDULO: CADASTRO EM SISTEMAS");
        btnM2.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnM2.addActionListener(this::btnM2ActionPerformed);
        jPanel1.add(btnM2, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 280, 360, 40));

        btnM6.setBackground(new java.awt.Color(246, 211, 71));
        btnM6.setForeground(new java.awt.Color(20, 82, 84));
        btnM6.setText("MÓDULO: CADASTRO EM SISTEMAS");
        btnM6.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnM6.addActionListener(this::btnM6ActionPerformed);
        jPanel1.add(btnM6, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 80, 360, 40));

        btnM3.setBackground(new java.awt.Color(246, 211, 71));
        btnM3.setForeground(new java.awt.Color(20, 82, 84));
        btnM3.setText("MÓDULO: CADASTRO EM SISTEMAS");
        btnM3.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnM3.addActionListener(this::btnM3ActionPerformed);
        jPanel1.add(btnM3, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 130, 360, 40));

        btnM4.setBackground(new java.awt.Color(246, 211, 71));
        btnM4.setForeground(new java.awt.Color(20, 82, 84));
        btnM4.setText("MÓDULO: CADASTRO EM SISTEMAS");
        btnM4.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnM4.addActionListener(this::btnM4ActionPerformed);
        jPanel1.add(btnM4, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 180, 360, 40));

        btnM7.setBackground(new java.awt.Color(246, 211, 71));
        btnM7.setForeground(new java.awt.Color(20, 82, 84));
        btnM7.setText("MÓDULO: CADASTRO EM SISTEMAS");
        btnM7.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnM7.addActionListener(this::btnM7ActionPerformed);
        jPanel1.add(btnM7, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 230, 360, 40));

        btnM5.setBackground(new java.awt.Color(246, 211, 71));
        btnM5.setForeground(new java.awt.Color(20, 82, 84));
        btnM5.setText("MÓDULO: CADASTRO EM SISTEMAS");
        btnM5.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnM5.addActionListener(this::btnM5ActionPerformed);
        jPanel1.add(btnM5, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 330, 360, 40));

        jScrollPane1.setViewportView(jPanel1);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 490, 530, 450));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnMenuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMenuActionPerformed
          menuPrincipal.show(
                btnMenu,
                0,
                btnMenu.getHeight()
        );
    }//GEN-LAST:event_btnMenuActionPerformed

    private void btnAudioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAudioActionPerformed
        
    }//GEN-LAST:event_btnAudioActionPerformed

    private void btnM2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnM2ActionPerformed
        this.dispose();
        Modulo4x2_1 janela = new Modulo4x2_1();
        janela.setVisible(true);
    }//GEN-LAST:event_btnM2ActionPerformed

    private void btnM6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnM6ActionPerformed
       setVisible(false);
       Modulo1 janela = new Modulo1();
       janela.setVisible(true);
    }//GEN-LAST:event_btnM6ActionPerformed

    private void btnM3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnM3ActionPerformed
       this.dispose();
       Modulos2_1 janela = new Modulos2_1();
       janela.setVisible(true);
    }//GEN-LAST:event_btnM3ActionPerformed

    private void btnM4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnM4ActionPerformed
        this.dispose();
        modulo3_1 janela = new modulo3_1();
        janela.setVisible(true);
    }//GEN-LAST:event_btnM4ActionPerformed

    private void btnM7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnM7ActionPerformed
        this.dispose();
        Modulo4_1 janela = new Modulo4_1();
        janela.setVisible(true);
    }//GEN-LAST:event_btnM7ActionPerformed

    private void btnM5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnM5ActionPerformed
       this.dispose();
        Modulo5_1 janela = new Modulo5_1();
        janela.setVisible(true);
    }//GEN-LAST:event_btnM5ActionPerformed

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
        java.awt.EventQueue.invokeLater(() -> new Modulos().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAudio;
    private com.mycompany.desenvolver60.RoundedButton btnM2;
    private com.mycompany.desenvolver60.RoundedButton btnM3;
    private com.mycompany.desenvolver60.RoundedButton btnM4;
    private com.mycompany.desenvolver60.RoundedButton btnM5;
    private com.mycompany.desenvolver60.RoundedButton btnM6;
    private com.mycompany.desenvolver60.RoundedButton btnM7;
    private javax.swing.JButton btnMenu;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JLabel labelBV;
    private javax.swing.JLabel labelFF;
    private javax.swing.JLabel labelFI;
    private javax.swing.JLabel labelVa;
    // End of variables declaration//GEN-END:variables
}
