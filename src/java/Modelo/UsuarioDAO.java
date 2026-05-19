package Modelo;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO {
    
    public void insertarUsuario(Usuario usuario) throws SQLException {
        String sql = "{CALL insertar_usuario(?, ?)}";
        try (Connection conn = ConexionSingleton.getConnection();
             CallableStatement cs = conn.prepareCall(sql)) {
            
            cs.setString(1, usuario.getNombre());
            cs.setString(2, usuario.getCorreo());
            cs.execute();
        }
    }
    
    public List<Usuario> listarUsuarios() throws SQLException {
        List<Usuario> usuarios = new ArrayList<>();
        String sql = "{CALL listar_usuarios()}";
        try (Connection conn = ConexionSingleton.getConnection();
             CallableStatement cs = conn.prepareCall(sql);
             ResultSet rs = cs.executeQuery()) {
            
            while (rs.next()) {
                Usuario usuario = new Usuario();
                usuario.setId(rs.getInt("id"));
                usuario.setNombre(rs.getString("nombre"));
                usuario.setCorreo(rs.getString("correo"));
                usuarios.add(usuario);
            }
        }
        return usuarios;
    }
    
    public boolean actualizarUsuario(Usuario usuario) throws SQLException {
        String sql = "{CALL actualizar_usuario(?, ?, ?)}";
        try (Connection conn = ConexionSingleton.getConnection();
             CallableStatement cs = conn.prepareCall(sql)) {
            
            cs.setInt(1, usuario.getId());
            cs.setString(2, usuario.getNombre());
            cs.setString(3, usuario.getCorreo());
            cs.execute();
            return cs.getUpdateCount() > 0;
        }
    }
    
    public boolean eliminarUsuario(int id) throws SQLException {
        String sql = "{CALL eliminar_usuario(?)}";
        try (Connection conn = ConexionSingleton.getConnection();
             CallableStatement cs = conn.prepareCall(sql)) {
            
            cs.setInt(1, id);
            cs.execute();
            return cs.getUpdateCount() > 0;
        }
    }
}