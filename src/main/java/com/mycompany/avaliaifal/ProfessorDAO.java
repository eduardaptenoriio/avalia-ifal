/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.avaliaifal;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProfessorDAO {

   
public boolean existeMatricula(String siape, int idAtual) {
    String sql = "SELECT COUNT(*) FROM professor WHERE siape = ? AND id != ?";
    try (Connection conn = Conexao.getConexao();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setString(1, siape);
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

public boolean existeCpf(String cpf, int idAtual) {
    if (cpf == null || cpf.trim().isEmpty()) {
        return false;
    }
    String sql = "SELECT COUNT(*) FROM professor WHERE cpf = ? AND id != ?";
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
    public boolean cadastrar(String nome, String siape, String cpf, String senha, boolean ativo) {
        String sql = "INSERT INTO professor (nome, siape, cpf, senha, ativo) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, nome);
            stmt.setString(2, siape);
            stmt.setString(3, cpf);
            stmt.setString(4, Senha.gerarHash(senha));
            stmt.setBoolean(5, ativo);

            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // 2. LISTAR TODOS
    public List<Object[]> listar() {
        List<Object[]> lista = new ArrayList<>();
        String sql = "SELECT id, nome, siape, cpf, ativo FROM professor";
        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                lista.add(new Object[]{
                    rs.getInt("id"),
                    rs.getString("nome"),
                    rs.getString("siape"),
                    rs.getString("cpf"),
                    rs.getBoolean("ativo") ? "Sim" : "Não"
                });
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }
public int obterIdPorNome(String nome) {
    String sql = "SELECT id FROM professor WHERE nome = ?";
    try (Connection conn = Conexao.getConexao();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setString(1, nome);
        ResultSet rs = stmt.executeQuery();

        if (rs.next()) {
            return rs.getInt("id");
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return -1;
}
    // 3. ALTERAR PROFESSOR
    public boolean alterar(int id, String nome, String siape, String cpf, String senha, boolean ativo) {
        boolean alteraSenha = senha != null && !senha.trim().isEmpty();
        String sql;

        if (alteraSenha) {
            sql = "UPDATE professor SET nome = ?, siape = ?, cpf = ?, senha = ?, ativo = ? WHERE id = ?";
        } else {
            sql = "UPDATE professor SET nome = ?, siape = ?, cpf = ?, ativo = ? WHERE id = ?";
        }

        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, nome);
            stmt.setString(2, siape);
            stmt.setString(3, cpf);

            if (alteraSenha) {
                stmt.setString(4, Senha.gerarHash(senha));
                stmt.setBoolean(5, ativo);
                stmt.setInt(6, id);
            } else {
                stmt.setBoolean(4, ativo);
                stmt.setInt(5, id);
            }

            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // 4. EXCLUIR PROFESSOR
    public boolean excluir(int id) {
        String sql = "DELETE FROM professor WHERE id = ?";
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

    // 5. AUTENTICAR (LOGIN)
    public boolean autenticar(String siape, String senha) {
        String sql = "SELECT senha FROM professor WHERE siape = ? AND ativo = true";
        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, siape);
            ResultSet rs = stmt.executeQuery();
            return rs.next() && Senha.confere(senha, rs.getString("senha"));
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    } 
    public Professor buscarPorSiape(String siape) {
    String sql = "SELECT id, nome FROM professor WHERE siape = ?";
    try (Connection conn = Conexao.getConexao();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setString(1, siape);
        ResultSet rs = stmt.executeQuery();
        if (rs.next()) {
            return new Professor(rs.getInt("id"), rs.getString("nome"));
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return null;
}
    public List<String> listarNomesProfessores() {
    List<String> lista = new ArrayList<>();
    String sql = "SELECT nome FROM professor WHERE ativo = true ORDER BY nome";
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
}
