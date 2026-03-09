package Modelo;

public class Abarrote extends Producto {

    private String marca;
    private String departamento;

    public Abarrote(int sku, String nombre, double precio, int existencia, String tipo,
            String marca, String departamento) {
        super(sku, nombre, precio, existencia, tipo);
        this.marca = marca;
        this.departamento = departamento;
    }

    public String getMarca() {
        return marca;
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }
}
