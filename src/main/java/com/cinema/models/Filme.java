package com.cinema.models;

import java.time.LocalDateTime;

public class Filme {
    private int id;
    private String titulo;
    private String descricao;
    private int duracao;
    private String genero;
    private String posterUrl;
    private LocalDateTime dataCadastro;
    private boolean ativo;
    
    public Filme() {}
    
    public Filme(String titulo, String descricao, int duracao, String genero, String posterUrl) {
        this.titulo = titulo;
        this.descricao = descricao;
        this.duracao = duracao;
        this.genero = genero;
        this.posterUrl = posterUrl;
        this.ativo = true;
    }
    
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    
    public int getDuracao() { return duracao; }
    public void setDuracao(int duracao) { this.duracao = duracao; }
    
    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }
    
    public String getPosterUrl() { return posterUrl; }
    public void setPosterUrl(String posterUrl) { this.posterUrl = posterUrl; }
    
    public LocalDateTime getDataCadastro() { return dataCadastro; }
    public void setDataCadastro(LocalDateTime dataCadastro) { this.dataCadastro = dataCadastro; }
    
    public boolean isAtivo() { return ativo; }
    public void setAtivo(boolean ativo) { this.ativo = ativo; }
}