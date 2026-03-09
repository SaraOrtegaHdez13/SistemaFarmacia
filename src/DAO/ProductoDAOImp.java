package DAO;

import Modelo.Producto;
import Modelo.Medicamento;
import Modelo.InsumoMedico;
import Modelo.Abarrote;
import Util.Conexion;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import javafx.scene.control.Alert;

public class ProductoDAOImp implements ProductoDAO {

    @Override
    public boolean agregarProducto(Producto p) {

        // VALIDACIÓN SKU DUPLICADO
        if (existeSKU(p.getSku())) {

            Alert alerta = new Alert(Alert.AlertType.ERROR);
            alerta.setTitle("Error al agregar producto");
            alerta.setHeaderText(null);
            alerta.setContentText("El SKU ya existe, por lo tanto no se pudo agregar el producto.");
            alerta.showAndWait();

            return false;
        }

        try (Connection conn = Conexion.getConnection(); CallableStatement cs = conn.prepareCall("{call agregarProducto(?,?,?,?,?,?,?,?,?,?)}")) {

            cs.setInt(1, p.getSku());
            cs.setString(2, p.getNombre());
            cs.setDouble(3, p.getPrecio());
            cs.setInt(4, p.getExistencia());
            cs.setString(5, p.getTipo());

            if (p instanceof Medicamento m) {

                cs.setString(6, m.getComponente());
                cs.setString(7, m.getLaboratorio());
                cs.setString(8, m.getClasificacion());
                cs.setString(9, null);
                cs.setString(10, null);

            } else if (p instanceof Abarrote a) {

                cs.setString(6, null);
                cs.setString(7, null);
                cs.setString(8, null);
                cs.setString(9, a.getMarca());
                cs.setString(10, a.getDepartamento());

            } else if (p instanceof InsumoMedico i) {

                cs.setString(6, null);
                cs.setString(7, null);
                cs.setString(8, i.getClasificacion());
                cs.setString(9, i.getMarca());
                cs.setString(10, null);

            }

            return cs.executeUpdate() > 0;

        } catch (SQLException e) {

            Alert alerta = new Alert(Alert.AlertType.ERROR);
            alerta.setTitle("Error de base de datos");
            alerta.setHeaderText(null);
            alerta.setContentText("Ocurrió un error al intentar agregar el producto.");
            alerta.showAndWait();

            e.printStackTrace();
            return false;
        }
    }

    // VALIDAR SI EL SKU YA EXISTE
    public boolean existeSKU(int sku) {

        String sql = "SELECT sku FROM productos WHERE sku=?";

        try (Connection conn = Conexion.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, sku);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return true;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    @Override
    public boolean modificarProducto(Producto p) {

        try (Connection conn = Conexion.getConnection(); CallableStatement cs = conn.prepareCall("{call modificarProducto(?,?,?,?,?,?,?,?,?)}")) {

            cs.setInt(1, p.getSku());
            cs.setString(2, p.getNombre());
            cs.setDouble(3, p.getPrecio());
            cs.setInt(4, p.getExistencia());

            if (p instanceof Medicamento m) {

                cs.setString(5, m.getComponente());
                cs.setString(6, m.getLaboratorio());
                cs.setString(7, m.getClasificacion());
                cs.setString(8, null);
                cs.setString(9, null);

            } else if (p instanceof Abarrote a) {

                cs.setString(5, null);
                cs.setString(6, null);
                cs.setString(7, null);
                cs.setString(8, a.getMarca());
                cs.setString(9, a.getDepartamento());

            } else if (p instanceof InsumoMedico i) {

                cs.setString(5, null);
                cs.setString(6, null);
                cs.setString(7, i.getClasificacion());
                cs.setString(8, i.getMarca());
                cs.setString(9, null);

            }

            return cs.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean eliminarProducto(int sku) {

        try (Connection conn = Conexion.getConnection(); CallableStatement cs = conn.prepareCall("{call eliminarProducto(?)}")) {

            cs.setInt(1, sku);

            return cs.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public Producto buscarProducto(int sku) {

        Producto p = null;

        try (Connection conn = Conexion.getConnection()) {

            String sql = "SELECT * FROM productos WHERE sku=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, sku);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                String tipo = rs.getString("tipo");

                switch (tipo) {

                    case "Medicamento":

                        ps = conn.prepareStatement("SELECT * FROM medicamentos WHERE sku=?");
                        ps.setInt(1, sku);
                        ResultSet rsM = ps.executeQuery();

                        if (rsM.next()) {
                            p = new Medicamento(
                                    rs.getInt("sku"),
                                    rs.getString("nombre"),
                                    rs.getDouble("precio"),
                                    rs.getInt("existencia"),
                                    tipo,
                                    rsM.getString("componente"),
                                    rsM.getString("laboratorio"),
                                    rsM.getString("clasificacion")
                            );
                        }
                        break;

                    case "Insumo Medico":

                        ps = conn.prepareStatement("SELECT * FROM insumos_medicos WHERE sku=?");
                        ps.setInt(1, sku);
                        ResultSet rsI = ps.executeQuery();

                        if (rsI.next()) {
                            p = new InsumoMedico(
                                    rs.getInt("sku"),
                                    rs.getString("nombre"),
                                    rs.getDouble("precio"),
                                    rs.getInt("existencia"),
                                    tipo,
                                    rsI.getString("marca"),
                                    rsI.getString("clasificacion")
                            );
                        }
                        break;

                    case "Abarrote":

                        ps = conn.prepareStatement("SELECT * FROM abarrotes WHERE sku=?");
                        ps.setInt(1, sku);
                        ResultSet rsA = ps.executeQuery();

                        if (rsA.next()) {
                            p = new Abarrote(
                                    rs.getInt("sku"),
                                    rs.getString("nombre"),
                                    rs.getDouble("precio"),
                                    rs.getInt("existencia"),
                                    tipo,
                                    rsA.getString("marca"),
                                    rsA.getString("departamento")
                            );
                        }
                        break;
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return p;
    }

    @Override
    public List<Producto> obtenerProductos() {

        List<Producto> lista = new ArrayList<>();

        try (Connection conn = Conexion.getConnection(); CallableStatement cs = conn.prepareCall("{call obtenerProductos()}"); ResultSet rs = cs.executeQuery()) {

            while (rs.next()) {

                int sku = rs.getInt("sku");
                String nombre = rs.getString("nombre");
                double precio = rs.getDouble("precio");
                int existencia = rs.getInt("existencia");
                String tipo = rs.getString("tipo");

                Producto p = null;

                switch (tipo) {

                    case "Medicamento":

                        p = new Medicamento(
                                sku,
                                nombre,
                                precio,
                                existencia,
                                tipo,
                                rs.getString("componente"),
                                rs.getString("laboratorio"),
                                rs.getString("clasificacion_med")
                        );
                        break;

                    case "Abarrote":

                        p = new Abarrote(
                                sku,
                                nombre,
                                precio,
                                existencia,
                                tipo,
                                rs.getString("marca_abarrote"),
                                rs.getString("departamento")
                        );
                        break;

                    case "Insumo Medico":

                        p = new InsumoMedico(
                                sku,
                                nombre,
                                precio,
                                existencia,
                                tipo,
                                rs.getString("marca_insumo"),
                                rs.getString("clasificacion_insumo")
                        );
                        break;
                }

                if (p != null) {
                    lista.add(p);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }

    @Override
    public boolean eliminarTodoInventario() {

        String sql = "UPDATE productos SET activo = FALSE";

        try (Connection conn = Conexion.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
