package modelos;

public class Venta {
    private int idVenta;
    private int idCliente;
    private int idUsuario;
    private double total;
    private double montoPagado;

    public Venta(int idVenta, int idCliente, int idUsuario, double total, double montoPagado) {
        this.idVenta = idVenta;
        this.idCliente = idCliente;
        this.idUsuario = idUsuario;
        this.total = total;
        this.montoPagado = montoPagado;
    }

    public int getIdVenta() { return idVenta; }
    public int getIdCliente() { return idCliente; }
    public int getIdUsuario() { return idUsuario; }
    public double getTotal() { return total; }
    public double getMontoPagado() { return montoPagado; }
}