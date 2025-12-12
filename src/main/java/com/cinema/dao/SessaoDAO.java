package com.cinema.dao;

import com.cinema.models.Sessao;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface SessaoDAO {
    void salvar(Sessao sessao);
    Optional<Sessao> buscarPorId(int id);
    List<Sessao> listarTodas();
    List<Sessao> listarPorUsuario(int usuarioId);
    List<Sessao> listarPorFilme(int filmeId);
    void atualizar(Sessao sessao);
    void deletar(int id);
    
    List<Sessao> buscarPorData(LocalDateTime data);
    int contarSessoesPorUsuario(int usuarioId);
    List<Sessao> listarComDetalhes();
}