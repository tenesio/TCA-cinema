<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Minhas Sessões - CineMais</title>
    <style>
        * { margin: 0; padding: 0; box-sizing: border-box; font-family: Arial, sans-serif; }
        body { background-color: #0f0f1e; color: #fff; }
        
        .navbar { display: flex; justify-content: space-between; align-items: center; padding: 20px 40px; background-color: #1a1a2e; }
        .logo { font-size: 28px; font-weight: bold; color: #e50914; }
        .nav-links { display: flex; gap: 30px; }
        .nav-links a { color: #ccc; text-decoration: none; font-size: 18px; transition: color 0.3s; }
        .nav-links a:hover { color: #e50914; }
        .btn { padding: 10px 20px; border-radius: 5px; border: none; cursor: pointer; font-weight: bold; }
        .btn-primary { background-color: #e50914; color: white; }
        
        .container { padding: 40px; }
        .header { display: flex; justify-content: space-between; align-items: center; margin-bottom: 30px; }
        .titulo { font-size: 32px; }
        
        table { width: 100%; border-collapse: collapse; background-color: #1a1a2e; border-radius: 10px; overflow: hidden; }
        th { background-color: #e50914; padding: 15px; text-align: left; }
        td { padding: 15px; border-bottom: 1px solid #333; }
        tr:hover { background-color: #252540; }
        .empty-state { text-align: center; padding: 40px; color: #aaa; }
        .success-message { background-color: #155724; color: #d4edda; padding: 15px; border-radius: 5px; margin-bottom: 20px; }
    </style>
</head>
<body>
    <div class="navbar">
        <div class="logo">CineMais</div>
        <div class="nav-links">
            <a href="/">Home</a>
            <a href="/dashboard">Dashboard</a>
            <a href="/minhas-sessoes" class="active">Minhas Sessões</a>
            <#if usuario?? && usuario.tipo == "admin">
                <a href="/cadastrar-filme">Cadastrar Filme</a>
            </#if>
        </div>
        <div>
            <span style="margin-right: 20px;">Olá, ${usuario.nome}!</span>
            <a href="/logout"><button class="btn btn-primary">Sair</button></a>
        </div>
    </div>
    
    <div class="container">
        <div class="header">
            <h1 class="titulo">🎟️ Minhas Sessões Reservadas</h1>
            <a href="/"><button class="btn btn-primary">Reservar Nova Sessão</button></a>
        </div>
        
        <#if sucesso??>
            <div class="success-message">
                ✅ ${sucesso}
            </div>
        </#if>
        
        <#if sessoes?? && sessoes?size gt 0>
            <table>
                <thead>
                    <tr>
                        <th>Filme</th>
                        <th>Data e Hora</th>
                        <th>Sala</th>
                        <th>Data da Reserva</th>
                        <th>Ações</th>
                    </tr>
                </thead>
                <tbody>
                    <#list sessoes as sessao>
                        <tr>
                            <td>
                                <#if sessao.filme??>
                                    <strong>${sessao.filme.titulo!}</strong><br>
                                    <small style="color: #aaa;">${sessao.filme.genero!}</small>
                                <#else>
                                    Filme #${sessao.filmeId}
                                </#if>
                            </td>
                            <td>${sessao.dataSessao!''}</td>
                            <td>${sessao.sala}</td>
                            <td>${sessao.createdAt!''}</td>
                            <td>
                                <a href="/cancelar-reserva/${sessao.id}" 
                                   style="color: #ff4444; text-decoration: none;"
                                   onclick="return confirm('Tem certeza que deseja cancelar esta reserva?')">
                                    Cancelar
                                </a>
                            </td>
                        </tr>
                    </#list>
                </tbody>
            </table>
        <#else>
            <div class="empty-state">
                <h2>😕 Nenhuma sessão reservada</h2>
                <p>Você ainda não reservou nenhuma sessão de cinema.</p>
                <a href="/"><button class="btn btn-primary" style="margin-top: 20px;">Ver Filmes em Cartaz</button></a>
            </div>
        </#if>
        
        <div style="margin-top: 40px; text-align: center;">
            <a href="/dashboard"><button class="btn btn-primary">Voltar ao Dashboard</button></a>
        </div>
    </div>
</body>
</html>