package com.mycompany.avaliaifal;

import java.sql.Statement;
import java.sql.Timestamp;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Date;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class AvaliacaoDAO {

    public boolean salvar(Avaliacao avaliacao) {
        String sqlAvaliacao = "INSERT INTO avaliacao (titulo, id_disciplina, id_turma, id_professor, data_inicio, data_fim, ativo) VALUES (?, ?, ?, ?, ?, ?, ?)";
        String sqlQuestao = "INSERT INTO avaliacao_questao (id_avaliacao, id_questao) VALUES (?, ?)";

        Connection conn = null;
        PreparedStatement stmtAvaliacao = null;
        PreparedStatement stmtQuestao = null;
        ResultSet rs = null;

        try {
            conn = Conexao.getConexao();
            conn.setAutoCommit(false);

            stmtAvaliacao = conn.prepareStatement(sqlAvaliacao, Statement.RETURN_GENERATED_KEYS);
            stmtAvaliacao.setString(1, avaliacao.getTitulo());
            stmtAvaliacao.setInt(2, avaliacao.getIdDisciplina());
            stmtAvaliacao.setInt(3, avaliacao.getIdTurma());
            stmtAvaliacao.setInt(4, avaliacao.getIdProfessor());
            stmtAvaliacao.setTimestamp(5, new Timestamp(avaliacao.getDataInicio().getTime()));
            stmtAvaliacao.setTimestamp(6, new Timestamp(avaliacao.getDataFim().getTime()));
            stmtAvaliacao.setBoolean(7, avaliacao.isAtivo());

            int linhasAfetadas = stmtAvaliacao.executeUpdate();

            if (linhasAfetadas > 0) {
                rs = stmtAvaliacao.getGeneratedKeys();
                if (rs.next()) {
                    int idAvaliacaoGerado = rs.getInt(1);
                    avaliacao.setId(idAvaliacaoGerado);

                    stmtQuestao = conn.prepareStatement(sqlQuestao);
                    for (Questao q : avaliacao.getQuestoes()) {
                        stmtQuestao.setInt(1, idAvaliacaoGerado);
                        stmtQuestao.setInt(2, q.getId());
                        stmtQuestao.addBatch();
                    }
                    stmtQuestao.executeBatch();
                }
            }

            conn.commit();
            return true;

        } catch (SQLException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
            e.printStackTrace();
            return false;

        } finally {
            try {
                if (rs != null) rs.close();
                if (stmtAvaliacao != null) stmtAvaliacao.close();
                if (stmtQuestao != null) stmtQuestao.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    public List<Avaliacao> listarPorProfessor(int idProfessor) {
        List<Avaliacao> lista = new ArrayList<>();
        String sql = "SELECT * FROM avaliacao WHERE id_professor = ?";

        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idProfessor);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Avaliacao a = new Avaliacao();
                a.setId(rs.getInt("id"));
                a.setTitulo(rs.getString("titulo"));
                a.setDataInicio(rs.getTimestamp("data_inicio"));
                a.setDataFim(rs.getTimestamp("data_fim"));
                lista.add(a);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    public List<Avaliacao> buscarPorTurmaEDataAtual(int idTurma) {
        List<Avaliacao> lista = new ArrayList<>();

        String sql = "SELECT * FROM avaliacao WHERE id_turma = ? "
                   + "AND DATE(data_inicio) <= ? AND DATE(data_fim) >= ?";

        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            Date hoje = Date.valueOf(LocalDate.now());
            stmt.setInt(1, idTurma);
            stmt.setDate(2, hoje);
            stmt.setDate(3, hoje);

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Avaliacao ava = new Avaliacao();
                ava.setId(rs.getInt("id"));
                ava.setTitulo(rs.getString("titulo"));
                lista.add(ava);
            }

        } catch (SQLException e) {
            System.err.println("Erro ao buscar avaliações da turma: " + e.getMessage());
        }

        return lista;
    }

    public List<Avaliacao> listarDisponiveisPorTurma(int idTurma, int idEstudante) {
        List<Avaliacao> lista = new ArrayList<>();
        String sql = "SELECT * FROM avaliacao WHERE id_turma = ? AND ativo = TRUE "
                   + "AND DATE(data_inicio) <= ? AND DATE(data_fim) >= ? "
                   + "AND id NOT IN (SELECT id_avaliacao FROM resultado WHERE id_estudante = ?) "
                   + "ORDER BY data_fim";

        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            Date hoje = Date.valueOf(LocalDate.now());
            stmt.setInt(1, idTurma);
            stmt.setDate(2, hoje);
            stmt.setDate(3, hoje);
            stmt.setInt(4, idEstudante);

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Avaliacao a = new Avaliacao();
                    a.setId(rs.getInt("id"));
                    a.setTitulo(rs.getString("titulo"));
                    a.setIdTurma(rs.getInt("id_turma"));
                    a.setIdDisciplina(rs.getInt("id_disciplina"));
                    a.setDataInicio(rs.getTimestamp("data_inicio"));
                    a.setDataFim(rs.getTimestamp("data_fim"));
                    lista.add(a);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    public List<Avaliacao> listarTodas() {
        List<Avaliacao> lista = new ArrayList<>();
        String sql = "SELECT * FROM avaliacao";

        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Avaliacao a = new Avaliacao();
                a.setId(rs.getInt("id"));
                a.setTitulo(rs.getString("titulo"));
                a.setDataInicio(rs.getTimestamp("data_inicio"));
                a.setDataFim(rs.getTimestamp("data_fim"));
                lista.add(a);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    public boolean alterar(Avaliacao avaliacao) {
        String sql = "UPDATE avaliacao SET titulo = ?, id_disciplina = ?, id_turma = ?, data_inicio = ?, data_fim = ? WHERE id = ?";

        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, avaliacao.getTitulo());
            stmt.setInt(2, avaliacao.getIdDisciplina());
            stmt.setInt(3, avaliacao.getIdTurma());
            stmt.setTimestamp(4, new Timestamp(avaliacao.getDataInicio().getTime()));
            stmt.setTimestamp(5, new Timestamp(avaliacao.getDataFim().getTime()));
            stmt.setInt(6, avaliacao.getId());

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean excluir(int id) {
        String sqlRelacionamento = "DELETE FROM avaliacao_questao WHERE id_avaliacao = ?";
        String sqlAvaliacao = "DELETE FROM avaliacao WHERE id = ?";

        Connection conn = null;
        try {
            conn = Conexao.getConexao();
            conn.setAutoCommit(false);

            try (PreparedStatement stmtRel = conn.prepareStatement(sqlRelacionamento)) {
                stmtRel.setInt(1, id);
                stmtRel.executeUpdate();
            }

            boolean sucesso = false;
            try (PreparedStatement stmtAva = conn.prepareStatement(sqlAvaliacao)) {
                stmtAva.setInt(1, id);
                sucesso = stmtAva.executeUpdate() > 0;
            }

            conn.commit();
            return sucesso;
        } catch (SQLException e) {
            if (conn != null) {
                try { conn.rollback(); } catch (SQLException ex) { ex.printStackTrace(); }
            }
            e.printStackTrace();
            return false;
        } finally {
            if (conn != null) {
                try { conn.close(); } catch (SQLException e) { e.printStackTrace(); }
            }
        }
    }
}