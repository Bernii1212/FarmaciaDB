package modelos;

public class Producto {
    private int id;
    private String codigoBarras;
    private String nombre;
    private int idCategoria;
    private String presentacion; 
    private double precioCompra;
    private double precioVenta;  
    private int stockActual;
    private int stockMinimo;

    public Producto(int id, String codigoBarras, String nombre, int idCategoria, 
                    String presentacion, double precioCompra, double precioVenta, 
                    int stockActual, int stockMinimo) {
        this.id = id;
        this.codigoBarras = codigoBarras;
        this.nombre = nombre;
        this.idCategoria = idCategoria;
        this.presentacion = presentacion;
        this.precioCompra = precioCompra;
        this.precioVenta = precioVenta;
        this.stockActual = stockActual;
        this.stockMinimo = stockMinimo;
    }

    public int getId() { return id; }
    public String getCodigoBarras() { return codigoBarras; }
    public String getNombre() { return nombre; }
    public int getIdCategoria() { return idCategoria; }
    public String getPresentacion() { return presentacion; }
    public double getPrecioCompra() { return precioCompra; }
    public double getPrecioVenta() { return precioVenta; }
    public int getStockActual() { return stockActual; }
    public int getStockMinimo() { return stockMinimo; }
}