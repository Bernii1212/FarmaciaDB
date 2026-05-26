package config;

import java.sql.Connection;
import javax.swing.JOptionPane;

public class PruebaConexion {
    public static void main(String[] args) {
        Connection cn = Conexion.getConexion();
        
        if (cn != null) {
            JOptionPane.showMessageDialog(null, "Java y SQL Server están conectados correctamente.", "Conexión Exitosa", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(null, "Error: No se pudo conectar. Revisa el Driver o la contraseña.", "Fallo de Conexión", JOptionPane.ERROR_MESSAGE);
        }
    }
}