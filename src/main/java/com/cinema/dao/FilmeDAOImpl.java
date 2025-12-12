package com.cinema.dao;

import com.cinema.database.FabricaDeConexao;
import com.cinema.models.Filme;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class FilmeDAOImpl implements FilmeDAO {
    
    @Override
    public void salvar(Filme filme) {
        String sql = "INSERT INTO filmes (titulo, descricao, duracao, genero, poster_url, ativo) VALUES (?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = FabricaDeConexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            stmt.setString(1, filme.getTitulo());
            stmt.setString(2, filme.getDescricao());
            stmt.setInt(3, filme.getDuracao());
            stmt.setString(4, filme.getGenero());
            stmt.setString(5, filme.getPosterUrl());
            stmt.setBoolean(6, filme.isAtivo());
            
            stmt.executeUpdate();
            
            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                filme.setId(rs.getInt(1));
            }
            
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao salvar filme", e);
        }
    }
    
    @Override
    public Optional<Filme> buscarPorId(int id) {
        String sql = "SELECT * FROM filmes WHERE id = ? AND ativo = TRUE";
        
        try (Connection conn = FabricaDeConexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return Optional.of(mapearFilme(rs));
            }
            
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar filme por ID", e);
        }
        
        return Optional.empty();
    }
    
    @Override
public List<Filme> listarTodos() {
    String sql = "SELECT * FROM filmes WHERE ativo = TRUE ORDER BY titulo";
    List<Filme> filmes = new ArrayList<>();
    
    try (Connection conn = FabricaDeConexao.getConexao();
         PreparedStatement stmt = conn.prepareStatement(sql);
         ResultSet rs = stmt.executeQuery()) {
        
        System.out.println("🔍 Executando query: " + sql);
        
        while (rs.next()) {
            try {
                Filme filme = mapearFilme(rs);
                if (filme != null && filme.getTitulo() != null) {
                    System.out.println("  ✅ Filme mapeado: " + filme.getId() + " - " + filme.getTitulo());
                    filmes.add(filme);
                } else {
                    System.out.println("  ⚠️ Filme nulo ou sem título: ID=" + rs.getInt("id"));
                }
            } catch (SQLException e) {
                System.err.println("  ❌ Erro ao mapear filme: " + e.getMessage());
            }
        }
        
        System.out.println("📊 Total de filmes válidos: " + filmes.size());
        
    } catch (SQLException e) {
        System.err.println("❌ ERRO SQL em listarTodos: " + e.getMessage());
        e.printStackTrace();
        throw new RuntimeException("Erro ao listar filmes", e);
    }
    
    return filmes;
}
    
    @Override
    public List<Filme> listarAtivos() {
        return listarTodos();
    }
    
    @Override
    public void atualizar(Filme filme) {
        String sql = "UPDATE filmes SET titulo = ?, descricao = ?, duracao = ?, genero = ?, poster_url = ? WHERE id = ?";
        
        try (Connection conn = FabricaDeConexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, filme.getTitulo());
            stmt.setString(2, filme.getDescricao());
            stmt.setInt(3, filme.getDuracao());
            stmt.setString(4, filme.getGenero());
            stmt.setString(5, filme.getPosterUrl());
            stmt.setInt(6, filme.getId());
            
            stmt.executeUpdate();
            
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar filme", e);
        }
    }
    
    @Override
    public void deletar(int id) {
        String sql = "DELETE FROM filmes WHERE id = ?";
        
        try (Connection conn = FabricaDeConexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            stmt.executeUpdate();
            
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao deletar filme", e);
        }
    }
    
    @Override
    public void softDelete(int id) {
        String sql = "UPDATE filmes SET ativo = FALSE WHERE id = ?";
        
        try (Connection conn = FabricaDeConexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            stmt.executeUpdate();
            
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao desativar filme", e);
        }
    }
    
    @Override
    public List<Filme> buscarPorGenero(String genero) {
        String sql = "SELECT * FROM filmes WHERE genero LIKE ? AND ativo = TRUE ORDER BY titulo";
        List<Filme> filmes = new ArrayList<>();
        
        try (Connection conn = FabricaDeConexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, "%" + genero + "%");
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                filmes.add(mapearFilme(rs));
            }
            
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar filmes por gênero", e);
        }
        
        return filmes;
    }
    
    @Override
    public List<Filme> buscarPorTitulo(String titulo) {
        String sql = "SELECT * FROM filmes WHERE titulo LIKE ? AND ativo = TRUE ORDER BY titulo";
        List<Filme> filmes = new ArrayList<>();
        
        try (Connection conn = FabricaDeConexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, "%" + titulo + "%");
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                filmes.add(mapearFilme(rs));
            }
            
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar filmes por título", e);
        }
        
        return filmes;
    }
    
    @Override
    public int contarTotal() {
        String sql = "SELECT COUNT(*) FROM filmes WHERE ativo = TRUE";
        
        try (Connection conn = FabricaDeConexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            if (rs.next()) {
                return rs.getInt(1);
            }
            
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao contar filmes", e);
        }
        
        return 0;
    }
    
    private Filme mapearFilme(ResultSet rs) throws SQLException {
        try {
            Filme filme = new Filme();
            filme.setId(rs.getInt("id"));
            filme.setTitulo(rs.getString("titulo"));
            filme.setDescricao(rs.getString("descricao"));
            filme.setDuracao(rs.getInt("duracao"));
            filme.setGenero(rs.getString("genero"));
            filme.setPosterUrl(rs.getString("poster_url"));
            
            Timestamp timestamp = rs.getTimestamp("data_cadastro");
            if (timestamp != null) {
                filme.setDataCadastro(timestamp.toLocalDateTime());
            }
            
            filme.setAtivo(rs.getBoolean("ativo"));
            
            System.out.println("    📝 Mapeado: ID=" + filme.getId() + 
                             ", Título='" + filme.getTitulo() + "'" +
                             ", Ativo=" + filme.isAtivo());
            
            return filme;
        } catch (SQLException e) {
            System.err.println("    💥 Erro no mapeamento: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }
}