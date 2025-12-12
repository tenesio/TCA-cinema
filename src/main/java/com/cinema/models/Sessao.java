package com.cinema.models;

import java.time.LocalDateTime;

public class Sessao {
    private int id;
    private int usuarioId;
    private int filmeId;
    private LocalDateTime dataSessao;
    private String sala;
    private LocalDateTime createdAt;
    private Usuario usuario;
    private Filme filme;
    
    public Sessao() {}
    
    public Sessao(int usuarioId, int filmeId, LocalDateTime dataSessao, String sala) {
        this.usuarioId = usuarioId;
        this.filmeId = filmeId;
        this.dataSessao = dataSessao;
        this.sala = sala;
    }
    
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public int getUsuarioId() { return usuarioId; }
    public void setUsuarioId(int usuarioId) { this.usuarioId = usuarioId; }
    
    public int getFilmeId() { return filmeId; }
    public void setFilmeId(int filmeId) { this.filmeId = filmeId; }
    
    public LocalDateTime getDataSessao() { return dataSessao; }
    public void setDataSessao(LocalDateTime dataSessao) { this.dataSessao = dataSessao; }
    
    public String getSala() { return sala; }
    public void setSala(String sala) { this.sala = sala; }
    
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    
    public Usuario getUsuario() { return usuario; }
    public void setUsuario(Usuario usuario) { this.usuario = usuario; }
    
    public Filme getFilme() { return filme; }
    public void setFilme(Filme filme) { this.filme = filme; }
}