<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <title>Dashboard - Cinema</title>
    <style>
        body 
        { 
            font-family: Arial; 
            background: #0f0f1e; 
            color: white; 
            margin: 0; 
            }
        .navbar 
        { 
            background: #1a1a2e; 
            padding: 20px; 
            display: flex; 
            justify-content: space-between; 
        }
        .container 
        { 
            padding: 30px; 
            max-width: 1200px; 
            margin: auto; 
        }
        .card 
        { 
            background: #252540; 
            padding: 25px; 
            border-radius: 10px; 
            margin-bottom: 25px; 
        }
        .btn 
        { 
            background: #e50914; 
            color: white; 
            padding: 12px 25px; 
            border: none; 
            border-radius: 6px; 
            cursor: pointer; 
        }
        .success 
        { 
            background: #155724; 
            color: #d4edda; 
            padding: 15px; 
            border-radius: 6px; 
            margin-bottom: 20px; 
        }
        .error 
        { 
            background: #721c24; 
            color: #f8d7da; 
            padding: 15px; 
            border-radius: 6px; 
            margin-bottom: 20px; 
        }
        .film-grid 
        { 
            display: grid; 
            grid-template-columns: repeat(auto-fill, minmax(250px, 1fr)); 
            gap: 20px; 
        }
        .film-card 
        { 
            background: #2a2a3e; 
            padding: 20px; 
            border-radius: 8px; 
        }
    </style>
</head>
<body>
    <div class="navbar">
        <div style="font-size: 24px; color: #e50914; font-weight: bold;">🎬 CineMais</div>
        <div>
            <a href="/" style="color: white; margin-right: 20px;">🏠 Home</a>
            <a href="/dashboard" style="color: #e50914; margin-right: 20px; font-weight: bold;">📊 Dashboard</a>
            <a href="/minhas-sessoes" style="color: white; margin-right: 20px;">🎟️ Minhas Sessões</a>
            <a href="/logout" style="color: white;">🚪 Sair</a>
        </div>
    </div>

    <div class="container">
        <#if sucesso??>
            <div class="success">✅ ${sucesso}</div>
        </#if>
        
        <#if erro??>
            <div class="error">❌ ${erro}</div>
        </#if>

        <div class="card">
            <h1 style="color: #e50914; margin-top: 0;">
                <#if usuario??>
                    👋 Bem-vindo(a), ${usuario.nome}!
                <#else>
                    👋 Bem-vindo ao Dashboard!
                </#if>
            </h1>
            
            <#if usuario??>
                <p><strong>Email:</strong> ${usuario.email}</p>
                <p><strong>Tipo de conta:</strong> 
                    <span style="color: #e50914;">
                        <#if usuario.tipo == "admin">👑 Administrador<#else>👤 Usuário</#if>
                    </span>
                </p>
            </#if>
        </div>

        <div class="card">
            <h2>📊 Estatísticas</h2>
            <div style="display: grid; grid-template-columns: repeat(auto-fit, minmax(200px, 1fr)); gap: 20px;">
                <div>
                    <h3 style="color: #e50914; font-size: 36px; margin: 0;">${filmes?size}</h3>
                    <p>🎬 Filmes</p>
                </div>
                <div>
                    <h3 style="color: #e50914; font-size: 36px; margin: 0;">${sessoes?size}</h3>
                    <p>🎟️ Sessões</p>
                </div>
                <div>
                    <h3 style="color: #e50914; font-size: 36px; margin: 0;">
                        <#if usuario?? && usuario.tipo == "admin">👑<#else>👤</#if>
                    </h3>
                    <p>Tipo de Conta</p>
                </div>
            </div>
        </div>

        <div class="card">
            <h2>🎬 Filmes em Cartaz</h2>
            <#if filmes?? && filmes?size gt 0>
                <div class="film-grid">
                    <#list filmes as filme>
                        <div class="film-card">
                            <h3 style="margin-top: 0;">${filme.titulo}</h3>
                            <p><strong>Gênero:</strong> ${filme.genero!}</p>
                            <p><strong>Duração:</strong> ${filme.duracao!0} min</p>
                            <form action="/reservar-sessao" method="POST" style="margin-top: 15px;">
                                <input type="hidden" name="filmeId" value="${filme.id}">
                                <input type="hidden" name="dataSessao" value="2024-12-15 19:30">
                                <input type="hidden" name="sala" value="Sala 1">
                                <button type="submit" class="btn">🎟️ Reservar</button>
                            </form>
                        </div>
                    </#list>
                </div>
            <#else>
                <p>Nenhum filme disponível.</p>
            </#if>
        </div>

        <div class="card">
            <h2>🕒 Suas Sessões</h2>
            <#if sessoes?? && sessoes?size gt 0>
                <table style="width: 100%; border-collapse: collapse;">
                    <thead>
                        <tr style="background: #e50914;">
                            <th style="padding: 12px;">Filme</th>
                            <th style="padding: 12px;">Data</th>
                            <th style="padding: 12px;">Sala</th>
                            <th style="padding: 12px;">Ações</th>
                        </tr>
                    </thead>
                    <tbody>
                        <#list sessoes as sessao>
                            <tr style="border-bottom: 1px solid #444;">
                                <td style="padding: 12px;">
                                    <#if sessao.filme??>${sessao.filme.titulo!}<#else>Filme #${sessao.filmeId}</#if>
                                </td>
                                <td style="padding: 12px;">${sessao.dataSessao}</td>
                                <td style="padding: 12px;">${sessao.sala}</td>
                                <td style="padding: 12px;">
                                    <a href="/cancelar-reserva/${sessao.id}" 
                                       style="color: #ff4444;"
                                       onclick="return confirm('Cancelar reserva?')">
                                        ❌ Cancelar
                                    </a>
                                </td>
                            </tr>
                        </#list>
                    </tbody>
                </table>
            <#else>
                <p>Você não tem sessões reservadas.</p>
                <a href="/"><button class="btn">🎬 Ver Filmes</button></a>
            </#if>
        </div>

        <div style="text-align: center; margin-top: 40px;">
            <a href="/minhas-sessoes"><button class="btn" style="margin-right: 15px;">📋 Minhas Sessões</button></a>
            <a href="/"><button class="btn" style="margin-right: 15px;">🏠 Página Inicial</button></a>
            <#if usuario?? && usuario.tipo == "admin">
                <a href="/cadastrar-filme"><button class="btn">➕ Cadastrar Filme</button></a>
            </#if>
        </div>
    </div>
</body>
</html>