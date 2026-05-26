package vistas;

import dao.UsuarioDAO;
import modelos.Usuario;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class UsuariosView extends JFrame {
    
    private static final long serialVersionUID = 1L;
    
    private JTable tabla;
    private DefaultTableModel modelo;

    public UsuariosView() {
        setTitle("Gestión de Usuarios");
        setSize(900, 600);
        setMinimumSize(new Dimension(900, 600));
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        modelo = new DefaultTableModel(new Object[]{"ID", "Usuario", "Rol", "Estado"}, 0);
        tabla = new JTable(modelo);
        add(new JScrollPane(tabla), BorderLayout.CENTER);

        cargarDatos();
    }

    private void cargarDatos() {
        UsuarioDAO dao = new UsuarioDAO();
        List<Usuario> usuarios = dao.listarUsuarios();
        
        for (Usuario u : usuarios) {
            String estado = u.isActivo() ? "Activo" : "Inactivo";
            modelo.addRow(new Object[]{
                u.getId(),
                u.getUsername(),
                u.getRolAsignado().getNombre(),
                estado
            });
        }
    }
}