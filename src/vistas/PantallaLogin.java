package vistas;

import dao.UsuarioDAO;
import modelos.Usuario;
import javax.swing.*;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class PantallaLogin extends JFrame {
    
    private static final long serialVersionUID = 1L;
    
    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JButton btnIngresar;

    public PantallaLogin() {
        setTitle("Sistema de Gestión de Farmacia - Login");
        setSize(900, 600);
        setMinimumSize(new Dimension(900, 600));
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        inicializarComponentes();
    }

    private void inicializarComponentes() {
        JLabel lblUser = new JLabel("Usuario:");
        lblUser.setBounds(350, 220, 80, 25);
        add(lblUser);

        txtUsername = new JTextField();
        txtUsername.setBounds(440, 220, 150, 25);
        add(txtUsername);

        JLabel lblPass = new JLabel("Contraseña:");
        lblPass.setBounds(350, 270, 80, 25);
        add(lblPass);

        txtPassword = new JPasswordField();
        txtPassword.setBounds(440, 270, 150, 25);
        add(txtPassword);

        btnIngresar = new JButton("Ingresar");
        btnIngresar.setBounds(415, 330, 120, 35);
        add(btnIngresar);

        btnIngresar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                validarAcceso();
            }
        });
    }

    private void validarAcceso() {
        String user = txtUsername.getText();
        String pass = new String(txtPassword.getPassword());

        if (user.isEmpty() || pass.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Por favor, llene todos los campos.", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }

        UsuarioDAO dao = new UsuarioDAO();
        Usuario auth = dao.validarLogin(user, pass);

        if (auth != null) {
            JOptionPane.showMessageDialog(null, "Acceso concedido", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            Dashboard menuPrincipal = new Dashboard(auth);
            menuPrincipal.setVisible(true);
            dispose(); 
        } else {
            JOptionPane.showMessageDialog(null, "Usuario o contraseña incorrectos.", "Error de Acceso", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        new PantallaLogin().setVisible(true);
    }
}