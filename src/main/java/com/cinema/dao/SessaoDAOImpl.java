package com.cinema.dao;

import com.cinema.database.FabricaDeConexao;
import com.cinema.models.Filme;
import com.cinema.models.Sessao;
import com.cinema.models.Usuario;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class SessaoDAOImpl implements SessaoDAO {
    
    @Override
    public void salvar(Sessao sessao) {
        String sql = "INSERT INTO sessoes (usuario_id, filme_id, data_sessao, sala) VALUES (?, ?, ?, ?)";
        
        try (Connection conn = FabricaDeConexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            stmt.setInt(1, sessao.getUsuarioId());
            stmt.setInt(2, sessao.getFilmeId());
            stmt.setTimestamp(3, Timestamp.valueOf(sessao.getDataSessao()));
            stmt.setString(4, sessao.getSala());
            
            stmt.executeUpdate();
            
            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                sessao.setId(rs.getInt(1));
            }
            
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao salvar sessão", e);
        }
    }
    
    @Override
    public Optional<Sessao> buscarPorId(int id) {
        String sql = "SELECT s.*, u.nome as usuario_nome, u.email, f.titulo as filme_titulo " +
                    "FROM sessoes s " +
                    "JOIN usuarios u ON s.usuario_id = u.id " +
                    "JOIN filmes f ON s.filme_id = f.id " +
                    "WHERE s.id = ?";
        
        try (Connection conn = FabricaDeConexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return Optional.of(mapearSessaoCompleta(rs));
            }
            
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar sessão por ID", e);
        }
        
        return Optional.empty();
    }
    
    @Override
    public List<Sessao> listarTodas() {
        String sql = "SELECT * FROM sessoes ORDER BY data_sessao DESC";
        List<Sessao> sessoes = new ArrayList<>();
        
        try (Connection conn = FabricaDeConexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                sessoes.add(mapearSessao(rs));
            }
            
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar sessões", e);
        }
        
        return sessoes;
    }
    
    @Override
    public List<Sessao> listarPorUsuario(int usuarioId) {
        String sql = "SELECT s.*, f.titulo as filme_titulo, f.duracao, f.genero " +
                    "FROM sessoes s " +
                    "JOIN filmes f ON s.filme_id = f.id " +
                    "WHERE s.usuario_id = ? " +
                    "ORDER BY s.data_sessao DESC";
        List<Sessao> sessoes = new ArrayList<>();
        
        try (Connection conn = FabricaDeConexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, usuarioId);
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                Sessao sessao = mapearSessao(rs);
                
                Filme filme = new Filme();
                filme.setTitulo(rs.getString("filme_titulo"));
                filme.setDuracao(rs.getInt("duracao"));
                filme.setGenero(rs.getString("genero"));
                sessao.setFilme(filme);
                
                sessoes.add(sessao);
            }
            
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar sessões por usuário", e);
        }
        
        return sessoes;
    }
    
    @Override
    public List<Sessao> listarPorFilme(int filmeId) {
        String sql = "SELECT s.*, u.nome as usuario_nome " +
                    "FROM sessoes s " +
                    "JOIN usuarios u ON s.usuario_id = u.id " +
                    "WHERE s.filme_id = ? " +
                    "ORDER BY s.data_sessao";
        List<Sessao> sessoes = new ArrayList<>();
        
        try (Connection conn = FabricaDeConexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, filmeId);
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                Sessao sessao = mapearSessao(rs);
                
                Usuario usuario = new Usuario();
                usuario.setNome(rs.getString("usuario_nome"));
                sessao.setUsuario(usuario);
                
                sessoes.add(sessao);
            }
            
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar sessões por filme", e);
        }
        
        return sessoes;
    }
    
    @Override
    public void atualizar(Sessao sessao) {
        String sql = "UPDATE sessoes SET usuario_id = ?, filme_id = ?, data_sessao = ?, sala = ? WHERE id = ?";
        
        try (Connection conn = FabricaDeConexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, sessao.getUsuarioId());
            stmt.setInt(2, sessao.getFilmeId());
            stmt.setTimestamp(3, Timestamp.valueOf(sessao.getDataSessao()));
            stmt.setString(4, sessao.getSala());
            stmt.setInt(5, sessao.getId());
            
            stmt.executeUpdate();
            
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar sessão", e);
        }
    }
    
    @Override
    public void deletar(int id) {
        String sql = "DELETE FROM sessoes WHERE id = ?";
        
        try (Connection conn = FabricaDeConexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            stmt.executeUpdate();
            
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao deletar sessão", e);
        }
    }
    
    @Override
    public List<Sessao> buscarPorData(LocalDateTime data) {
        String sql = "SELECT * FROM sessoes WHERE DATE(data_sessao) = DATE(?) ORDER BY data_sessao";
        List<Sessao> sessoes = new ArrayList<>();
        
        try (Connection conn = FabricaDeConexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setTimestamp(1, Timestamp.valueOf(data));
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                sessoes.add(mapearSessao(rs));
            }
            
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar sessões por data", e);
        }
        
        return sessoes;
    }
    
    @Override
    public int contarSessoesPorUsuario(int usuarioId) {
        String sql = "SELECT COUNT(*) FROM sessoes WHERE usuario_id = ?";
        
        try (Connection conn = FabricaDeConexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, usuarioId);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return rs.getInt(1);
            }
            
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao contar sessões", e);
        }
        
        return 0;
    }
    
    @Override
    public List<Sessao> listarComDetalhes() {
        String sql = "SELECT s.*, u.nome as usuario_nome, f.titulo as filme_titulo " +
                    "FROM sessoes s " +
                    "JOIN usuarios u ON s.usuario_id = u.id " +
                    "JOIN filmes f ON s.filme_id = f.id " +
                    "ORDER BY s.data_sessao DESC";
        List<Sessao> sessoes = new ArrayList<>();
        
        try (Connection conn = FabricaDeConexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                sessoes.add(mapearSessaoCompleta(rs));
            }
            
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar sessões com detalhes", e);
        }
        
        return sessoes;
    }
    
    private Sessao mapearSessao(ResultSet rs) throws SQLException {
        Sessao sessao = new Sessao();
        sessao.setId(rs.getInt("id"));
        sessao.setUsuarioId(rs.getInt("usuario_id"));
        sessao.setFilmeId(rs.getInt("filme_id"));
        sessao.setDataSessao(rs.getTimestamp("data_sessao").toLocalDateTime());
        sessao.setSala(rs.getString("sala"));
        sessao.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
        return sessao;
    }
    
    private Sessao mapearSessaoCompleta(ResultSet rs) throws SQLException {
        Sessao sessao = mapearSessao(rs);
        
        Usuario usuario = new Usuario();
        usuario.setId(rs.getInt("usuario_id"));
        usuario.setNome(rs.getString("usuario_nome"));
        usuario.setEmail(rs.getString("email"));
        sessao.setUsuario(usuario);
        
        Filme filme = new Filme();
        filme.setId(rs.getInt("filme_id"));
        filme.setTitulo(rs.getString("filme_titulo"));
        sessao.setFilme(filme);
        
        return sessao;
    }
}