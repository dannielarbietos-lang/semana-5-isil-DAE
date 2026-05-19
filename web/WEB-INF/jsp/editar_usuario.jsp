<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Editar Usuario</title>
</head>
<body>
    <h1>3. Actualizar Usuario</h1>
    <p>Introduce los nuevos datos para el usuario ID: <%= request.getAttribute("usuarioIdEditar") %></p>

    <form action="usuarios" method="POST">
        <input type="hidden" name="accion" value="actualizar">
        <input type="hidden" name="id" value="<%= request.getAttribute("usuarioIdEditar") %>"> 
        
        Nombre: <input type="text" name="nombre" value="" required><br>
        Correo: <input type="email" name="correo" value="" required><br>
        <button type="submit">Guardar Cambios</button>
    </form>
    
    <p><a href="usuarios">Volver al Listado</a></p>
</body>
</html>