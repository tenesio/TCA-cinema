package com.cinema.dao;

import com.cinema.models.Usuario;
import java.util.List;
import java.util.Optional;

public interface UsuarioDAO {
    void salvar(Usuario usuario);
    Optional<Usuario> buscarPorId(int id);
    Optional<Usuario> buscarPorEmail(String email);
    List<Usuario> listarTodos();
    void atualizar(Usuario usuario);
    void deletar(int id);
    void softDelete(int id);
    
    boolean autenticar(String email, String senha);
    boolean emailExiste(String email);
}