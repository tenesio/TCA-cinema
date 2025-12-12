package com.cinema.database;

import com.cinema.config.DatabaseConfig;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class FabricaDeConexao {
    
    private FabricaDeConexao() {}
    
    public static Connection getConexao() {
        try {
            System.out.println("🔌 Criando NOVA conexão MySQL...");
            
            Class.forName(DatabaseConfig.getDriver());
            
            Connection conexao = DriverManager.getConnection(
                DatabaseConfig.getUrl() + "?useSSL=false&serverTimezone=UTC",
                DatabaseConfig.getUsername(),
                DatabaseConfig.getPassword()
            );
            
            conexao.setAutoCommit(true);
            
            System.out.println("✅ Nova conexão MySQL criada com sucesso!");
            return conexao;
            
        } catch (ClassNotFoundException e) {
            System.err.println("❌ Driver MySQL não encontrado!");
            e.printStackTrace();
            throw new RuntimeException("Driver MySQL não encontrado", e);
        } catch (SQLException e) {
            System.err.println("❌ ERRO ao conectar ao MySQL:");
            System.err.println("   URL: " + DatabaseConfig.getUrl());
            System.err.println("   User: " + DatabaseConfig.getUsername());
            e.printStackTrace();
            throw new RuntimeException("Erro ao conectar ao banco de dados", e);
        }
    }
    
    public static void fecharRecursos(AutoCloseable... recursos) {
        for (AutoCloseable recurso : recursos) {
            if (recurso != null) {
                try {
                    recurso.close();
                } catch (Exception e) {
                    System.err.println("⚠️ Erro ao fechar recurso: " + e.getMessage());
                }
            }
        }
    }
}