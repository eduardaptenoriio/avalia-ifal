package com.mycompany.avaliaifal;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EstudanteDAO {

    // 1. CADASTRAR
    public boolean cadastrar(String nome, String matricula, String cpf, String senha, String turma, boolean ativo) {
        String sql = "INSERT INTO estudante (nome, matricula, cpf, senha, turma, ativo) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, nome);
            stmt.setString(2, matricula);
            stmt.setString(3, cpf);
            stmt.setString(4, Senha.gerarHash(senha));
            stmt.setString(5, turma);
            stmt.setBoolean(6, ativo);

            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // 2. LISTAR TODOS (para preencher a JTable)
    public List<Object[]> listar() {
        List<Object[]> lista = new ArrayList<>();
        String sql = "SELECT id, nome, matricula, cpf, turma, ativo FROM estudante";
        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                lista.add(new Object[]{
                    rs.getInt("id"),
                    rs.getString("nome"),
                    rs.getString("matricula"),
                    rs.getString("cpf"),
                    rs.getString("turma"),
                    rs.getBoolean("ativo") ? "Sim" : "Não"
                });
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    // 3. ALTERAR
   
public boolean alterar(int id, String nome, String matricula,
        String cpf, String senha, String turma, boolean ativo) {

    boolean alteraSenha = senha != null && !senha.trim().isEmpty();

    String sql;

    if (alteraSenha) {
        sql = "UPDATE estudante SET nome = ?, matricula = ?, "
            + "cpf = ?, senha = ?, turma = ?, ativo = ? WHERE id = ?";
    } else {
        sql = "UPDATE estudante SET nome = ?, matricula = ?, "
            + "cpf = ?, turma = ?, ativo = ? WHERE id = ?";
    }

    try (Connection conn = Conexao.getConexao();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setString(1, nome);
        stmt.setString(2, matricula);
        stmt.setString(3, cpf);

        if (alteraSenha) {
            stmt.setString(4, Senha.gerarHash(senha));
            stmt.setString(5, turma);
            stmt.setBoolean(6, ativo);
            stmt.setInt(7, id);
        } else {
            stmt.setString(4, turma);
            stmt.setBoolean(5, ativo);
            stmt.setInt(6, id);
        }

        int linhasAlteradas = stmt.executeUpdate();
        return linhasAlteradas > 0;

    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}


    // 4. EXCLUIR
    public boolean excluir(int id) {
        String sql = "DELETE FROM estudante WHERE id = ?";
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
// Verifica se a matrícula já existe no banco
public boolean existeMatricula(String matricula, int idAtual) {
    // id != ? serve para permitir alterar outros dados do próprio estudante sem dar conflito de matrícula
    String sql = "SELECT COUNT(*) FROM estudante WHERE matricula = ? AND id != ?";
    try (Connection conn = Conexao.getConexao();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setString(1, matricula);
        stmt.setInt(2, idAtual);
        ResultSet rs = stmt.executeQuery();
        if (rs.next()) {
            return rs.getInt(1) > 0;
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return false;
}

// Verifica se o CPF já existe no banco
public boolean existeCpf(String cpf, int idAtual) {
    if (cpf == null || cpf.trim().isEmpty()) {
        return false;
    }
    String sql = "SELECT COUNT(*) FROM estudante WHERE cpf = ? AND id != ?";
    try (Connection conn = Conexao.getConexao();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setString(1, cpf);
        stmt.setInt(2, idAtual);
        ResultSet rs = stmt.executeQuery();
        if (rs.next()) {
            return rs.getInt(1) > 0;
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return false;
}
    // 5. AUTENTICAR (LOGIN)
    public boolean autenticar(String matricula, String senha) {
        String sql = "SELECT senha FROM estudante WHERE matricula = ? AND ativo = true";
        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, matricula);
            ResultSet rs = stmt.executeQuery();
            return rs.next() && Senha.confere(senha, rs.getString("senha"));
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
public Object[] buscarPorMatricula(String matricula) {
    String sql = "SELECT id, nome, turma FROM estudante WHERE matricula = ?";
    try (Connection conn = Conexao.getConexao();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setString(1, matricula);
        try (ResultSet rs = stmt.executeQuery()) {
            if (rs.next()) {
                return new Object[]{
                    rs.getInt("id"),
                    rs.getString("nome"),
                    rs.getString("turma")
                };
            }
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return null;
}}