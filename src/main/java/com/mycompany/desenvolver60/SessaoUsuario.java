/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.desenvolver60;

/**
 *
 * @author steph
 */
public class SessaoUsuario {
     private static Integer idUsuario = null;

    public static void iniciarSessao(int id) {
        idUsuario = id;
    }

    public static Integer getIdUsuario() {
        return idUsuario;
    }

    public static boolean estaLogado() {
        return idUsuario != null;
    }

    public static void encerrarSessao() {
        idUsuario = null;
    }
}
