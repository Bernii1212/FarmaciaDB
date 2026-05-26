package vistas;

import dao.ProductoDAO;
import dao.VentaDAO;
import modelos.Producto;
import modelos.Venta;
import modelos.DetalleVenta;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

public class PuntoVentaView extends JFrame {
    
    private static final long serialVersionUID = 1L;
    
    private JTable tablaCarrito;
    private DefaultTableModel modeloCarrito;
    private JLabel lblInfoProducto;
    private JLabel lblTotal;
    private JComboBox<String> cmbFiltro;
    private JTextField txtBuscar;
    private JButton btnBuscar;
    private JSpinner spnCantidad;
    private JButton btnAgregar;
    private JButton btnEliminar;
    private JButton btnCobrar;
    private Producto productoEncontrado = null;
    private double totalVenta = 0.0;

    public PuntoVentaView() {
        setTitle("Punto de Venta - Farmacia");
        setSize(900, 600);
        setMinimumSize(new Dimension(900, 600));
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        inicializarComponentes();
        configurarPaneles();
        configurarEventos();
    }

    private void inicializarComponentes() {
        cmbFiltro = new JComboBox<>(new String[]{"Código de Barras", "Nombre"});
        txtBuscar = new JTextField(20);
        btnBuscar = new JButton("Consultar Stock");
        lblInfoProducto = new JLabel("Producto: N/A | Stock disponible: 0 | Precio: C$ 0.00");
        lblInfoProducto.setForeground(Color.BLUE);
        lblInfoProducto.setPreferredSize(new Dimension(400, 20));
        spnCantidad = new JSpinner(new SpinnerNumberModel(1, 1, 100, 1));
        btnAgregar = new JButton("Agregar al Carrito");
        btnEliminar = new JButton("Quitar");
        modeloCarrito = new DefaultTableModel(new Object[]{"Código", "Medicamento", "Cantidad", "P. Unitario", "Subtotal"}, 0);
        tablaCarrito = new JTable(modeloCarrito);
        lblTotal = new JLabel("Total a Pagar: C$ 0.00");
        lblTotal.setFont(new Font("Arial", Font.BOLD, 22));
        lblTotal.setForeground(new Color(41, 128, 185));
        btnCobrar = new JButton("Procesar Venta");
        btnCobrar.setBackground(new Color(46, 204, 113));
        btnCobrar.setForeground(Color.WHITE);
        btnCobrar.setFont(new Font("Arial", Font.BOLD, 14));
    }

    private void configurarPaneles() {
        JPanel panelTop = new JPanel(new GridLayout(2, 1, 5, 5));
        panelTop.setBorder(BorderFactory.createTitledBorder("Búsqueda de Medicamentos"));

        JPanel panelBusqueda = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelBusqueda.add(new JLabel("Buscar por:"));
        panelBusqueda.add(cmbFiltro);
        panelBusqueda.add(txtBuscar);
        panelBusqueda.add(btnBuscar);
        panelTop.add(panelBusqueda);

        JPanel panelAgregar = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelAgregar.add(lblInfoProducto);
        panelAgregar.add(new JLabel("   Cantidad:"));
        panelAgregar.add(spnCantidad);
        panelAgregar.add(btnAgregar);
        panelAgregar.add(btnEliminar);
        panelTop.add(panelAgregar);
        
        add(panelTop, BorderLayout.NORTH);
        add(new JScrollPane(tablaCarrito), BorderLayout.CENTER);

        JPanel panelBottom = new JPanel(new FlowLayout(FlowLayout.RIGHT, 20, 10));
        panelBottom.add(lblTotal);
        panelBottom.add(btnCobrar);
        add(panelBottom, BorderLayout.SOUTH);
    }

    private void configurarEventos() {
        btnBuscar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                buscarProducto();
            }
        });

        btnAgregar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                agregarAlCarrito();
            }
        });

        btnEliminar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                eliminarDelCarrito();
            }
        });

        btnCobrar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                procesarVenta();
            }
        });
    }

    private void buscarProducto() {
        String filtro = cmbFiltro.getSelectedItem().toString();
        String textoBusqueda = txtBuscar.getText().trim();
        ProductoDAO dao = new ProductoDAO();

        if (textoBusqueda.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Escriba un código o nombre para buscar.");
            return;
        }

        if (filtro.equals("Código de Barras")) {
            productoEncontrado = dao.buscarPorCodigo(textoBusqueda);
        } else {
            productoEncontrado = dao.buscarPorNombre(textoBusqueda);
        }

        if (productoEncontrado != null) {
            lblInfoProducto.setText("Producto: " + productoEncontrado.getNombre() + 
                                    " | Stock: " + productoEncontrado.getStockActual() + 
                                    " | Precio: C$ " + productoEncontrado.getPrecioVenta());
            lblInfoProducto.setForeground(new Color(46, 204, 113));
        } else {
            lblInfoProducto.setText("Producto no encontrado o inactivo.");
            lblInfoProducto.setForeground(Color.RED);
            productoEncontrado = null;
        }
    }

    private void agregarAlCarrito() {
        if (productoEncontrado == null) {
            JOptionPane.showMessageDialog(null, "Primero debe buscar y seleccionar un producto válido.");
            return;
        }

        int cantidadPedida = (int) spnCantidad.getValue();
        
        if (cantidadPedida > productoEncontrado.getStockActual()) {
            JOptionPane.showMessageDialog(null, "Stock insuficiente. Solo quedan " + productoEncontrado.getStockActual() + " unidades.");
            return;
        }

        double subtotal = cantidadPedida * productoEncontrado.getPrecioVenta();
        
        modeloCarrito.addRow(new Object[]{
            productoEncontrado.getCodigoBarras(),
            productoEncontrado.getNombre(),
            cantidadPedida,
            productoEncontrado.getPrecioVenta(),
            subtotal
        });

        totalVenta += subtotal;
        lblTotal.setText(String.format("Total a Pagar: C$ %.2f", totalVenta));

        productoEncontrado = null;
        txtBuscar.setText("");
        spnCantidad.setValue(1);
        lblInfoProducto.setText("Producto: N/A | Stock disponible: 0 | Precio: C$ 0.00");
        lblInfoProducto.setForeground(Color.BLUE);
    }

    private void eliminarDelCarrito() {
        int filaSeleccionada = tablaCarrito.getSelectedRow();
        if (filaSeleccionada >= 0) {
            double subtotalFila = (double) modeloCarrito.getValueAt(filaSeleccionada, 4);
            totalVenta -= subtotalFila;
            lblTotal.setText(String.format("Total a Pagar: C$ %.2f", totalVenta));
            
            modeloCarrito.removeRow(filaSeleccionada);
        } else {
            JOptionPane.showMessageDialog(null, "Seleccione un producto de la tabla para eliminarlo.");
        }
    }

    private void procesarVenta() {
        if (modeloCarrito.getRowCount() == 0) {
            JOptionPane.showMessageDialog(null, "El carrito está vacío. Agregue productos primero.");
            return;
        }

        String inputPago = JOptionPane.showInputDialog(null, 
            "Total a cobrar: C$ " + String.format("%.2f", totalVenta) + "\n¿Con cuánto efectivo paga el cliente?", 
            "Procesar Pago", JOptionPane.QUESTION_MESSAGE);

        if (inputPago == null || inputPago.trim().isEmpty()) {
            return;
        }

        try {
            double montoPagado = Double.parseDouble(inputPago);
            
            if (montoPagado < totalVenta) {
                JOptionPane.showMessageDialog(null, "El monto pagado no puede ser menor al total.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            double vuelto = montoPagado - totalVenta;

            Venta nuevaVenta = new Venta(0, 1, 1, totalVenta, montoPagado);
            
            List<DetalleVenta> listaDetalles = new ArrayList<>();
            ProductoDAO prodDAO = new ProductoDAO();

            for (int i = 0; i < modeloCarrito.getRowCount(); i++) {
                String codigoBarras = modeloCarrito.getValueAt(i, 0).toString();
                int cantidad = Integer.parseInt(modeloCarrito.getValueAt(i, 2).toString());
                double precioU = Double.parseDouble(modeloCarrito.getValueAt(i, 3).toString());
                double subtotal = Double.parseDouble(modeloCarrito.getValueAt(i, 4).toString());
                
                Producto p = prodDAO.buscarPorCodigo(codigoBarras);
                
                DetalleVenta detalle = new DetalleVenta(p.getId(), cantidad, precioU, subtotal);
                listaDetalles.add(detalle);
            }

            VentaDAO ventaDAO = new VentaDAO();
            boolean exito = ventaDAO.registrarVentaCompleta(nuevaVenta, listaDetalles);

            if (exito) {
                JOptionPane.showMessageDialog(null, "Venta registrada con éxito.\n\nSu cambio (vuelto) es: C$ " + String.format("%.2f", vuelto));
                
                modeloCarrito.setRowCount(0);
                totalVenta = 0.0;
                lblTotal.setText("Total a Pagar: C$ 0.00");
            } else {
                JOptionPane.showMessageDialog(null, "Ocurrió un error al guardar la venta en la Base de Datos.");
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null, "Por favor, ingrese un monto numérico válido.");
        }
    }
}