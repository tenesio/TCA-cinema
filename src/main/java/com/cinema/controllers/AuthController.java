package com.cinema.controllers;

import com.cinema.dao.UsuarioDAO;
import com.cinema.dao.UsuarioDAOImpl;
import com.cinema.models.Usuario;
import io.javalin.http.Context;
import java.util.HashMap;
import java.util.Map;

public class AuthController {
    private static UsuarioDAO usuarioDAO = new UsuarioDAOImpl();
    
    public static void mostrarLogin(Context ctx) {
        ctx.render("templates/login.ftl");
    }
    
    public static void processarLogin(Context ctx) {
        String email = ctx.formParam("email");
        String senha = ctx.formParam("senha");
        
        Map<String, Object> model = new HashMap<>();
        
        if (usuarioDAO.autenticar(email, senha)) {
            Usuario usuario = usuarioDAO.buscarPorEmail(email).orElse(null);
            
            if (usuario != null) {
                ctx.sessionAttribute("usuarioLogado", usuario);
                ctx.sessionAttribute("usuarioNome", usuario.getNome());
                ctx.sessionAttribute("usuarioTipo", usuario.getTipo());
                ctx.sessionAttribute("usuarioId", usuario.getId());
                
                ctx.redirect("/dashboard");
                return;
            }
        }
        
        model.put("erro", "Email ou senha incorretos!");
        ctx.render("templates/login.ftl", model);
    }
    
    public static void mostrarCadastro(Context ctx) {
        ctx.render("templates/cadastro.ftl");
    }
    
    public static void processarCadastro(Context ctx) {
        String nome = ctx.formParam("nome");
        String email = ctx.formParam("email");
        String senha = ctx.formParam("senha");
        String confirmarSenha = ctx.formParam("confirmarSenha");
        
        Map<String, Object> model = new HashMap<>();
        
        if (!senha.equals(confirmarSenha)) {
            model.put("erro", "As senhas não coincidem!");
            ctx.render("templates/cadastro.ftl", model);
            return;
        }
        
        if (usuarioDAO.emailExiste(email)) {
            model.put("erro", "Este email já está cadastrado!");
            ctx.render("templates/cadastro.ftl", model);
            return;
        }
        
        Usuario novoUsuario = new Usuario(nome, email, senha, "usuario");
        usuarioDAO.salvar(novoUsuario);
        
        ctx.sessionAttribute("usuarioLogado", novoUsuario);
        ctx.sessionAttribute("usuarioNome", novoUsuario.getNome());
        ctx.sessionAttribute("usuarioTipo", novoUsuario.getTipo());
        ctx.sessionAttribute("usuarioId", novoUsuario.getId());
        
        ctx.redirect("/dashboard");
    }
    
    public static void logout(Context ctx) {
        ctx.req().getSession().invalidate();
        ctx.redirect("/");
    }
}