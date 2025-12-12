<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <title>Lista de Filmes - CineMais</title>
    <style>
        body { background: #0f0f1e; color: white; font-family: Arial; padding: 20px; }
        .movie { background: #1a1a2e; padding: 20px; margin: 10px 0; border-radius: 10px; }
        .btn { padding: 10px 15px; margin: 5px; border: none; border-radius: 5px; cursor: pointer; }
        .btn-edit { background: #ffc107; color: black; }
        .btn-delete { background: #dc3545; color: white; }
    </style>
</head>
<body>
    <h1>🎬 Lista de Filmes</h1>
    
    <#if sucesso??>
        <div style="background: green; padding: 10px; margin: 10px 0;">
            ✅ ${sucesso}
        </div>
    </#if>
    
    <#if erro??>
        <div style="background: red; padding: 10px; margin: 10px 0;">
            ❌ ${erro}
        </div>
    </#if>
    
    <p>Total de filmes: <#if filmes??>${filmes?size}<#else>0</#if></p>
    
    <#if filmes??>
        <#list filmes as filme>
            <#if filme??>
                <div class="movie">
                    <h3>${filme.titulo!''}</h3>
                    <p>Gênero: ${filme.genero!''}</p>
                    <p>Duração: ${filme.duracao!0} min</p>
                    <p>ID: ${filme.id!0}</p>
                    <div>
                        <a href="/editar-filme/${filme.id!0}" class="btn btn-edit">✏️ Editar</a>
                        <button onclick="if(confirm('Excluir ${filme.titulo!''}?')) window.location='/remover-filme/${filme.id!0}'" 
                                class="btn btn-delete">🗑️ Excluir</button>
                    </div>
                </div>
            </#if>
        </#list>
    </#if>
    
    <#if !filmes?? || filmes?size == 0>
        <p>Nenhum filme cadastrado.</p>
        <a href="/cadastrar-filme" class="btn" style="background: #e50914; color: white;">🎬 Cadastrar primeiro filme</a>
    </#if>
    
    <br><br>
    <a href="/dashboard">← Voltar ao Dashboard</a>
</body>
</html>