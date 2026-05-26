package vistas;

import dao.ProductoDAO;
import modelos.Producto;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class InventarioView extends JFrame {
    
    private static final long serialVersionUID = 1L;
    
    private JTable tabla;
    private DefaultTableModel modelo;

    public InventarioView() {
        setTitle("Gestión de Inventario");
        setSize(900, 600);
        setMinimumSize(new Dimension(900, 600));
        setLocationRelativeTo(null); 
        setLayout(new BorderLayout());

        modelo = new DefaultTableModel(new Object[]{"Código", "Medicamento", "Presentación", "Precio Venta", "Stock Actual"}, 0);
        tabla = new JTable(modelo);
        add(new JScrollPane(tabla), BorderLayout.CENTER);

        cargarDatos();
    }

    private void cargarDatos() {
        ProductoDAO dao = new ProductoDAO();
        List<Producto> productos = dao.listarProductos(); 
        
        for (Producto p : productos) {
            modelo.addRow(new Object[]{
                p.getCodigoBarras(),
                p.getNombre(),
                p.getPresentacion(),
                "C$ " + p.getPrecioVenta(),
                p.getStockActual()
            });
        }
    }
}