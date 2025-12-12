package com.cinema.controllers;

import com.cinema.dao.SessaoDAO;
import com.cinema.dao.SessaoDAOImpl;
import com.cinema.models.Usuario;
import io.javalin.http.Context;
import java.util.HashMap;
import java.util.Map;

public class SessaoController {
    private static SessaoDAO sessaoDAO = new SessaoDAOImpl();
    
    public static void listarTodasSessoes(Context ctx) {
        Usuario usuario = ctx.sessionAttribute("usuarioLogado");
        
        if (usuario == null || !"admin".equals(usuario.getTipo())) {
            ctx.redirect("/login");
            return;
        }
        
        Map<String, Object> model = new HashMap<>();
        model.put("sessoes", sessaoDAO.listarComDetalhes());
        model.put("usuarioNome", usuario.getNome());
        model.put("usuarioTipo", usuario.getTipo());
        ctx.render("templates/todas-sessoes.ftl", model);
    }
    
    public static void cancelarReserva(Context ctx) {
        Usuario usuario = ctx.sessionAttribute("usuarioLogado");
        
        if (usuario == null) {
            ctx.redirect("/login");
            return;
        }
        
        int sessaoId = Integer.parseInt(ctx.pathParam("id"));
        
        var sessao = sessaoDAO.buscarPorId(sessaoId).orElse(null);
        
        if (sessao != null && 
            (sessao.getUsuarioId() == usuario.getId() || "admin".equals(usuario.getTipo()))) {
            sessaoDAO.deletar(sessaoId);
        }
        
        if ("admin".equals(usuario.getTipo())) {
            ctx.redirect("/admin/sessoes");
        } else {
            ctx.redirect("/minhas-sessoes");
        }
    }
}