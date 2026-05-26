package vistas;

import modelos.Usuario;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Dashboard extends JFrame {
    
    private static final long serialVersionUID = 1L;
    
    private Usuario usuarioActual;

    public Dashboard(Usuario usuarioLogueado) {
        this.usuarioActual = usuarioLogueado;

        setTitle("Farmacia UNI - Menú Principal");
        setSize(900, 600);
        setMinimumSize(new Dimension(900, 600));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        configurarPanelSuperior();
        configurarPanelCentral();
    }

    private void configurarPanelSuperior() {
        JPanel panelTop = new JPanel();
        panelTop.setBackground(new Color(41, 128, 185));
        JLabel lblBienvenida = new JLabel("Bienvenido, " + usuarioActual.getUsername() + " | Rol: " + usuarioActual.getRolAsignado().getNombre());
        lblBienvenida.setForeground(Color.WHITE);
        lblBienvenida.setFont(new Font("Arial", Font.BOLD, 16));
        panelTop.add(lblBienvenida);
        add(panelTop, BorderLayout.NORTH);
    }

    private void configurarPanelCentral() {
        JPanel panelCentral = new JPanel();
        panelCentral.setLayout(new GridLayout(2, 2, 40, 40));
        panelCentral.setBorder(BorderFactory.createEmptyBorder(60, 80, 60, 80));

        JButton btnInventario = new JButton("Gestión de Inventario");
        JButton btnVentas = new JButton("Punto de Venta");
        JButton btnUsuarios = new JButton("Gestión de Usuarios");
        JButton btnSalir = new JButton("Cerrar Sesión");

        panelCentral.add(btnInventario);
        panelCentral.add(btnVentas);
        panelCentral.add(btnUsuarios);
        panelCentral.add(btnSalir);
        add(panelCentral, BorderLayout.CENTER);

        configurarEventos(btnInventario, btnVentas, btnUsuarios, btnSalir);
    }

    private void configurarEventos(JButton btnInventario, JButton btnVentas, JButton btnUsuarios, JButton btnSalir) {
        btnInventario.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new InventarioView().setVisible(true);
            }
        });

        btnVentas.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new PuntoVentaView().setVisible(true);
            }
        });

        btnUsuarios.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new UsuariosView().setVisible(true);
            }
        });

        btnSalir.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose(); 
                new PantallaLogin().setVisible(true); 
            }
        });
    }
}