package com.mycompany.desenvolver60;

public class TelaModulo extends TelaBase {

    private static final int LARGURA_SLIDE = 549;
    private static final int ALTURA_SLIDE = 765;

    protected void configurarSlide(boolean redimensionavel) {
        configurarJanela(redimensionavel);
        getContentPane().setSize(LARGURA_SLIDE, ALTURA_SLIDE);
    }
}
