package dao;

import config.Conexion;
import modelos.DetalleVenta;
import modelos.Venta;
import java.sql.*;
import java.util.List;
import javax.swing.JOptionPane;

public class VentaDAO {

    public boolean registrarVentaCompleta(Venta venta, List<DetalleVenta> listaDetalles) {
        Connection con = null;
        try {
            con = Conexion.getConexion();
            con.setAutoCommit(false); 

            String sqlVenta = "INSERT INTO Ventas (id_cliente, id_usuario, total, monto_pagado) VALUES (?, ?, ?, ?)";
            PreparedStatement psVenta = con.prepareStatement(sqlVenta, Statement.RETURN_GENERATED_KEYS);
            psVenta.setInt(1, venta.getIdCliente());
            psVenta.setInt(2, venta.getIdUsuario());
            psVenta.setDouble(3, venta.getTotal());
            psVenta.setDouble(4, venta.getMontoPagado());
            psVenta.executeUpdate();

            ResultSet rs = psVenta.getGeneratedKeys();
            int idVentaGenerada = 0;
            if (rs.next()) {
                idVentaGenerada = rs.getInt(1);
            }

            String sqlDetalle = "INSERT INTO Detalle_Ventas (id_venta, id_producto, cantidad, precio_unitario, subtotal) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement psDetalle = con.prepareStatement(sqlDetalle);

            String sqlStock = "UPDATE Productos SET stock_actual = stock_actual - ? WHERE id_producto = ?";
            PreparedStatement psStock = con.prepareStatement(sqlStock);

            for (DetalleVenta detalle : listaDetalles) {
                psDetalle.setInt(1, idVentaGenerada);
                psDetalle.setInt(2, detalle.getIdProducto());
                psDetalle.setInt(3, detalle.getCantidad());
                psDetalle.setDouble(4, detalle.getPrecioUnitario());
                psDetalle.setDouble(5, detalle.getSubtotal());
                psDetalle.executeUpdate();

                psStock.setInt(1, detalle.getCantidad());
                psStock.setInt(2, detalle.getIdProducto());
                psStock.executeUpdate();
            }

            con.commit(); 
            return true;

        } catch (SQLException e) {
            try {
                if (con != null) con.rollback(); 
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(null, "Error fatal en rollback: " + ex.getMessage(), "Error Crítico", JOptionPane.ERROR_MESSAGE);
            }
            JOptionPane.showMessageDialog(null, "Error al registrar venta: " + e.getMessage(), "Error BD", JOptionPane.ERROR_MESSAGE);
            return false;
        } finally {
            try {
                if (con != null) con.close();
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(null, "Error cerrando conexión: " + e.getMessage(), "Error BD", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}