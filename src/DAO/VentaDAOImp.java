package DAO;

import Modelo.DetalleVenta;
import Modelo.Venta;
import java.sql.Connection;
import java.sql.CallableStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import Util.Conexion;

public class VentaDAOImp implements VentaDAO {

    @Override
    public int registrarVenta(Venta venta) {

        int idVenta = 0;

        try (Connection conn = Conexion.getConnection(); CallableStatement cs = conn.prepareCall("{CALL registrarVenta(?,?)}")) {

            cs.setInt(1, venta.getIdUsuario());
            cs.setDouble(2, venta.getTotal());

            try (ResultSet rs = cs.executeQuery()) {

                if (rs.next()) {
                    idVenta = rs.getInt("idVenta");
                }

            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return idVenta;
    }

    @Override
    public void registrarDetalle(DetalleVenta detalle) {

        try (Connection conn = Conexion.getConnection(); CallableStatement cs = conn.prepareCall("{CALL registrarDetalleVenta(?,?,?,?,?)}")) {

            cs.setInt(1, detalle.getIdVenta());
            cs.setInt(2, detalle.getSku());
            cs.setInt(3, detalle.getCantidad());
            cs.setDouble(4, detalle.getPrecio());
            cs.setDouble(5, detalle.getSubtotal());

            cs.execute();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void descontarStock(int sku, int cantidad) {

        try (Connection conn = Conexion.getConnection(); CallableStatement cs = conn.prepareCall("{CALL descontarStock(?,?)}")) {

            cs.setInt(1, sku);
            cs.setInt(2, cantidad);

            cs.execute();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
