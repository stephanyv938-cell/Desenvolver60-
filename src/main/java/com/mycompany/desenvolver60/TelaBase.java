package com.mycompany.desenvolver60;

import java.awt.Color;
import java.sql.SQLException;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

public class TelaBase extends JFrame {

    protected static final Color COR_FUNDO = new Color(244, 232, 184);


    protected void configurarJanela(boolean redimensionavel) {
        setResizable(redimensionavel);
        setLocationRelativeTo(null);
        getContentPane().setBackground(COR_FUNDO);
    }

    protected void abrir(JFrame proxima) {
        proxima.setVisible(true);
    }

    protected void ocultarEAbrir(JFrame proxima) {
        setVisible(false);
        abrir(proxima);
    }
    
    protected void descartarEAbrir(JFrame proxima) {
        dispose();
        abrir(proxima);
    }

  protected void registrarConclusaoModulo(int idModulo) {
    try {
        ProgressoDAO.concluirModulo(idModulo);
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(
                this,
                "Não foi possível salvar o progresso do módulo.\n" + e.getMessage(),
                "Erro ao salvar progresso",
                JOptionPane.ERROR_MESSAGE
        );
    }
}

    public static void executar(JFrame tela) {
        tela.setVisible(true);
    }
}