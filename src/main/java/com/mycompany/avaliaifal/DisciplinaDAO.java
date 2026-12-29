package com.mycompany.avaliaifal;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DisciplinaDAO {

    public boolean existeCodigo(String codigo, int idIgnorar) {
        String sql = "SELECT id FROM disciplina WHERE codigo = ? AND id != ?";
        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, codigo);
            stmt.setInt(2, idIgnorar);
            ResultSet rs = stmt.executeQuery();
            return rs.next();
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean cadastrar(String nome, String codigo, int cargaHoraria, boolean ativo) {
        String sql = "INSERT INTO disciplina (nome, codigo, carga_horaria, ativo) VALUES (?, ?, ?, ?)";
        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, nome);
            stmt.setString(2, codigo);
            stmt.setInt(3, cargaHoraria);
            stmt.setBoolean(4, ativo);

            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Object[]> listar() {
        List<Object[]> lista = new ArrayList<>();
        String sql = "SELECT id, codigo, nome, carga_horaria, ativo FROM disciplina ORDER BY nome";
        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                lista.add(new Object[]{
                    rs.getInt("id"),
                    rs.getString("codigo"),
                    rs.getString("nome"),
                    rs.getInt("carga_horaria"),
                    rs.getBoolean("ativo") ? "Sim" : "Não"
                });
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    public List<String> listarNomesDisciplinas() {
        List<String> lista = new ArrayList<>();
        String sql = "SELECT nome FROM disciplina WHERE ativo = true ORDER BY nome";
        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                lista.add(rs.getString("nome"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }
        public List<Disciplina> listarAtivas() {
    List<Disciplina> lista = new ArrayList<>();
    String sql = "SELECT id, nome FROM disciplina WHERE ativo = true ORDER BY nome";
    try (Connection conn = Conexao.getConexao();
         PreparedStatement stmt = conn.prepareStatement(sql);
         ResultSet rs = stmt.executeQuery()) {

        while (rs.next()) {
            lista.add(new Disciplina(rs.getInt("id"), rs.getString("nome")));
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return lista;
}
        public List<Disciplina> listarAtivasDoProfessor(int idProfessor) {
    List<Disciplina> lista = new ArrayList<>();
    String sql = "SELECT d.id, d.nome FROM disciplina d "
               + "INNER JOIN professor_disciplina pd ON d.id = pd.id_disciplina "
               + "WHERE pd.id_professor = ? AND d.ativo = true ORDER BY d.nome";
    try (Connection conn = Conexao.getConexao();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setInt(1, idProfessor);
        ResultSet rs = stmt.executeQuery();
        while (rs.next()) {
            lista.add(new Disciplina(rs.getInt("id"), rs.getString("nome")));
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return lista;
}

    public boolean alterar(int id, String nome, String codigo, int cargaHoraria, boolean ativo) {
        String sql = "UPDATE disciplina SET nome = ?, codigo = ?, carga_horaria = ?, ativo = ? WHERE id = ?";
        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, nome);
            stmt.setString(2, codigo);
            stmt.setInt(3, cargaHoraria);
            stmt.setBoolean(4, ativo);
            stmt.setInt(5, id);

            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean excluir(int id) {
        String sql = "DELETE FROM disciplina WHERE id = ?";
        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}