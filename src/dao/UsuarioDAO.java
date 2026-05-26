package dao;

import config.Conexion;
import modelos.Rol;
import modelos.Usuario;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

public class UsuarioDAO {

    public Usuario validarLogin(String username, String password) {
        Usuario usuarioLogueado = null;
        
        String sql = "SELECT u.id_usuario, u.username, r.id_rol, r.nombre_rol " +
                     "FROM Usuarios u " +
                     "INNER JOIN Roles r ON u.id_rol = r.id_rol " +
                     "WHERE u.username = ? AND u.password_hash = ? AND u.activo = 1";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, username);
            ps.setString(2, password);
            
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Rol rol = new Rol(rs.getInt("id_rol"), rs.getString("nombre_rol"));
                    
                    usuarioLogueado = new Usuario(
                        rs.getInt("id_usuario"), 
                        "N/A", 
                        "N/A", 
                        rs.getString("username"), 
                        "****", 
                        rol, 
                        true
                    );
                }
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al validar usuario: " + e.getMessage(), "Error BD", JOptionPane.ERROR_MESSAGE);
        }
        
        return usuarioLogueado;
    }

    public List<Usuario> listarUsuarios() {
        List<Usuario> lista = new ArrayList<>();
        String sql = "SELECT u.id_usuario, u.username, r.id_rol, r.nombre_rol " +
                     "FROM Usuarios u INNER JOIN Roles r ON u.id_rol = r.id_rol WHERE u.activo = 1";
        
        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                Rol rol = new Rol(rs.getInt("id_rol"), rs.getString("nombre_rol"));
                Usuario u = new Usuario(
                    rs.getInt("id_usuario"), "N/A", "N/A", 
                    rs.getString("username"), "****", rol, true
                );
                lista.add(u);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al listar usuarios: " + e.getMessage(), "Error BD", JOptionPane.ERROR_MESSAGE);
        }
        return lista;
    }

    public boolean registrarUsuario(Usuario u, String password) {
        String sql = "INSERT INTO Usuarios (username, password_hash, id_rol) VALUES (?, ?, ?)";
        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, u.getUsername());
            ps.setString(2, password);
            ps.setInt(3, u.getRolAsignado().getId());
            ps.execute();
            return true;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al registrar usuario: " + e.getMessage(), "Error BD", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }
}