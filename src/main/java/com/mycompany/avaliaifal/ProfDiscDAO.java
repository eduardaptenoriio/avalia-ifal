
package com.mycompany.avaliaifal;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProfDiscDAO {


    public boolean vincularPorCodigo(int idProfessor, String codigoDisciplina) {
        String sql = "INSERT INTO professor_disciplina (id_professor, id_disciplina) " +
                     "SELECT ?, id FROM disciplina WHERE codigo = ?";
        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idProfessor);
            stmt.setString(2, codigoDisciplina);

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }


    public List<Object[]> listarDisciplinasDoProfessor(int idProfessor) {
        List<Object[]> lista = new ArrayList<>();
        String sql = "SELECT d.id, d.codigo, d.nome, d.carga_horaria " +
                     "FROM disciplina d " +
                     "INNER JOIN professor_disciplina pd ON d.id = pd.id_disciplina " +
                     "WHERE pd.id_professor = ? " +
                     "ORDER BY d.nome";
        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idProfessor);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                lista.add(new Object[]{
                    rs.getInt("id"),
                    rs.getString("codigo"),
                    rs.getString("nome"),
                    rs.getInt("carga_horaria")
                });
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

  
    public boolean removerVinculo(int idProfessor, int idDisciplina) {
        String sql = "DELETE FROM professor_disciplina WHERE id_professor = ? AND id_disciplina = ?";
        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idProfessor);
            stmt.setInt(2, idDisciplina);

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}