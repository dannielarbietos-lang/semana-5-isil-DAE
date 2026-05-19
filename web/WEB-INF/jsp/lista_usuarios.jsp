<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List, Modelo.Usuario" %> <%-- Importamos las clases --%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Gestión de Usuarios (Web)</title>
</head>
<body>
    <h1>Gestión de Usuarios</h1>
    
    <h2>1. Insertar Nuevo Usuario</h2>
    <form action="usuarios" method="POST">
        <input type="hidden" name="accion" value="insertar">
        Nombre: <input type="text" name="nombre" required><br>
        Correo: <input type="email" name="correo" required><br>
        <button type="submit">Guardar Usuario</button>
    </form>

    <hr>
    
    <h2>2. Lista de Usuarios</h2>
    <%-- 1. Obtenemos la lista enviada por el Servlet --%>
    <% 
        List<Usuario> listaUsuarios = (List<Usuario>) request.getAttribute("listaUsuarios");
    %>
    
    <%-- 2. Manejo de condición if/else con scriptlets --%>
    <% if (listaUsuarios == null || listaUsuarios.isEmpty()) { %>
        <p>No hay usuarios registrados en la base de datos.</p>
    <% } else { %>
        <table border="1">
            <thead>
                <tr>
                    <th>ID</th>
                    <th>Nombre</th>
                    <th>Correo</th>
                    <th>Acciones</th>
                </tr>
            </thead>
            <tbody>
                <%-- 3. Bucle for-each con scriptlets --%>
                <% for (Usuario usuario : listaUsuarios) { %>
                    <tr>
                        <%-- 4. Imprimimos los valores usando expresiones JSP --%>
                        <td><%= usuario.getId() %></td>
                        <td><%= usuario.getNombre() %></td>
                        <td><%= usuario.getCorreo() %></td>
                        <td>
                            <a href="usuarios?accion=mostrar_form_editar&id=<%= usuario.getId() %>">Editar</a>
                            
                            &nbsp; | &nbsp;
                            
                            <form action="usuarios" method="POST" style="display:inline;">
                                <input type="hidden" name="accion" value="eliminar">
                                <input type="hidden" name="id" value="<%= usuario.getId() %>">
                                <button type="submit" onclick="return confirm('¿Seguro que desea eliminar a <%= usuario.getNombre() %>?')">Eliminar</button>
                            </form>
                        </td>
                    </tr>
                <% } %>
            </tbody>
        </table>
    <% } %>
</body>
</html>