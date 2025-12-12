package com.cinema.controllers;

import com.cinema.dao.FilmeDAO;
import com.cinema.dao.FilmeDAOImpl;
import com.cinema.dao.SessaoDAO;
import com.cinema.dao.SessaoDAOImpl;
import com.cinema.models.Filme;
import com.cinema.models.Sessao;
import com.cinema.models.Usuario;
import io.javalin.http.Context;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class FilmeController {
    private static FilmeDAO filmeDAO = new FilmeDAOImpl();
    private static SessaoDAO sessaoDAO = new SessaoDAOImpl();
    
    public static void listarFilmes(Context ctx) {
        Map<String, Object> model = new HashMap<>();
        model.put("filmes", filmeDAO.listarAtivos());
        model.put("usuarioNome", ctx.sessionAttribute("usuarioNome"));
        model.put("usuarioTipo", ctx.sessionAttribute("usuarioTipo"));
        model.put("usuarioId", ctx.sessionAttribute("usuarioId"));
        ctx.render("templates/index.ftl", model);
    }
    
    public static void mostrarDashboard(Context ctx) {
        Usuario usuario = ctx.sessionAttribute("usuarioLogado");
        
        if (usuario == null) {
            ctx.redirect("/login");
            return;
        }
        
        Map<String, Object> model = new HashMap<>();
        
        model.put("usuario", usuario);
        model.put("usuarioNome", usuario.getNome());
        model.put("usuarioTipo", usuario.getTipo());
        
        model.put("filmes", filmeDAO.listarAtivos());
        model.put("sessoes", sessaoDAO.listarPorUsuario(usuario.getId()));
        
        Object mensagemSucesso = ctx.sessionAttribute("sucesso");
        if (mensagemSucesso != null) {
            model.put("sucesso", mensagemSucesso);
            ctx.sessionAttribute("sucesso", null);
        }
        
        Object mensagemErro = ctx.sessionAttribute("erro");
        if (mensagemErro != null) {
            model.put("erro", mensagemErro);
            ctx.sessionAttribute("erro", null);
        }
        
        ctx.render("templates/dashboard.ftl", model);
    }
    
    public static void mostrarCadastroFilme(Context ctx) {
        Usuario usuario = ctx.sessionAttribute("usuarioLogado");
        
        if (usuario == null || !"admin".equals(usuario.getTipo())) {
            ctx.redirect("/login");
            return;
        }
        
        Map<String, Object> model = new HashMap<>();
        model.put("usuarioNome", usuario.getNome());
        model.put("usuarioTipo", usuario.getTipo());
        ctx.render("templates/cadastrar-filme.ftl", model);
    }
    
    public static void cadastrarFilme(Context ctx) {
        System.out.println("\n🎬🎬🎬 INÍCIO CADASTRO FILME 🎬🎬🎬");
        
        Usuario usuario = ctx.sessionAttribute("usuarioLogado");
        
        if (usuario == null) {
            System.out.println("❌ Usuário não logado");
            ctx.redirect("/login");
            return;
        }
        
        if (!"admin".equals(usuario.getTipo())) {
            System.out.println("❌ Usuário não é admin");
            ctx.redirect("/login");
            return;
        }
        
        System.out.println("✅ Usuário admin: " + usuario.getNome());
        
        String titulo = ctx.formParam("titulo");
        String descricao = ctx.formParam("descricao");
        String duracaoStr = ctx.formParam("duracao");
        String genero = ctx.formParam("genero");
        String posterUrl = ctx.formParam("posterUrl");
        
        System.out.println("📝 Parâmetros recebidos:");
        System.out.println("  Título: " + titulo);
        System.out.println("  Descrição: " + descricao);
        System.out.println("  Duração: " + duracaoStr);
        System.out.println("  Gênero: " + genero);
        System.out.println("  Poster URL: " + posterUrl);
        
        Map<String, Object> model = new HashMap<>();
        model.put("usuarioNome", usuario.getNome());
        model.put("usuarioTipo", usuario.getTipo());
        
        model.put("tituloPreenchido", titulo);
        model.put("descricaoPreenchida", descricao);
        model.put("duracaoPreenchida", duracaoStr);
        model.put("generoPreenchido", genero);
        model.put("posterUrlPreenchida", posterUrl);
        
        try {
            if (titulo == null || titulo.trim().isEmpty()) {
                model.put("erro", "Título é obrigatório!");
                ctx.render("templates/cadastrar-filme.ftl", model);
                return;
            }
            
            int duracao = 0;
            try {
                duracao = Integer.parseInt(duracaoStr);
                if (duracao < 1 || duracao > 300) {
                    model.put("erro", "Duração deve ser entre 1 e 300 minutos!");
                    ctx.render("templates/cadastrar-filme.ftl", model);
                    return;
                }
            } catch (NumberFormatException e) {
                model.put("erro", "Duração inválida. Use apenas números.");
                ctx.render("templates/cadastrar-filme.ftl", model);
                return;
            }
            
            if (posterUrl == null || posterUrl.trim().isEmpty()) {
                posterUrl = "https://via.placeholder.com/300x450";
            }
            
            System.out.println("🎬 Criando filme: " + titulo);
            Filme novoFilme = new Filme(titulo, descricao, duracao, genero, posterUrl);
            
            System.out.println("💾 Salvando no banco...");
            filmeDAO.salvar(novoFilme);
            System.out.println("✅ Filme salvo! ID: " + novoFilme.getId());
            
            ctx.sessionAttribute("sucesso", "🎬 Filme '" + titulo + "' cadastrado com sucesso!");
            System.out.println("🔄 Redirecionando para dashboard");
            ctx.redirect("/dashboard");
            
        } catch (Exception e) {
            System.err.println("💥 ERRO ao cadastrar filme:");
            e.printStackTrace();
            
            model.put("erro", "Erro interno: " + e.getMessage());
            ctx.render("templates/cadastrar-filme.ftl", model);
        }
    }
    
    public static void mostrarEditarFilme(Context ctx) {
        Usuario usuario = ctx.sessionAttribute("usuarioLogado");
        
        if (usuario == null || !"admin".equals(usuario.getTipo())) {
            ctx.redirect("/login");
            return;
        }
        
        int id = Integer.parseInt(ctx.pathParam("id"));
        Filme filme = filmeDAO.buscarPorId(id).orElse(null);
        
        if (filme == null) {
            ctx.redirect("/");
            return;
        }
        
        Map<String, Object> model = new HashMap<>();
        model.put("filme", filme);
        model.put("usuarioNome", usuario.getNome());
        model.put("usuarioTipo", usuario.getTipo());
        ctx.render("templates/editar-filme.ftl", model);
    }
    
    public static void atualizarFilme(Context ctx) {
        Usuario usuario = ctx.sessionAttribute("usuarioLogado");
        
        if (usuario == null || !"admin".equals(usuario.getTipo())) {
            ctx.redirect("/login");
            return;
        }
        
        try {
            int id = Integer.parseInt(ctx.pathParam("id"));
            String titulo = ctx.formParam("titulo");
            String descricao = ctx.formParam("descricao");
            int duracao = Integer.parseInt(ctx.formParam("duracao"));
            String genero = ctx.formParam("genero");
            String posterUrl = ctx.formParam("posterUrl");
            
            Filme filme = filmeDAO.buscarPorId(id).orElse(null);
            if (filme != null) {
                filme.setTitulo(titulo);
                filme.setDescricao(descricao);
                filme.setDuracao(duracao);
                filme.setGenero(genero);
                filme.setPosterUrl(posterUrl);
                filmeDAO.atualizar(filme);
                
                ctx.sessionAttribute("sucesso", "✅ Filme atualizado com sucesso!");
            } else {
                ctx.sessionAttribute("erro", "❌ Filme não encontrado!");
            }
            
            ctx.redirect("/lista-filmes");
            
        } catch (Exception e) {
            ctx.sessionAttribute("erro", "❌ Erro ao atualizar filme: " + e.getMessage());
            ctx.redirect("/lista-filmes");
        }
    }
    
    public static void removerFilme(Context ctx) {
        Usuario usuario = ctx.sessionAttribute("usuarioLogado");
        
        if (usuario == null || !"admin".equals(usuario.getTipo())) {
            ctx.redirect("/login");
            return;
        }
        
        try {
            int id = Integer.parseInt(ctx.pathParam("id"));
            filmeDAO.softDelete(id);
            
            ctx.sessionAttribute("sucesso", "✅ Filme excluído com sucesso!");
            ctx.redirect("/lista-filmes");
            
        } catch (Exception e) {
            ctx.sessionAttribute("erro", "❌ Erro ao excluir filme: " + e.getMessage());
            ctx.redirect("/lista-filmes");
        }
    }
    public static void listarFilmesAdmin(Context ctx) {
    System.out.println("🎬🎬🎬 listarFilmesAdmin INICIADO 🎬🎬🎬");
    
    Usuario usuario = ctx.sessionAttribute("usuarioLogado");
    
    if (usuario == null) {
        System.out.println("❌ Usuário não logado");
        ctx.redirect("/login");
        return;
    }
    
    System.out.println("👤 Usuário logado: " + usuario.getNome() + " (" + usuario.getTipo() + ")");
    
    if (!"admin".equals(usuario.getTipo())) {
        System.out.println("❌ Acesso negado - não é admin");
        ctx.sessionAttribute("erro", "Acesso restrito a administradores");
        ctx.redirect("/dashboard");
        return;
    }
    
    try {
        Map<String, Object> model = new HashMap<>();
        
        model.put("usuarioNome", usuario.getNome());
        model.put("usuarioTipo", usuario.getTipo());
        System.out.println("✅ Modelo: usuarioNome = " + usuario.getNome());
        
        System.out.println("📋 Buscando filmes no banco...");
        List<Filme> filmesBrutos = filmeDAO.listarTodos();
        
        List<Filme> filmes = filmesBrutos.stream()
            .filter(f -> f != null && f.getTitulo() != null)
            .collect(Collectors.toList());
        
        System.out.println("✅ Total bruto: " + filmesBrutos.size() + 
                         ", Após filtro: " + filmes.size());
        
        if (filmes.isEmpty()) {
            System.out.println("ℹ️ Lista de filmes vazia após filtro");
        } else {
            for (int i = 0; i < filmes.size(); i++) {
                Filme f = filmes.get(i);
                System.out.println("  [" + i + "] ID: " + f.getId() + 
                                 ", Título: '" + f.getTitulo() + "'" +
                                 ", Ativo: " + f.isAtivo() +
                                 ", Gênero: " + f.getGenero());
            }
        }
        
        model.put("filmes", filmes);
        System.out.println("✅ Modelo: filmes adicionado (" + filmes.size() + " itens)");
        
        Object mensagemSucesso = ctx.sessionAttribute("sucesso");
        if (mensagemSucesso != null) {
            model.put("sucesso", mensagemSucesso);
            ctx.sessionAttribute("sucesso", null);
            System.out.println("📩 Mensagem de sucesso: " + mensagemSucesso);
        }
        
        Object mensagemErro = ctx.sessionAttribute("erro");
        if (mensagemErro != null) {
            model.put("erro", mensagemErro);
            ctx.sessionAttribute("erro", null);
            System.out.println("📩 Mensagem de erro: " + mensagemErro);
        }
        
        System.out.println("\n📦 MODELO COMPLETO:");
        for (Map.Entry<String, Object> entry : model.entrySet()) {
            if (entry.getKey().equals("filmes")) {
                System.out.println("  filmes: List com " + ((List<?>)entry.getValue()).size() + " elementos");
            } else {
                System.out.println("  " + entry.getKey() + ": " + entry.getValue());
            }
        }
        
        System.out.println("\n🎬 Renderizando template lista-filmes.ftl");
        ctx.render("templates/lista-filmes.ftl", model);
        
    } catch (Exception e) {
        System.err.println("\n💥💥💥 ERRO CRÍTICO em listarFilmesAdmin:");
        e.printStackTrace();
        ctx.sessionAttribute("erro", "Erro interno: " + e.getMessage());
        ctx.redirect("/dashboard");
    }
}
    
    public static void reservarSessao(Context ctx) {
        Usuario usuario = ctx.sessionAttribute("usuarioLogado");
        
        if (usuario == null) {
            ctx.redirect("/login");
            return;
        }
        
        try {
            int filmeId = Integer.parseInt(ctx.formParam("filmeId"));
            String dataSessaoStr = ctx.formParam("dataSessao");
            String sala = ctx.formParam("sala");
            
            LocalDateTime dataSessao = LocalDateTime.parse(dataSessaoStr.replace(" ", "T"));
            
            Sessao sessao = new Sessao(usuario.getId(), filmeId, dataSessao, sala);
            sessaoDAO.salvar(sessao);
            
            ctx.sessionAttribute("sucesso", "✅ Sessão reservada com sucesso!");
            ctx.redirect("/dashboard");
            
        } catch (Exception e) {
            System.err.println("Erro ao reservar: " + e.getMessage());
            ctx.sessionAttribute("erro", "❌ Erro: " + e.getMessage());
            ctx.redirect("/dashboard");
        }
    }
    
    public static void listarMinhasSessoes(Context ctx) {
        Usuario usuario = ctx.sessionAttribute("usuarioLogado");
        
        if (usuario == null) {
            ctx.redirect("/login");
            return;
        }
        
        Map<String, Object> model = new HashMap<>();
        model.put("sessoes", sessaoDAO.listarPorUsuario(usuario.getId()));
        model.put("usuario", usuario);
        model.put("usuarioNome", usuario.getNome());
        model.put("usuarioTipo", usuario.getTipo());
        
        ctx.render("templates/minhas-sessoes.ftl", model);
    }
}