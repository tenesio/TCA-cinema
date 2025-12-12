<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>CineMais - Filmes em Cartaz</title>
    <style>
        * { margin: 0; padding: 0; box-sizing: border-box; font-family: Arial, sans-serif; }
        body { background-color: #0f0f1e; color: #fff; }
        
        .navbar { display: flex; justify-content: space-between; align-items: center; padding: 20px 40px; background-color: #1a1a2e; }
        .logo { font-size: 28px; font-weight: bold; color: #e50914; }
        .nav-links { display: flex; gap: 30px; }
        .nav-links a { color: #ccc; text-decoration: none; font-size: 18px; transition: color 0.3s; }
        .nav-links a:hover { color: #e50914; }
        .user-info { display: flex; align-items: center; gap: 15px; }
        .btn { padding: 10px 20px; border-radius: 5px; border: none; cursor: pointer; font-weight: bold; }
        .btn-primary { background-color: #e50914; color: white; }
        .btn-secondary { background-color: transparent; color: #fff; border: 2px solid #e50914; }
        
        .container { padding: 40px; }
        .titulo { margin-bottom: 30px; font-size: 32px; color: #fff; }
        .filmes { display: grid; grid-template-columns: repeat(auto-fill, minmax(250px, 1fr)); gap: 30px; }
        .filme-card { background-color: #1a1a2e; border-radius: 10px; overflow: hidden; transition: transform 0.3s; }
        .filme-card:hover { transform: scale(1.03); }
        .filme-poster { width: 100%; height: 350px; object-fit: cover; }
        .filme-info { padding: 20px; }
        .filme-titulo { font-size: 20px; margin-bottom: 10px; color: #fff; }
        .filme-desc { color: #aaa; font-size: 14px; margin-bottom: 15px; }
        .filme-genero { display: inline-block; background-color: #e50914; color: white; padding: 5px 10px; border-radius: 20px; font-size: 12px; margin-right: 5px; }
        
        .alert { padding: 15px; border-radius: 5px; margin: 20px 0; }
        .alert-success { background-color: #155724; color: #d4edda; }
        .alert-error { background-color: #721c24; color: #f8d7da; }
    </style>
</head>
<body>
    <div class="navbar">
        <div class="logo">CineMais</div>
        <div class="nav-links">
            <a href="/">Home</a>
            <a href="/lista-filmes">🎬 Lista de Filmes</a>
            <#if usuarioNome??>
    <div style="text-align: center; margin: 20px 0;">
        <a href="/dashboard">
            <button class="btn btn-primary" style="padding: 15px 30px; font-size: 18px;">
                📊 Ir para o Dashboard
            </button>
        </a>
        <a href="/minhas-sessoes">
            <button class="btn btn-secondary" style="margin-left: 15px;">
                🎟️ Minhas Sessões
            </button>
        </a>
    </div>
</#if>
        </div>
        <div class="user-info">
            <#if usuarioNome??>
                <span>Olá, ${usuarioNome}!</span>
                <a href="/logout"><button class="btn btn-secondary">Sair</button></a>
            <#else>
                <a href="/login"><button class="btn btn-secondary">Login</button></a>
                <a href="/cadastro"><button class="btn btn-primary">Cadastre-se</button></a>
            </#if>
        </div>
    </div>
    
    <div class="container">
        <h1 class="titulo">🎬 Filmes em Cartaz</h1>
        
        <#if sucesso??>
            <div class="alert alert-success">${sucesso}</div>
        </#if>
        
        <#if erro??>
            <div class="alert alert-error">${erro}</div>
        </#if>
        
        <div class="filmes">
            <#list filmes as filme>
                <div class="filme-card">
                    <img src="${filme.posterUrl}" class="filme-poster" alt="${filme.titulo}">
                    <div class="filme-info">
                        <h3 class="filme-titulo">${filme.titulo}</h3>
                        <p class="filme-desc">${filme.descricao}</p>
                        <div>
                            <#list filme.genero?split(",") as genero>
                                <span class="filme-genero">${genero}</span>
                            </#list>
                        </div>
                        <p style="margin-top: 10px; color: #888;">⏱️ ${filme.duracao} min</p>
                        <#if usuarioNome??>
                            <button style="margin-top: 15px; width: 100%;" class="btn btn-primary">Reservar Sessão</button>
                        </#if>
                    </div>
                </div>
            </#list>
        </div>
    </div>
</body>
</html>