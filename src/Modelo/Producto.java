package Modelo;

public class Producto {

    protected int sku;
    protected String nombre;
    protected double precio;
    protected int existencia;
    protected String tipo;

    private int cantidadAVender; 
    private double subTotal;

    public Producto() {
    }

    public Producto(int sku, String nombre, double precio, int existencia, String tipo) {
        this.sku = sku;
        this.nombre = nombre;
        this.precio = precio;
        this.existencia = existencia;
        this.tipo = tipo;
        this.cantidadAVender = 0;
        this.subTotal = 0;
    }

    public int getSku() {
        return sku;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public int getExistencia() {
        return existencia;
    }

    public String getTipo() {
        return tipo;
    }

    public void setSku(int sku) {
        this.sku = sku;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public void setExistencia(int existencia) {
        this.existencia = existencia;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public int getCantidadAVender() {
        return cantidadAVender;
    }

    public void setCantidadAVender(int cantidadAVender) {
        this.cantidadAVender = cantidadAVender;
    }

    public double getSubTotal() {
        return subTotal;
    }

    public void setSubTotal(double subTotal) {
        this.subTotal = subTotal;
    }

}
