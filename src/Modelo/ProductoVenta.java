package Modelo;

public class ProductoVenta {

    private int id;
    private String nombre;
    private double costo;
    private int cantidad;
    private double subtotal;

    public ProductoVenta(int id, String nombre, double costo, int cantidad) {
        this.id = id;
        this.nombre = nombre;
        this.costo = costo;
        this.cantidad = cantidad;
        this.subtotal = costo * cantidad;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public double getCosto() {
        return costo;
    }

    public int getCantidad() {
        return cantidad;
    }

    public double getSubtotal() {
        return subtotal;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
        this.subtotal = costo * cantidad;
    }
}
