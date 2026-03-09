package Modelo;

public class Venta {

    private int idVenta;
    private int idUsuario;
    private double total;

    public Venta(int idUsuario, double total) {
        this.idUsuario = idUsuario;
        this.total = total;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public double getTotal() {
        return total;
    }

}
