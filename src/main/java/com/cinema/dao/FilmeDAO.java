package com.cinema.dao;

import com.cinema.models.Filme;
import java.util.List;
import java.util.Optional;

public interface FilmeDAO {
    void salvar(Filme filme);
    Optional<Filme> buscarPorId(int id);
    List<Filme> listarTodos();
    List<Filme> listarAtivos();
    void atualizar(Filme filme);
    void deletar(int id);
    void softDelete(int id);
    
    List<Filme> buscarPorGenero(String genero);
    List<Filme> buscarPorTitulo(String titulo);
    int contarTotal();
}