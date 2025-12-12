<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <title>Editar Filme - CineMais</title>
    <style>
        * { margin: 0; padding: 0; box-sizing: border-box; font-family: Arial, sans-serif; }
        body { background-color: #0f0f1e; color: #fff; }
        .header { padding: 20px 40px; background-color: #1a1a2e; }
        .logo { font-size: 28px; font-weight: bold; color: #e50914; }
        .container { padding: 40px; max-width: 600px; margin: auto; }
        input, textarea { 
            width: 100%; 
            padding: 12px; 
            margin: 10px 0; 
            border-radius: 8px; 
            border: 1px solid #333; 
            background-color: #222; 
            color: white; 
        }
        .btn-submit { 
            padding: 15px 30px; 
            background-color: #e50914; 
            color: white; 
            border: none; 
            border-radius: 8px; 
            font-weight: bold; 
            cursor: pointer; 
            margin-top: 20px;
        }
        .btn-cancel {
            padding: 15px 30px;
            background-color: #666;
            color: white;
            border: none;
            border-radius: 8px;
            font-weight: bold;
            cursor: pointer;
            margin-top: 20px;
            margin-right: 10px;
            text-decoration: none;
            display: inline-block;
        }
        a { color: #ccc; text-decoration: none; }
        .error { 
            background-color: #ff4444; 
            color: white; 
            padding: 10px; 
            border-radius: 5px; 
            margin: 10px 0;
        }
        .success { 
            background-color: #00C851; 
            color: white; 
            padding: 10px; 
            border-radius: 5px; 
            margin: 10px 0;
        }
        .form-group { margin-bottom: 20px; }
        label { display: block; margin-bottom: 5px; color: #aaa; }
    </style>
</head>
<body>
    <div class="header">
        <div class="logo">CineMais</div>
        <p><a href="/lista-filmes">← Voltar à Lista de Filmes</a></p>
    </div>
    
    <div class="container">
        <h1>✏️ Editar Filme</h1>
        
        <#if erro??>
            <div class="error">
                ❌ ${erro}
            </div>
        </#if>
        
        <#if sucesso??>
            <div class="success">
                ✅ ${sucesso}
            </div>
        </#if>
        
        <#if filme??>
            <form action="/editar-filme/${filme.id!0}" method="POST">
                
                <div class="form-group">
                    <label for="titulo">Título:</label>
                    <input type="text" id="titulo" name="titulo" 
                           value="${filme.titulo!''}" required>
                </div>
                
                <div class="form-group">
                    <label for="descricao">Descrição:</label>
                    <textarea id="descricao" name="descricao" rows="4">${filme.descricao!''}</textarea>
                </div>
                
                <div class="form-group">
                    <label for="genero">Gênero:</label>
                    <input type="text" id="genero" name="genero" 
                           value="${filme.genero!''}" required>
                </div>
                
                <div class="form-group">
                    <label for="duracao">Duração (minutos):</label>
                    <input type="number" id="duracao" name="duracao" 
                           min="1" max="300" value="${filme.duracao!0}" required>
                </div>
                
                <div class="form-group">
                    <label for="posterUrl">URL do Pôster:</label>
                    <input type="text" id="posterUrl" name="posterUrl" 
                           value="${filme.posterUrl!''}">
                    <small style="color: #888;">Deixe em branco para usar placeholder</small>
                </div>
                
                <div>
                    <a href="/lista-filmes" class="btn-cancel">Cancelar</a>
                    <button type="submit" class="btn-submit">💾 Salvar Alterações</button>
                </div>
            </form>
        <#else>
            <div class="error">
                ❌ Filme não encontrado!
            </div>
            <a href="/lista-filmes" class="btn-cancel">Voltar à Lista</a>
        </#if>
    </div>
</body>
</html>