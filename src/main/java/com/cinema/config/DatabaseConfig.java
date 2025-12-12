package com.cinema.config;

import java.io.InputStream;
import java.util.Properties;

public class DatabaseConfig {
    private static Properties props = new Properties();
    
    static {
        try {
            InputStream input = DatabaseConfig.class.getClassLoader()
                .getResourceAsStream("database.properties");
            props.load(input);
        } catch (Exception e) {
            throw new RuntimeException("Erro ao carregar configurações do banco", e);
        }
    }
    
    public static String getUrl() {
        return props.getProperty("db.url");
    }
    
    public static String getUsername() {
        return props.getProperty("db.username");
    }
    
    public static String getPassword() {
        return props.getProperty("db.password");
    }
    
    public static String getDriver() {
        return props.getProperty("db.driver");
    }
}