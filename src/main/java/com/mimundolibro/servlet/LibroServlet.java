
package com.mimundolibro.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@WebServlet("/libros")
public class LibroServlet extends HttpServlet {

    private static final String URL =
            "jdbc:mysql://localhost:3306/MiMundoLibro";

    private static final String USUARIO = "root";

    private static Connection conectar() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        String contrasena = System.getenv("DB_PASSWORD");

        return DriverManager.getConnection(
                URL, USUARIO, contrasena
        );
    }

    // GET: consultar los libros
    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        List<Map<String, Object>> libros = new ArrayList<>();

        String sql = "SELECT id_libro, titulo, descripcion FROM libros";

        try (Connection con = conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Map<String, Object> libro = new HashMap<>();

                libro.put("id", rs.getInt("id_libro"));
                libro.put("titulo", rs.getString("titulo"));
                libro.put("descripcion", rs.getString("descripcion"));

                libros.add(libro);
            }

            request.setAttribute("libros", libros);

            request.getRequestDispatcher("/libros.jsp")
                   .forward(request, response);

        } catch (Exception e) {
            throw new ServletException("Error al consultar los libros", e);
        }
    }

    // POST: registrar un libro
    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String titulo = request.getParameter("titulo");
        String descripcion = request.getParameter("descripcion");

        String sql = "INSERT INTO libros (titulo, descripcion) VALUES (?, ?)";

        try (Connection con = conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, titulo);
            ps.setString(2, descripcion);

            ps.executeUpdate();

            response.sendRedirect(
                    request.getContextPath() + "/libros"
            );

        } catch (Exception e) {
            throw new ServletException("Error al registrar el libro", e);
        }
    }
}
