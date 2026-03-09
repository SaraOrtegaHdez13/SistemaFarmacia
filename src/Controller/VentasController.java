package Controller;

import DAO.ProductoDAO;
import DAO.ProductoDAOImp;
import Modelo.Producto;
import Util.Conexion;
import Util.VentanasPosicion;
import java.io.IOException;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class VentasController {

    @FXML
    private TextField txtBuscarPorSKUVenta;

    @FXML
    private TextArea txtAreaProducto;

    @FXML
    private TextField txtCantidadAvender;

    @FXML
    private Button btnAgregarVenta;

    @FXML
    private Button btnModificarCantVender;

    @FXML
    private Button btnEliminarProducto;

    @FXML
    private Button btnCancelarVenta;

    @FXML
    private Button btnFinalizarVenta;

    @FXML
    private TableView<Producto> tablaProductosVenta;

    @FXML
    private TableColumn<Producto, Integer> columID;

    @FXML
    private TableColumn<Producto, String> columNombre;

    @FXML
    private TableColumn<Producto, Double> columCosto;

    @FXML
    private TableColumn<Producto, Integer> columCantidad;

    @FXML
    private TableColumn<Producto, Double> columSubTotal;

    @FXML
    private Label txtTotal;

    private ProductoDAO productoDAO = new ProductoDAOImp();
    private ObservableList<Producto> listaProductos = FXCollections.observableArrayList();

    @FXML
    private void initialize() {
        columID.setCellValueFactory(new PropertyValueFactory<>("sku"));
        columNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        columCosto.setCellValueFactory(new PropertyValueFactory<>("precio"));
        columCantidad.setCellValueFactory(new PropertyValueFactory<>("cantidadAVender"));
        columSubTotal.setCellValueFactory(new PropertyValueFactory<>("subTotal"));

        tablaProductosVenta.setItems(listaProductos);

        actualizarTotal();
    }

    @FXML
    private void btnBuscarVenta(ActionEvent event) {

        if (txtBuscarPorSKUVenta.getText().trim().isEmpty()) {
            txtAreaProducto.setText("Ingrese un SKU para buscar");
            return;
        }

        try {

            int sku = Integer.parseInt(txtBuscarPorSKUVenta.getText().trim());

            Producto p = productoDAO.buscarProducto(sku);

            if (p != null) {
                txtAreaProducto.setText(
                        "Nombre: " + p.getNombre() + "\n"
                        + "Precio: $" + p.getPrecio() + "\n"
                        + "Existencia: " + p.getExistencia() + "\n"
                        + "Tipo: " + p.getTipo()
                );
            } else {
                txtAreaProducto.setText("Producto no encontrado");
            }

        } catch (NumberFormatException e) {
            txtAreaProducto.setText("SKU inválido");
        } catch (Exception e) {
            txtAreaProducto.setText("Error al buscar el producto");
        }
    }

    @FXML
    private void btnAgregarVenta(ActionEvent event) {

        if (txtBuscarPorSKUVenta.getText().trim().isEmpty() || txtCantidadAvender.getText().trim().isEmpty()) {
            alert("Debe ingresar SKU y cantidad");
            return;
        }

        try {

            int sku = Integer.parseInt(txtBuscarPorSKUVenta.getText().trim());
            Producto p = productoDAO.buscarProducto(sku);

            if (p == null) {
                alert("Producto no encontrado");
                return;
            }

            int cantidad = Integer.parseInt(txtCantidadAvender.getText().trim());

            if (cantidad <= 0) {
                alert("La cantidad debe ser mayor a 0");
                return;
            }

            if (cantidad > p.getExistencia()) {
                alert("La cantidad excede el stock disponible");
                return;
            }

            boolean encontrado = false;

            for (Producto prod : listaProductos) {

                if (prod.getSku() == p.getSku()) {

                    int nuevaCantidad = prod.getCantidadAVender() + cantidad;

                    if (nuevaCantidad > p.getExistencia()) {
                        alert("La cantidad total excede el stock disponible");
                        return;
                    }

                    prod.setCantidadAVender(nuevaCantidad);
                    prod.setSubTotal(nuevaCantidad * prod.getPrecio());

                    tablaProductosVenta.refresh();
                    encontrado = true;
                    break;
                }
            }

            if (!encontrado) {

                p.setCantidadAVender(cantidad);
                p.setSubTotal(cantidad * p.getPrecio());

                listaProductos.add(p);
            }

            actualizarTotal();
            limpiarCampos();

        } catch (NumberFormatException e) {
            alert("Cantidad o SKU inválido");
        } catch (Exception e) {
            alert("Error al agregar el producto a la venta");
        }
    }

    @FXML
    private void btnModificarCantVender(ActionEvent event) {

        Producto seleccionado = tablaProductosVenta.getSelectionModel().getSelectedItem();

        if (seleccionado == null) {
            alert("Selecciona un producto para modificar");
            return;
        }

        TextInputDialog dialog = new TextInputDialog(String.valueOf(seleccionado.getCantidadAVender()));
        dialog.setTitle("Modificar cantidad");
        dialog.setHeaderText("Modificar cantidad de " + seleccionado.getNombre());
        dialog.setContentText("Nueva cantidad:");

        dialog.showAndWait().ifPresent(input -> {

            try {

                int nuevaCantidad = Integer.parseInt(input);

                if (nuevaCantidad <= 0 || nuevaCantidad > seleccionado.getExistencia()) {
                    alert("Cantidad inválida o excede el stock");
                    return;
                }

                seleccionado.setCantidadAVender(nuevaCantidad);
                seleccionado.setSubTotal(nuevaCantidad * seleccionado.getPrecio());

                tablaProductosVenta.refresh();
                actualizarTotal();

            } catch (NumberFormatException e) {
                alert("Cantidad inválida");
            }
        });
    }

    @FXML
    private void btnEliminarProducto(ActionEvent event) {

        Producto seleccionado = tablaProductosVenta.getSelectionModel().getSelectedItem();

        if (seleccionado != null) {

            listaProductos.remove(seleccionado);
            actualizarTotal();

        } else {

            alert("Selecciona un producto para eliminar");
        }
    }

    @FXML
    private void btnCancelarVenta(ActionEvent event) {

        listaProductos.clear();
        actualizarTotal();
        limpiarCampos();
    }

    @FXML
    private void btnFinalizarVenta(ActionEvent event) {

        if (listaProductos.isEmpty()) {
            alert("No hay productos en la venta");
            return;
        }

        int idUsuario = VentanasPosicion.getIdUsuarioLogueado();

        if (idUsuario <= 0) {
            alert("Usuario no válido para registrar la venta");
            return;
        }

        double total = 0;

        for (Producto p : listaProductos) {
            total += p.getSubTotal();
        }

        try (Connection conn = Conexion.getConnection()) {

            conn.setAutoCommit(false);

            String sqlVenta = "INSERT INTO ventas(fecha, id_usuario, total) VALUES(NOW(), ?, ?)";

            PreparedStatement psVenta = conn.prepareStatement(sqlVenta, Statement.RETURN_GENERATED_KEYS);
            psVenta.setInt(1, idUsuario);
            psVenta.setDouble(2, total);
            psVenta.executeUpdate();

            ResultSet rs = psVenta.getGeneratedKeys();

            int idVenta = 0;

            if (rs.next()) {
                idVenta = rs.getInt(1);
            }

            String sqlDetalle = "INSERT INTO detalle_venta(id_venta, sku, cantidad, precio, subtotal) VALUES (?, ?, ?, ?, ?)";
            String sqlStock = "UPDATE productos SET existencia = existencia - ? WHERE sku = ?";

            for (Producto p : listaProductos) {

                PreparedStatement psDetalle = conn.prepareStatement(sqlDetalle);
                psDetalle.setInt(1, idVenta);
                psDetalle.setInt(2, p.getSku());
                psDetalle.setInt(3, p.getCantidadAVender());
                psDetalle.setDouble(4, p.getPrecio());
                psDetalle.setDouble(5, p.getSubTotal());
                psDetalle.executeUpdate();

                PreparedStatement psStock = conn.prepareStatement(sqlStock);
                psStock.setInt(1, p.getCantidadAVender());
                psStock.setInt(2, p.getSku());
                psStock.executeUpdate();
            }

            conn.commit();

            alert("Venta registrada con éxito");

            listaProductos.clear();
            actualizarTotal();
            limpiarCampos();

        } catch (SQLException e) {

            e.printStackTrace();
            alert("Error al registrar la venta. Revisa la base de datos.");

        } catch (Exception e) {

            alert("Ocurrió un error inesperado al finalizar la venta");
        }
    }

    private void actualizarTotal() {

        double total = 0;

        for (Producto p : listaProductos) {
            total += p.getSubTotal();
        }

        txtTotal.setText("TOTAL: $" + String.format("%.2f", total));
    }

    private void limpiarCampos() {

        txtBuscarPorSKUVenta.clear();
        txtCantidadAvender.clear();
        txtAreaProducto.clear();
    }

    private void alert(String mensaje) {

        Alert a = new Alert(Alert.AlertType.WARNING);
        a.setHeaderText(null);
        a.setContentText(mensaje);
        a.showAndWait();
    }

    @FXML
    private void btnAtrasVenta(ActionEvent event) throws IOException {

        Stage stageActual = (Stage) ((Node) event.getSource()).getScene().getWindow();
        VentanasPosicion.abrirVentana(stageActual, "/Vista/Login.fxml", "Inventario");
    }
}
