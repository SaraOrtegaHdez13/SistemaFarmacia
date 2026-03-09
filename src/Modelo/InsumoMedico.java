package Modelo;

public class InsumoMedico extends Producto {

    private String marca;
    private String clasificacion;

    public InsumoMedico(int sku, String nombre, double precio, int existencia, String tipo,
            String marca, String clasificacion) {
        super(sku, nombre, precio, existencia, tipo);
        this.marca = marca;
        this.clasificacion = clasificacion;
    }

    public String getMarca() {
        return marca;
    }

    public String getClasificacion() {
        return clasificacion;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public void setClasificacion(String clasificacion) {
        this.clasificacion = clasificacion;
    }
}
