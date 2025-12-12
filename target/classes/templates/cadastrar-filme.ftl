<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <title>Cadastrar Filme - CineMais</title>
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
    </style>
</head>
<body>
    <div class="header">
        <div class="logo">CineMais</div>
        <p><a href="/dashboard">← Voltar ao Dashboard</a></p>
    </div>
    
    <div class="container">
        <h1>🎥 Cadastrar Novo Filme</h1>
        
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
        
        <form action="/cadastrar-filme" method="POST">
            <input type="text" name="titulo" placeholder="Título do Filme" required 
                   value="${tituloPreenchido!''}">
            
            <textarea name="descricao" placeholder="Descrição" rows="4">${descricaoPreenchida!''}</textarea>
            
            <input type="text" name="genero" placeholder="Gêneros (ex: Ação, Aventura)" required
                   value="${generoPreenchido!''}">
            
            <input type="number" name="duracao" placeholder="Duração (minutos)" min="1" max="300" required
                   value="${duracaoPreenchida!''}">
            
            <input type="text" name="posterUrl" placeholder="URL do Pôster (opcional)"
                   value="${posterUrlPreenchida!''}">
            
            <button type="submit" class="btn-submit">🎬 Cadastrar Filme</button>
        </form>
        
        <p style="margin-top: 20px; color: #888; font-size: 14px;">
            💡 Dica: Se não tiver uma URL de pôster, deixe em branco e será usado um placeholder.
        </p>
    </div>
</body>
</html>