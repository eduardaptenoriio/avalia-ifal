package com.mycompany.avaliaifal;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class QuestaoDAO {

    public boolean cadastrar(String enunciado, String altA, String altB, String altC, String altD, String altE,
                             String respostaCorreta, String professor, String disciplina) {
        String sql = "INSERT INTO questao "
                + "(enunciado, alternativa_a, alternativa_b, alternativa_c, alternativa_d, alternativa_e, "
                + "resposta_correta, professor, disciplina) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, enunciado);
            stmt.setString(2, altA);
            stmt.setString(3, altB);
            stmt.setString(4, altC);
            stmt.setString(5, altD);
            stmt.setString(6, altE);
            stmt.setString(7, respostaCorreta);
            stmt.setString(8, professor);
            stmt.setString(9, disciplina);

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    } public List<Object[]> listarPorProfessor(String nomeProfessor) {
    List<Object[]> lista = new ArrayList<>();
    String sql = "SELECT id, enunciado, resposta_correta, professor, disciplina "
               + "FROM questao WHERE professor = ? ORDER BY id DESC";
    try (Connection conn = Conexao.getConexao();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setString(1, nomeProfessor);
        ResultSet rs = stmt.executeQuery();
        while (rs.next()) {
            lista.add(new Object[]{
                rs.getInt("id"),
                rs.getString("enunciado"),
                rs.getString("resposta_correta"),
                rs.getString("professor"),
                rs.getString("disciplina") != null ? rs.getString("disciplina") : "Não informada"
            });
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return lista;
}

    public List<Object[]> listar() {
        List<Object[]> lista = new ArrayList<>();
        String sql = "SELECT id, enunciado, resposta_correta, professor, disciplina "
                + "FROM questao ORDER BY id";
        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                lista.add(new Object[]{
                    rs.getInt("id"),
                    rs.getString("enunciado"),
                    rs.getString("resposta_correta"),
                    rs.getString("professor") != null ? rs.getString("professor") : "Não informado",
                    rs.getString("disciplina") != null ? rs.getString("disciplina") : "Não informada"
                });
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    public boolean alterar(int id, String enunciado, String altA, String altB, String altC, String altD, String altE,
                           String respostaCorreta, String professor, String disciplina) {
        String sql = "UPDATE questao SET enunciado = ?, alternativa_a = ?, alternativa_b = ?, "
                + "alternativa_c = ?, alternativa_d = ?, alternativa_e = ?, "
                + "resposta_correta = ?, professor = ?, disciplina = ? "
                + "WHERE id = ?";
        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, enunciado);
            stmt.setString(2, altA);
            stmt.setString(3, altB);
            stmt.setString(4, altC);
            stmt.setString(5, altD);
            stmt.setString(6, altE);
            stmt.setString(7, respostaCorreta);
            stmt.setString(8, professor);
            stmt.setString(9, disciplina);
            stmt.setInt(10, id);

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Questao> listarPorDisciplina(String nomeDisciplina) {
        List<Questao> lista = new ArrayList<>();
        String sql = "SELECT id, enunciado FROM questao WHERE disciplina = ? ORDER BY id";
        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, nomeDisciplina);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Questao q = new Questao();
                    q.setId(rs.getInt("id"));
                    q.setEnunciado(rs.getString("enunciado"));
                    lista.add(q);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    public Object[] buscarPorId(int id) {
        String sql = "SELECT * FROM questao WHERE id = ?";
        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Object[]{
                        rs.getInt("id"),
                        rs.getString("enunciado"),
                        rs.getString("resposta_correta"),
                        rs.getString("professor"),
                        rs.getString("disciplina"),
                        rs.getString("alternativa_a"),
                        rs.getString("alternativa_b"),
                        rs.getString("alternativa_c"),
                        rs.getString("alternativa_d"),
                        rs.getString("alternativa_e")
                    };
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean excluir(int id) {
        String sql = "DELETE FROM questao WHERE id = ?";
        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

  
    public List<Questao> buscarPorAvaliacao(int idAvaliacao) {
        List<Questao> lista = new ArrayList<>();
        String sql = "SELECT q.* FROM questao q "
                + "JOIN avaliacao_questao aq ON aq.id_questao = q.id "
                + "WHERE aq.id_avaliacao = ? ORDER BY q.id";
        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idAvaliacao);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Questao q = new Questao();
                    q.setId(rs.getInt("id"));
                    q.setEnunciado(rs.getString("enunciado"));
                    q.setOpcaoA(rs.getString("alternativa_a"));
                    q.setOpcaoB(rs.getString("alternativa_b"));
                    q.setOpcaoC(rs.getString("alternativa_c"));
                    q.setOpcaoD(rs.getString("alternativa_d"));
                    q.setOpcaoE(rs.getString("alternativa_e"));
                    q.setRespostaCorreta(rs.getString("resposta_correta"));
                    lista.add(q);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }
}