<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Cadastro - CineMais</title>
    <style>
        * { margin: 0; padding: 0; box-sizing: border-box; font-family: Arial, sans-serif; }
        body { background-color: #0f0f1e; color: #fff; display: flex; justify-content: center; align-items: center; min-height: 100vh; padding: 20px; }
        .register-container { width: 100%; max-width: 500px; }
        .logo { text-align: center; font-size: 36px; font-weight: bold; color: #e50914; margin-bottom: 30px; }
        .card { background-color: #1a1a2e; padding: 40px; border-radius: 15px; }
        .form-group { margin-bottom: 20px; }
        label { display: block; margin-bottom: 8px; color: #ccc; }
        input { width: 100%; padding: 12px; border-radius: 8px; border: 1px solid #333; background-color: #222; color: white; font-size: 16px; }
        .btn-register { width: 100%; padding: 14px; background-color: #e50914; color: white; border: none; border-radius: 8px; font-size: 16px; font-weight: bold; cursor: pointer; transition: background 0.3s; }
        .btn-register:hover { background-color: #c40812; }
        .links { text-align: center; margin-top: 20px; }
        .links a { color: #e50914; text-decoration: none; margin: 0 10px; }
        .links a:hover { text-decoration: underline; }
        .alert { padding: 12px; border-radius: 5px; margin-bottom: 20px; }
        .alert-error { background-color: #721c24; color: #f8d7da; }
    </style>
</head>
<body>
    <div class="register-container">
        <div class="logo">CineMais</div>
        
        <#if erro??>
            <div class="alert alert-error">${erro}</div>
        </#if>
        
        <div class="card">
            <h2 style="text-align: center; margin-bottom: 30px;">Criar Conta</h2>
            <form action="/cadastro" method="POST">
                <div class="form-group">
                    <label>Nome Completo</label>
                    <input type="text" name="nome" placeholder="Seu nome" required>
                </div>
                <div class="form-group">
                    <label>E-mail</label>
                    <input type="email" name="email" placeholder="seu@email.com" required>
                </div>
                <div class="form-group">
                    <label>Senha</label>
                    <input type="password" name="senha" placeholder="********" required minlength="6">
                </div>
                <div class="form-group">
                    <label>Confirmar Senha</label>
                    <input type="password" name="confirmarSenha" placeholder="********" required minlength="6">
                </div>
                <button type="submit" class="btn-register">Cadastrar</button>
            </form>
            
            <div class="links">
                <p style="margin-top: 20px; color: #888;">Já tem uma conta? 
                    <a href="/login">Faça login</a>
                </p>
                <p><a href="/">← Voltar à Home</a></p>
            </div>
        </div>
    </div>
</body>
</html>