/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.desenvolver60;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ProgressoDAO {

    public static void concluirModulo(int idModulo)
            throws SQLException {

        Integer idUsuario = SessaoUsuario.getIdUsuario();

        if (idUsuario == null) {
            throw new SQLException("Nenhum usuário conectado.");
        }

        String sql =
            "INSERT INTO progresso_conteudo " +
            "(id_usuario, id_modulo, concluido, data_conclusao) " +
            "VALUES (?, ?, 1, NOW()) " +
            "ON DUPLICATE KEY UPDATE " +
            "concluido = 1, data_conclusao = NOW()";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setInt(1, idUsuario);
            stmt.setInt(2, idModulo);

            stmt.executeUpdate();
        }
    }
}

