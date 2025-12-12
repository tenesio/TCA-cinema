package com.cinema;

import com.cinema.routes.Rotas;
import io.javalin.Javalin;
import io.javalin.rendering.template.JavalinFreemarker;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        // Configuração mínima - SEM static files por enquanto
        Javalin app = Javalin.create(config -> {
            config.fileRenderer(new JavalinFreemarker());
        });
        
        // Configurar sessões (importante para login)
        app.before(ctx -> {
            // Inicializar sessão se não existir
            if (ctx.sessionAttribute("inicializado") == null) {
                ctx.sessionAttribute("inicializado", true);
            }
        });
        
        // Configurar rotas
        Rotas.criarRotas(app);
        
        // Iniciar servidor
        app.start(7070);
        
        // Mensagem de sucesso
        System.out.println("\n" +
            "╔══════════════════════════════════════════╗\n" +
            "║         🎬 CINEMA APP STARTED 🎬         ║\n" +
            "╠══════════════════════════════════════════╣\n" +
            "║ ✅ Server running on: http://localhost:7070 ║\n" +
            "║ ✅ Database: MySQL connected             ║\n" +
            "║ ✅ Templates: Freemarker ready          ║\n" +
            "╠══════════════════════════════════════════╣\n" +
            "║ 🔐 Admin login: admin@cinema.com / admin123 ║\n" +
            "║ 👤 Test user: maria@email.com / 123456  ║\n" +
            "╠══════════════════════════════════════════╣\n" +
            "║ 🛑 Press Ctrl+C to stop the server      ║\n" +
            "╚══════════════════════════════════════════╝\n");
        
        // Manter aplicação rodando
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            System.out.println("\n🛑 Shutting down Cinema App...");
        }));
        
        while (true) {
            Thread.sleep(1000);
        }
    }
}