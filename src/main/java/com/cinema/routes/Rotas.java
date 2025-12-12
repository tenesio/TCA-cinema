package com.cinema.routes;

import com.cinema.controllers.AuthController;
import com.cinema.controllers.FilmeController;
import com.cinema.controllers.SessaoController;
import io.javalin.Javalin;

public class Rotas {
    public static void criarRotas(Javalin app) {
        app.get("/", FilmeController::listarFilmes);
        app.get("/login", AuthController::mostrarLogin);
        app.post("/login", AuthController::processarLogin);
        app.get("/cadastro", AuthController::mostrarCadastro);
        app.post("/cadastro", AuthController::processarCadastro);

        app.get("/dashboard", FilmeController::mostrarDashboard);
        app.get("/logout", AuthController::logout);
        
        app.get("/cadastrar-filme", FilmeController::mostrarCadastroFilme);
        app.post("/cadastrar-filme", FilmeController::cadastrarFilme);
        app.get("/editar-filme/{id}", FilmeController::mostrarEditarFilme);
        app.post("/editar-filme/{id}", FilmeController::atualizarFilme);
        app.get("/remover-filme/{id}", FilmeController::removerFilme);
        app.get("/lista-filmes", FilmeController::listarFilmesAdmin);
        
        app.post("/reservar-sessao", FilmeController::reservarSessao);
        app.get("/minhas-sessoes", FilmeController::listarMinhasSessoes);
        app.get("/cancelar-reserva/{id}", SessaoController::cancelarReserva);
        
        app.get("/admin/sessoes", SessaoController::listarTodasSessoes);
        
        app.before("/dashboard", ctx -> {
            if (ctx.sessionAttribute("usuarioLogado") == null) {
                ctx.redirect("/login");
            }
        });
        
        app.before("/cadastrar-filme", ctx -> {
            if (ctx.sessionAttribute("usuarioLogado") == null) {
                ctx.redirect("/login");
            }
        });
    }
}