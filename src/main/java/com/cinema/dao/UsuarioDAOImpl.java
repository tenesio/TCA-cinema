package com.cinema.dao;

import com.cinema.database.FabricaDeConexao;
import com.cinema.models.Usuario;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class UsuarioDAOImpl implements UsuarioDAO {
    
    @Override
    public void salvar(Usuario usuario) {
        String sql = "INSERT INTO usuarios (nome, email, senha, tipo, ativo) VALUES (?, ?, ?, ?, ?)";
        
        try (Connection conn = FabricaDeConexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            stmt.setString(1, usuario.getNome());
            stmt.setString(2, usuario.getEmail());
            stmt.setString(3, usuario.getSenha());
            stmt.setString(4, usuario.getTipo());
            stmt.setBoolean(5, usuario.isAtivo());
            
            stmt.executeUpdate();
            
            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                usuario.setId(rs.getInt(1));
            }
            
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao salvar usuário", e);
        }
    }
    
    @Override
    public Optional<Usuario> buscarPorId(int id) {
        String sql = "SELECT * FROM usuarios WHERE id = ? AND ativo = TRUE";
        
        try (Connection conn = FabricaDeConexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return Optional.of(mapearUsuario(rs));
            }
            
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar usuário por ID", e);
        }
        
        return Optional.empty();
    }
    
    @Override
    public Optional<Usuario> buscarPorEmail(String email) {
        String sql = "SELECT * FROM usuarios WHERE email = ? AND ativo = TRUE";
        
        System.out.println("🔍 Buscando usuário por email: " + email);
        
        try (Connection conn = FabricaDeConexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, email);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    System.out.println("✅ Usuário encontrado: " + email);
                    return Optional.of(mapearUsuario(rs));
                }
                System.out.println("❌ Usuário NÃO encontrado: " + email);
            }
            
        } catch (SQLException e) {
            System.err.println("💥 ERRO ao buscar por email: " + email);
            e.printStackTrace();
            throw new RuntimeException("Erro ao buscar usuário por email", e);
        }
        
        return Optional.empty();
    }
    
    @Override
    public List<Usuario> listarTodos() {
        String sql = "SELECT * FROM usuarios WHERE ativo = TRUE";
        List<Usuario> usuarios = new ArrayList<>();
        
        try (Connection conn = FabricaDeConexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                usuarios.add(mapearUsuario(rs));
            }
            
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar usuários", e);
        }
        
        return usuarios;
    }
    
    @Override
    public void atualizar(Usuario usuario) {
        String sql = "UPDATE usuarios SET nome = ?, email = ?, senha = ?, tipo = ? WHERE id = ?";
        
        try (Connection conn = FabricaDeConexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, usuario.getNome());
            stmt.setString(2, usuario.getEmail());
            stmt.setString(3, usuario.getSenha());
            stmt.setString(4, usuario.getTipo());
            stmt.setInt(5, usuario.getId());
            
            stmt.executeUpdate();
            
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar usuário", e);
        }
    }
    
    @Override
    public void deletar(int id) {
        String sql = "DELETE FROM usuarios WHERE id = ?";
        
        try (Connection conn = FabricaDeConexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            stmt.executeUpdate();
            
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao deletar usuário", e);
        }
    }
    
    @Override
    public void softDelete(int id) {
        String sql = "UPDATE usuarios SET ativo = FALSE WHERE id = ?";
        
        try (Connection conn = FabricaDeConexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            stmt.executeUpdate();
            
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao desativar usuário", e);
        }
    }
    
    @Override
public boolean autenticar(String email, String senha) {
    String sql = "SELECT COUNT(*) FROM usuarios WHERE email = ? AND senha = ? AND ativo = TRUE";
    
    System.out.println("🔐 AUTENTICAR - Iniciando para: " + email);
    
    try (Connection conn = FabricaDeConexao.getConexao();
         PreparedStatement stmt = conn.prepareStatement(sql)) {
        
        stmt.setString(1, email);
        stmt.setString(2, senha);
        
        try (ResultSet rs = stmt.executeQuery()) {
            if (rs.next()) {
                int count = rs.getInt(1);
                System.out.println("✅ Autenticação: count = " + count);
                return count > 0;
            }
            return false;
        }
        
    } catch (SQLException e) {
        System.err.println("💥 ERRO em autenticar:");
        e.printStackTrace();
        throw new RuntimeException("Erro ao autenticar usuário", e);
    }
}
    
    @Override
    public boolean emailExiste(String email) {
        String sql = "SELECT COUNT(*) FROM usuarios WHERE email = ?";
        
        try (Connection conn = FabricaDeConexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, email);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
            
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao verificar email", e);
        }
        
        return false;
    }
    
    private Usuario mapearUsuario(ResultSet rs) throws SQLException {
        Usuario usuario = new Usuario();
        usuario.setId(rs.getInt("id"));
        usuario.setNome(rs.getString("nome"));
        usuario.setEmail(rs.getString("email"));
        usuario.setSenha(rs.getString("senha"));
        usuario.setTipo(rs.getString("tipo"));
        usuario.setDataCadastro(rs.getTimestamp("data_cadastro").toLocalDateTime());
        usuario.setAtivo(rs.getBoolean("ativo"));
        return usuario;
    }
}