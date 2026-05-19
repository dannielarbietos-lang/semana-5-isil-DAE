package Controlador;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;


import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import Modelo.Usuario;
import Modelo.UsuarioDAO;


public class UsuarioServlet extends HttpServlet {
    
    private UsuarioDAO usuarioDAO = new UsuarioDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String accion = request.getParameter("accion");
        if (accion == null) {
            accion = "listar";
        }
        
        try {
            switch (accion) {
                case "mostrar_form_editar":
                    mostrarFormularioEdicion(request, response);
                    break;
                case "listar":
                default:
                    listarUsuarios(request, response);
                    break;
            }
        } catch (SQLException e) {
            request.setAttribute("error", "Error en la base de datos: " + e.getMessage());
            request.getRequestDispatcher("/WEB-INF/jsp/error.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String accion = request.getParameter("accion"); 
        
        try {
            switch (accion) {
                case "insertar":
                    insertarUsuario(request, response);
                    break;
                case "actualizar":
                    actualizarUsuario(request, response);
                    break;
                case "eliminar":
                    eliminarUsuario(request, response);
                    break;
                default:
                    response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Acción no válida.");
            }
        } catch (SQLException e) {
            request.setAttribute("error", "Error en la base de datos: " + e.getMessage());
            request.getRequestDispatcher("/WEB-INF/jsp/error.jsp").forward(request, response);
        }
    }
    

    private void listarUsuarios(HttpServletRequest request, HttpServletResponse response) 
            throws SQLException, ServletException, IOException {
        List<Usuario> usuarios = usuarioDAO.listarUsuarios();
        request.setAttribute("listaUsuarios", usuarios);
        request.getRequestDispatcher("/WEB-INF/jsp/lista_usuarios.jsp").forward(request, response);
    }
    
    private void insertarUsuario(HttpServletRequest request, HttpServletResponse response) 
            throws SQLException, IOException {
        // ... Lógica de inserción ...
        String nombre = request.getParameter("nombre");
        String correo = request.getParameter("correo");
        
        Usuario nuevoUsuario = new Usuario(nombre, correo);
        usuarioDAO.insertarUsuario(nuevoUsuario);
        
        response.sendRedirect(request.getContextPath() + "/usuarios");
    }
    
    private void mostrarFormularioEdicion(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, ServletException, IOException {
        // ... Lógica para mostrar formulario ...
        int id = Integer.parseInt(request.getParameter("id"));
        request.setAttribute("usuarioIdEditar", id);
        request.getRequestDispatcher("/WEB-INF/jsp/editar_usuario.jsp").forward(request, response);
    }
    
    private void actualizarUsuario(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException {
        // ... Lógica de actualización ...
        int id = Integer.parseInt(request.getParameter("id"));
        String nombre = request.getParameter("nombre");
        String correo = request.getParameter("correo");
        
        Usuario usuarioActualizado = new Usuario(id, nombre, correo);
        usuarioDAO.actualizarUsuario(usuarioActualizado);
        
        response.sendRedirect(request.getContextPath() + "/usuarios");
    }
    
    private void eliminarUsuario(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException {
        // ... Lógica de eliminación ...
        int id = Integer.parseInt(request.getParameter("id"));
        usuarioDAO.eliminarUsuario(id);
        
        response.sendRedirect(request.getContextPath() + "/usuarios");
    }
}