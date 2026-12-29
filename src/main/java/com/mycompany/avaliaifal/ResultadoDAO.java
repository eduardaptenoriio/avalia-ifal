package com.mycompany.avaliaifal;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ResultadoDAO {

    public boolean salvar(int idAvaliacao, int idEstudante, int acertos, int total) {
        String sql = "INSERT INTO resultado (id_avaliacao, id_estudante, acertos, total_questoes) VALUES (?, ?, ?, ?)";
        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idAvaliacao);
            stmt.setInt(2, idEstudante);
            stmt.setInt(3, acertos);
            stmt.setInt(4, total);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Object[]> listarPorEstudante(int idEstudante) {
        List<Object[]> lista = new ArrayList<>();
        String sql = "SELECT a.titulo, r.acertos, r.total_questoes, r.data_realizacao "
                   + "FROM resultado r JOIN avaliacao a ON a.id = r.id_avaliacao "
                   + "WHERE r.id_estudante = ? ORDER BY r.data_realizacao DESC";
        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idEstudante);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    lista.add(new Object[]{
                        rs.getString("titulo"),
                        rs.getInt("acertos"),
                        rs.getInt("total_questoes"),
                        rs.getTimestamp("data_realizacao")
                    });
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }
}