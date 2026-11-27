
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="java.util.Map" %>

<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>MiMundoLibro - Catálogo</title>

    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f4f1ea;
            margin: 0;
            padding: 30px;
        }

        .contenedor {
            max-width: 850px;
            margin: auto;
            background: white;
            padding: 25px;
            border-radius: 10px;
        }

        h1, h2 {
            color: #49352a;
        }

        input, textarea, button {
            width: 100%;
            padding: 10px;
            margin: 8px 0;
            box-sizing: border-box;
        }

        button {
            background-color: #6b4938;
            color: white;
            border: none;
            cursor: pointer;
        }

        .libro {
            border-bottom: 1px solid #ddd;
            padding: 15px 0;
        }
    </style>
</head>

<body>

<div class="contenedor">

    <h1>MiMundoLibro</h1>
    <p>Biblioteca virtual de historias y libros.</p>

    <h2>Registrar un libro</h2>

    <form action="libros" method="post">

        <label>Título del libro:</label>
        <input type="text" name="titulo" required>

        <label>Descripción:</label>
        <textarea name="descripcion" rows="4" required></textarea>

        <button type="submit">Registrar libro</button>

    </form>

    <hr>

    <h2>Catálogo de libros</h2>

    <%
        List<Map<String, Object>> libros =
            (List<Map<String, Object>>) request.getAttribute("libros");

        if (libros != null && !libros.isEmpty()) {
            for (Map<String, Object> libro : libros) {
    %>

        <div class="libro">
            <h3><%= libro.get("titulo") %></h3>
            <p><%= libro.get("descripcion") %></p>
            <small>ID: <%= libro.get("id") %></small>
        </div>

    <%
            }
        } else {
    %>

        <p>No hay libros registrados todavía.</p>

    <%
        }
    %>

</div>

</body>
</html>
