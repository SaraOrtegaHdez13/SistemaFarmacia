package Modelo;

public class DetalleVenta {

    private int idVenta;
    private int sku;
    private int cantidad;
    private double precio;
    private double subtotal;

    public DetalleVenta(int idVenta, int sku, int cantidad, double precio, double subtotal) {
        this.idVenta = idVenta;
        this.sku = sku;
        this.cantidad = cantidad;
        this.precio = precio;
        this.subtotal = subtotal;
    }

    public int getIdVenta() {
        return idVenta;
    }

    public int getSku() {
        return sku;
    }

    public int getCantidad() {
        return cantidad;
    }

    public double getPrecio() {
        return precio;
    }

    public double getSubtotal() {
        return subtotal;
    }
}
