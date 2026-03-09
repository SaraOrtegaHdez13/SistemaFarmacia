package Modelo;

public class Medicamento extends Producto {

    private String componente;
    private String laboratorio;
    private String clasificacion;

    public Medicamento(int sku, String nombre, double precio, int existencia, String tipo,
            String componente, String laboratorio, String clasificacion) {
        super(sku, nombre, precio, existencia, tipo);
        this.componente = componente;
        this.laboratorio = laboratorio;
        this.clasificacion = clasificacion; 
    }

    public String getComponente() {
        return componente;
    }

    public String getLaboratorio() {
        return laboratorio;
    }

    public String getClasificacion() {
        return clasificacion;
    }

    public void setComponente(String componente) {
        this.componente = componente;
    }

    public void setLaboratorio(String laboratorio) {
        this.laboratorio = laboratorio;
    }

    public void setClasificacion(String clasificacion) {
        this.clasificacion = clasificacion;
    }
}
