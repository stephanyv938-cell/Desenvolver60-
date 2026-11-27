package com.mycompany.desenvolver60;

import javax.swing.JPasswordField;

public class TelaConta extends TelaBase {

    private boolean senhaVisivel = false;

    protected void alternarVisibilidadeSenha(JPasswordField campoSenha) {
        if (senhaVisivel) {
            campoSenha.setEchoChar('•');
            senhaVisivel = false;
        } else {
            campoSenha.setEchoChar((char) 0);
            senhaVisivel = true;
        }
    }
}
