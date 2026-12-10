<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>SIV - Sistema de Inventario y Ventas</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 40px; background-color: #f4f4f4; }
        h1 { color: #2c3e50; }
        nav a { display: inline-block; margin: 10px; padding: 10px 20px;
                background-color: #3498db; color: white; text-decoration: none; border-radius: 5px; }
        nav a:hover { background-color: #2980b9; }
    </style>
</head>
<body>
    <h1>Sistema de Inventario y Ventas (SIV)</h1>
    <p>Módulo de productos - Servlets y JSP</p>

    <nav>
        <a href="formulario-producto.jsp">Registrar producto (formulario POST)</a>
        <a href="productos">Listar productos (método GET)</a>
    </nav>
</body>
</html>
