package dao;

import config.Conexion;
import modelos.Producto;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

public class ProductoDAO {

    public boolean registrarProducto(Producto p) {
        String sql = "INSERT INTO Productos (codigo_barras, nombre, id_categoria, presentacion, precio_compra, precio_venta, stock_actual, stock_minimo) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, p.getCodigoBarras());
            ps.setString(2, p.getNombre());
            ps.setInt(3, p.getIdCategoria());
            ps.setString(4, p.getPresentacion());
            ps.setDouble(5, p.getPrecioCompra());
            ps.setDouble(6, p.getPrecioVenta());
            ps.setInt(7, p.getStockActual());
            ps.setInt(8, p.getStockMinimo());
            
            ps.execute();
            return true;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al registrar producto: " + e.getMessage(), "Error BD", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }

    public List<Producto> listarProductos() {
        List<Producto> lista = new ArrayList<>();
        String sql = "SELECT * FROM Productos WHERE estado = 1";
        
        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                Producto p = new Producto(
                    rs.getInt("id_producto"),
                    rs.getString("codigo_barras"),
                    rs.getString("nombre"),
                    rs.getInt("id_categoria"),
                    rs.getString("presentacion"),
                    rs.getDouble("precio_compra"),
                    rs.getDouble("precio_venta"),
                    rs.getInt("stock_actual"),
                    rs.getInt("stock_minimo")
                );
                lista.add(p);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al listar productos: " + e.getMessage(), "Error BD", JOptionPane.ERROR_MESSAGE);
        }
        return lista;
    }

    public boolean actualizarProducto(Producto p) {
        String sql = "UPDATE Productos SET codigo_barras=?, nombre=?, id_categoria=?, presentacion=?, precio_compra=?, precio_venta=?, stock_minimo=? WHERE id_producto=?";
        
        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, p.getCodigoBarras());
            ps.setString(2, p.getNombre());
            ps.setInt(3, p.getIdCategoria());
            ps.setString(4, p.getPresentacion());
            ps.setDouble(5, p.getPrecioCompra());
            ps.setDouble(6, p.getPrecioVenta());
            ps.setInt(7, p.getStockMinimo());
            ps.setInt(8, p.getId()); 
            
            ps.execute();
            return true;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al actualizar producto: " + e.getMessage(), "Error BD", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }

    public boolean eliminarProducto(int idProducto) {
        String sql = "UPDATE Productos SET estado = 0 WHERE id_producto = ?";
        
        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setInt(1, idProducto);
            ps.execute();
            return true;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al eliminar producto: " + e.getMessage(), "Error BD", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }

    public Producto buscarPorCodigo(String codigo) {
        Producto p = null;
        String sql = "SELECT * FROM Productos WHERE codigo_barras = ? AND estado = 1";
        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, codigo);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    p = new Producto(rs.getInt("id_producto"), rs.getString("codigo_barras"),
                        rs.getString("nombre"), rs.getInt("id_categoria"), rs.getString("presentacion"),
                        rs.getDouble("precio_compra"), rs.getDouble("precio_venta"),
                        rs.getInt("stock_actual"), rs.getInt("stock_minimo"));
                }
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al buscar por código: " + e.getMessage(), "Error BD", JOptionPane.ERROR_MESSAGE);
        }
        return p;
    }

    public Producto buscarPorNombre(String nombre) {
        Producto p = null;
        String sql = "SELECT * FROM Productos WHERE nombre LIKE ? AND estado = 1";
        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, "%" + nombre + "%"); 
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    p = new Producto(rs.getInt("id_producto"), rs.getString("codigo_barras"),
                        rs.getString("nombre"), rs.getInt("id_categoria"), rs.getString("presentacion"),
                        rs.getDouble("precio_compra"), rs.getDouble("precio_venta"),
                        rs.getInt("stock_actual"), rs.getInt("stock_minimo"));
                }
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al buscar por nombre: " + e.getMessage(), "Error BD", JOptionPane.ERROR_MESSAGE);
        }
        return p;
    }
}