package DAO;

import Modelo.DetalleVenta;
import Modelo.Venta;

public interface VentaDAO {

    int registrarVenta(Venta venta);

    void registrarDetalle(DetalleVenta detalle);

    void descontarStock(int sku,int cantidad);

}