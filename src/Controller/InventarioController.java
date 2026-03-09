package Controller;

import java.io.IOException;
import javafx.event.ActionEvent;
import javafx.scene.Node;
import javafx.stage.Stage;

import DAO.ProductoDAO;
import DAO.ProductoDAOImp;
import Modelo.*;
import Util.VentanasPosicion;

import javafx.collections.*;
import javafx.fxml.*;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.net.URL;
import java.util.*;
import java.util.stream.Collectors;

public class InventarioController implements Initializable {

    ProductoDAO dao = new ProductoDAOImp();

    ObservableList<Producto> lista = FXCollections.observableArrayList();

    @FXML
    private TableView<Producto> tablaProductosInventario;

    @FXML
    private TableColumn<Producto, Integer> columID;

    @FXML
    private TableColumn<Producto, String> columNombre;

    @FXML
    private TableColumn<Producto, Double> columCosto;

    @FXML
    private TableColumn<Producto, Integer> columExistencia;

    @FXML
    private TableColumn<Producto, String> columTipo;

    @FXML
    private TextField txtBuscarPorSKU;

    @FXML
    private TextField txtBuscarPorNombre;

    @FXML
    private ComboBox<String> comBoxOrdenarPor;

    @FXML
    private Label labelAbarrotes;
    @FXML
    private Label labelAbarrotesLacteos;
    @FXML
    private Label labelAbarrotesGolosinas;
    @FXML
    private Label labelAbarrotesBebidas;
    @FXML
    private Label labelAbarrotesLimpieza;
    @FXML
    private Label labelAbarrotesHigienePersonal;

    @FXML
    private Label labelMedicamentos;
    @FXML
    private Label labelMedicamentosAntibiotico;
    @FXML
    private Label labelMedicamentosPatente;

    @FXML
    private Label labelInsumosMedicos;

    @Override
    public void initialize(URL url, ResourceBundle rb) {

        columID.setCellValueFactory(new PropertyValueFactory<>("sku"));
        columNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        columCosto.setCellValueFactory(new PropertyValueFactory<>("precio"));
        columExistencia.setCellValueFactory(new PropertyValueFactory<>("existencia"));
        columTipo.setCellValueFactory(new PropertyValueFactory<>("tipo"));

        comBoxOrdenarPor.setItems(FXCollections.observableArrayList("SKU", "Nombre", "Precio"));

        cargarTabla();

        txtBuscarPorSKU.textProperty().addListener((obs, oldVal, newVal) -> filtrar());
        txtBuscarPorNombre.textProperty().addListener((obs, oldVal, newVal) -> filtrar());

        comBoxOrdenarPor.setOnAction(e -> ordenar());
    }

    @FXML
    private void atrasVerInventario(ActionEvent event) throws IOException {
        Stage stageActual = (Stage) ((Node) event.getSource()).getScene().getWindow();
        VentanasPosicion.abrirVentana(stageActual, "/Vista/Dueño.fxml", "Inventario");
    }

    private void cargarTabla() {

        try {

            lista.clear();
            lista.addAll(dao.obtenerProductos());
            tablaProductosInventario.setItems(lista);
            actualizarLabels();

        } catch (Exception e) {

            Alert a = new Alert(Alert.AlertType.ERROR, "Error al cargar los productos");
            a.show();
        }
    }

    private void filtrar() {

        try {

            String skuTexto = txtBuscarPorSKU.getText();
            String nombreTexto = txtBuscarPorNombre.getText().toLowerCase();

            if (!skuTexto.matches("\\d*")) {
                Alert a = new Alert(Alert.AlertType.WARNING, "El SKU solo debe contener números");
                a.show();
                txtBuscarPorSKU.clear();
                return;
            }

            List<Producto> filtrados = dao.obtenerProductos().stream()
                    .filter(p -> {
                        boolean coincideSKU = skuTexto.isEmpty() || String.valueOf(p.getSku()).contains(skuTexto);
                        boolean coincideNombre = nombreTexto.isEmpty() || p.getNombre().toLowerCase().contains(nombreTexto);
                        return coincideSKU && coincideNombre;
                    }).collect(Collectors.toList());

            tablaProductosInventario.setItems(FXCollections.observableArrayList(filtrados));

        } catch (Exception e) {

            Alert a = new Alert(Alert.AlertType.ERROR, "Error al filtrar los productos");
            a.show();
        }
    }

    private void ordenar() {

        try {

            String opcion = comBoxOrdenarPor.getValue();

            if (opcion == null) {
                return;
            }

            Comparator<Producto> comparator = null;

            switch (opcion) {

                case "SKU":
                    comparator = Comparator.comparing(Producto::getSku);
                    break;

                case "Nombre":
                    comparator = Comparator.comparing(Producto::getNombre);
                    break;

                case "Precio":
                    comparator = Comparator.comparing(Producto::getPrecio);
                    break;
            }

            if (comparator != null) {
                FXCollections.sort(lista, comparator);
            }

        } catch (Exception e) {

            Alert a = new Alert(Alert.AlertType.ERROR, "Error al ordenar los productos");
            a.show();
        }
    }

    @FXML
    private void btnEliminarProducto() {

        try {

            Producto seleccionado = tablaProductosInventario.getSelectionModel().getSelectedItem();

            if (seleccionado == null) {
                Alert a = new Alert(Alert.AlertType.WARNING, "Selecciona un producto");
                a.show();
                return;
            }

            dao.eliminarProducto(seleccionado.getSku());
            cargarTabla();

        } catch (Exception e) {

            Alert a = new Alert(Alert.AlertType.ERROR, "Error al eliminar el producto");
            a.show();
        }
    }

    @FXML
    private void actualizarTabla() {

        try {

            cargarTabla();

        } catch (Exception e) {

            Alert a = new Alert(Alert.AlertType.ERROR, "Error al actualizar la tabla");
            a.show();
        }
    }

    private void actualizarLabels() {

        int totalAbarrotes = 0;
        int lacteos = 0;
        int golosinas = 0;
        int bebidas = 0;
        int limpieza = 0;
        int higiene = 0;

        int medicamentos = 0;
        int antibiotico = 0;
        int ventaLibre = 0;
        int vitaminas = 0;

        int insumos = 0;

        for (Producto p : lista) {

            if (p instanceof Abarrote a) {
                totalAbarrotes++;
                String dept = a.getDepartamento();

                if (dept != null) {
                    switch (dept) {

                        case "Lácteos":
                            lacteos++;
                            break;
                        case "Golosinas":
                            golosinas++;
                            break;
                        case "Bebidas":
                            bebidas++;
                            break;
                        case "Limpieza":
                            limpieza++;
                            break;
                        case "Higiene personal":
                            higiene++;
                            break;
                    }
                }
            }

            if (p instanceof Medicamento m) {
                medicamentos++;
                String clas = m.getClasificacion();

                if (clas != null) {
                    switch (clas) {

                        case "Antibiótico":
                            antibiotico++;
                            break;
                        case "Venta libre":
                            ventaLibre++;
                            break;
                        case "Vitaminas":
                            vitaminas++;
                            break;
                    }
                }
            }

            if (p instanceof InsumoMedico) {
                insumos++;
            }
        }

        labelAbarrotes.setText("Abarrotes: " + totalAbarrotes);
        labelAbarrotesLacteos.setText("Lácteos: " + lacteos);
        labelAbarrotesGolosinas.setText("Golosinas: " + golosinas);
        labelAbarrotesBebidas.setText("Bebidas: " + bebidas);
        labelAbarrotesLimpieza.setText("Limpieza: " + limpieza);
        labelAbarrotesHigienePersonal.setText("Higiene Personal: " + higiene);

        labelMedicamentos.setText("Medicamentos: " + medicamentos);
        labelMedicamentosAntibiotico.setText("Antibióticos: " + antibiotico);
        labelMedicamentosPatente.setText("Venta libre: " + ventaLibre);

        labelInsumosMedicos.setText("Insumos Médicos: " + insumos);
    }

    @FXML
    private void eliminarInventario() {

        try {

            Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
            confirmacion.setTitle("Eliminar Inventario");
            confirmacion.setHeaderText(null);
            confirmacion.setContentText("¿Seguro que deseas eliminar todo el inventario?");

            Optional<ButtonType> resultado = confirmacion.showAndWait();

            if (resultado.isPresent() && resultado.get() == ButtonType.OK) {

                dao.eliminarTodoInventario();
                cargarTabla();

                Alert a = new Alert(Alert.AlertType.INFORMATION, "Inventario eliminado correctamente");
                a.show();
            }

        } catch (Exception e) {

            Alert a = new Alert(Alert.AlertType.ERROR, "Error al eliminar el inventario");
            a.show();
        }
    }

}
