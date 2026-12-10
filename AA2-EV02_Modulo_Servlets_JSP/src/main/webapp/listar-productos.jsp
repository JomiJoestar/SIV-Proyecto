<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="com.siv.modelo.Producto"%>
<%@page import="java.util.List"%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Listado de Productos - SIV</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 40px; background-color: #f4f4f4; }
        table { border-collapse: collapse; width: 90%; background-color: white; }
        th, td { border: 1px solid #ddd; padding: 10px; text-align: left; }
        th { background-color: #2c3e50; color: white; }
        a { display: inline-block; margin: 10px 5px; padding: 8px 15px;
            background-color: #3498db; color: white; text-decoration: none; border-radius: 5px; }
        .eliminar { background-color: #e74c3c; }
        .mensaje { color: green; font-weight: bold; }
    </style>
</head>
<body>
    <h1>Listado de Productos</h1>

    <%
        // Scriptlet: se lee el mensaje enviado desde el servlet
        String mensaje = (String) request.getAttribute("mensaje");
        if (mensaje != null) {
    %>
        <p class="mensaje"><%= mensaje %></p>
    <%
        }
    %>

    <!-- Tabla con los productos enviados desde el servlet mediante request.setAttribute -->
    <table>
        <tr>
            <th>ID</th>
            <th>Nombre</th>
            <th>Descripción</th>
            <th>Precio</th>
            <th>Cantidad</th>
            <th>Acciones</th>
        </tr>
        <%
            List<Producto> productos = (List<Producto>) request.getAttribute("productos");
            if (productos != null) {
                for (Producto producto : productos) {
        %>
        <tr>
            <td><%= producto.getId() %></td>
            <td><%= producto.getNombre() %></td>
            <td><%= producto.getDescripcion() %></td>
            <td>$<%= producto.getPrecio() %></td>
            <td><%= producto.getCantidad() %></td>
            <td><a class="eliminar" href="productos?accion=eliminar&id=<%= producto.getId() %>">Eliminar</a></td>
        </tr>
        <%
                }
            }
        %>
    </table>

    <a href="formulario-producto.jsp">Registrar nuevo producto</a>
    <a href="index.jsp">Inicio</a>
</body>
</html>
