package Controller;

import DAO.ProductoDAO;
import DAO.ProductoDAOImp;
import Modelo.*;
import Util.VentanasPosicion;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

import javafx.collections.*;
import javafx.event.ActionEvent;
import javafx.fxml.*;
import javafx.scene.*;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class AdministracionDeProductosController implements Initializable {

    ProductoDAO dao = new ProductoDAOImp();

    ObservableList<Producto> lista = FXCollections.observableArrayList();

    @FXML
    private TableView<Producto> tablaProductos;
    @FXML
    private TableColumn<Producto, Integer> columID;
    @FXML
    private TableColumn<Producto, String> columNombre;
    @FXML
    private TableColumn<Producto, Double> columContraseña;
    @FXML
    private TableColumn<Producto, Integer> columExistencia;
    @FXML
    private TableColumn<Producto, String> columTipo;

    @FXML
    private ComboBox<String> combTipoAgregar;

    @FXML
    private AnchorPane APEliminar;
    @FXML
    private AnchorPane APModificar;
    @FXML
    private AnchorPane APAgregarProducto;

    @FXML
    private Pane editarMedicamento;
    @FXML
    private Pane editarInsumosMedicos;
    @FXML
    private Pane editarAbarrotes;

    @FXML
    private Pane P_AtributosMedicamento;
    @FXML
    private Pane P_AtributosInsumosMedicos;
    @FXML
    private Pane P_AtributosAbarrotes;

    @FXML
    private TextField txtIDEliminar;

    @FXML
    private TextField txtIDModificar;
    @FXML
    private TextField txtNuevoNombre;
    @FXML
    private TextField txtNuevoCosto;
    @FXML
    private TextField txtNuevaExistencia;

    @FXML
    private TextField txtIDAgregar;
    @FXML
    private TextField txtNombreAgregar;
    @FXML
    private TextField txtCostoAgregar;
    @FXML
    private TextField txtExistenciaAgregar;

    @FXML
    private ComboBox<String> comBoxClasifMed;
    @FXML
    private ComboBox<String> comBoxAgregarClasifInsumo;
    @FXML
    private ComboBox<String> comBoxAgregarDepartAbarrote;

    @FXML
    private ComboBox<String> comBoxModClasif;
    @FXML
    private ComboBox<String> comBoxModClasifInsumo;
    @FXML
    private ComboBox<String> comBoxDepartAba;

    @FXML
    private TextField txtAgregarMarcaAbarrote;
    @FXML
    private TextField txtAgregarMarcaInsumo;
    @FXML
    private TextField txtAgregarComponente;
    @FXML
    private TextField txtAgregarLab;

    @FXML
    private TextField txtComponenteModificar;
    @FXML
    private TextField txtModificarLab;
    @FXML
    private TextField txtModfAbarrote;
    @FXML
    private TextField txtModMarca;

    @Override
    public void initialize(URL url, ResourceBundle rb) {

        columID.setCellValueFactory(new PropertyValueFactory<>("sku"));
        columNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        columContraseña.setCellValueFactory(new PropertyValueFactory<>("precio"));
        columExistencia.setCellValueFactory(new PropertyValueFactory<>("existencia"));
        columTipo.setCellValueFactory(new PropertyValueFactory<>("tipo"));

        combTipoAgregar.setItems(FXCollections.observableArrayList("Medicamento", "Insumo Medico", "Abarrote"));
        comBoxClasifMed.setItems(FXCollections.observableArrayList("Venta libre", "Antibiótico", "Vitaminas"));
        comBoxAgregarClasifInsumo.setItems(FXCollections.observableArrayList("Desechable", "Equipamiento"));
        comBoxAgregarDepartAbarrote.setItems(FXCollections.observableArrayList("Lácteos", "Golosinas", "Bebidas", "Limpieza", "Higiene personal"));
        comBoxModClasif.setItems(FXCollections.observableArrayList("Venta libre", "Antibiótico", "Vitaminas"));
        comBoxModClasifInsumo.setItems(FXCollections.observableArrayList("Desechable", "Equipamiento"));
        comBoxDepartAba.setItems(FXCollections.observableArrayList("Lácteos", "Golosinas", "Bebidas", "Limpieza", "Higiene personal"));

        combTipoAgregar.setOnAction(e -> mostrarPaneAgregar());

        ocultarSubPanes();
        cargarTabla();
    }

    private void cargarTabla() {
        lista.clear();
        lista.addAll(dao.obtenerProductos());
        tablaProductos.setItems(lista);
    }

    private void mostrarAlerta(String titulo, String mensaje) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }

    private void limpiarCamposAgregar() {

        txtIDAgregar.clear();
        txtNombreAgregar.clear();
        txtCostoAgregar.clear();
        txtExistenciaAgregar.clear();

        txtAgregarComponente.clear();
        txtAgregarLab.clear();
        txtAgregarMarcaInsumo.clear();
        txtAgregarMarcaAbarrote.clear();

        combTipoAgregar.setValue(null);
        comBoxClasifMed.setValue(null);
        comBoxAgregarClasifInsumo.setValue(null);
        comBoxAgregarDepartAbarrote.setValue(null);
    }

    private void ocultarSubPanes() {
        P_AtributosMedicamento.setVisible(false);
        P_AtributosInsumosMedicos.setVisible(false);
        P_AtributosAbarrotes.setVisible(false);

        editarMedicamento.setVisible(false);
        editarInsumosMedicos.setVisible(false);
        editarAbarrotes.setVisible(false);
    }

    private void ocultarPanes() {
        APEliminar.setVisible(false);
        APModificar.setVisible(false);
        APAgregarProducto.setVisible(false);
    }

    private void mostrarPaneAgregar() {
        ocultarSubPanes();
        String tipo = combTipoAgregar.getValue();

        if (tipo == null) {
            return;
        }

        switch (tipo) {
            case "Medicamento":
                P_AtributosMedicamento.setVisible(true);
                break;

            case "Insumo Medico":
                P_AtributosInsumosMedicos.setVisible(true);
                break;

            case "Abarrote":
                P_AtributosAbarrotes.setVisible(true);
                break;
        }
    }

    @FXML
    private void mostrarAgregar() {
        ocultarPanes();
        APAgregarProducto.setVisible(true);
    }

    @FXML
    private void mostrarEliminar() {
        ocultarPanes();
        APEliminar.setVisible(true);
    }

    @FXML
    private void mostrarModificar() {
        ocultarPanes();
        APModificar.setVisible(true);
    }

    @FXML
    private void eliminarProducto(ActionEvent event) {

        try {

            if (txtIDEliminar.getText().isEmpty()) {
                mostrarAlerta("Error", "Ingrese el ID del producto");
                return;
            }

            int id = Integer.parseInt(txtIDEliminar.getText());
            boolean exito = dao.eliminarProducto(id);

            if (exito) {
                cargarTabla();
                txtIDEliminar.clear();
                mostrarAlerta("Eliminar", "Producto eliminado correctamente");

            } else {
                mostrarAlerta("Error", "No se pudo eliminar el producto");
            }

        } catch (NumberFormatException e) {
            mostrarAlerta("Error", "El ID debe ser numérico");
        }
    }

    @FXML
    public void buscarIDEditar() {

        try {

            if (txtIDModificar.getText().isEmpty()) {
                mostrarAlerta("Error", "Ingrese el ID del producto");
                return;
            }

            int id = Integer.parseInt(txtIDModificar.getText());
            Producto producto = dao.buscarProducto(id);

            if (producto != null) {

                txtNuevoNombre.setText(producto.getNombre());
                txtNuevoCosto.setText(String.valueOf(producto.getPrecio()));
                txtNuevaExistencia.setText(String.valueOf(producto.getExistencia()));
                ocultarSubPanes();

                switch (producto.getTipo()) {

                    case "Medicamento":
                        editarMedicamento.setVisible(true);
                        Medicamento m = (Medicamento) producto;

                        txtComponenteModificar.setText(m.getComponente());
                        txtModificarLab.setText(m.getLaboratorio());
                        comBoxModClasif.setValue(m.getClasificacion());
                        break;

                    case "Abarrote":
                        editarAbarrotes.setVisible(true);
                        Abarrote a = (Abarrote) producto;

                        txtModfAbarrote.setText(a.getMarca());
                        comBoxDepartAba.setValue(a.getDepartamento());
                        break;

                    case "Insumo Medico":
                        editarInsumosMedicos.setVisible(true);
                        InsumoMedico i = (InsumoMedico) producto;

                        txtModMarca.setText(i.getMarca());
                        comBoxModClasifInsumo.setValue(i.getClasificacion());
                        break;
                }

            } else {
                mostrarAlerta("Error", "Producto no encontrado");
            }

        } catch (NumberFormatException e) {
            mostrarAlerta("Error", "El ID debe ser numérico");
        }
    }

    @FXML
    private void modificarMedicamento(ActionEvent event) {

        try {

            if (txtIDModificar.getText().isEmpty() || txtNuevoNombre.getText().isEmpty()
                    || txtNuevoCosto.getText().isEmpty() || txtNuevaExistencia.getText().isEmpty()) {
                mostrarAlerta("Error", "Todos los campos son obligatorios");
                return;
            }

            Medicamento m = new Medicamento(
                    Integer.parseInt(txtIDModificar.getText()),
                    txtNuevoNombre.getText(),
                    Double.parseDouble(txtNuevoCosto.getText()),
                    Integer.parseInt(txtNuevaExistencia.getText()),
                    "Medicamento",
                    txtComponenteModificar.getText(),
                    txtModificarLab.getText(),
                    comBoxModClasif.getValue()
            );

            boolean exito = dao.modificarProducto(m);

            if (exito) {
                cargarTabla();
                mostrarAlerta("Modificar", "Medicamento modificado correctamente");
            } else {
                mostrarAlerta("Error", "No se pudo modificar");
            }

        } catch (NumberFormatException e) {
            mostrarAlerta("Error", "ID, costo o existencia deben ser numéricos");
        }
    }

    @FXML
    private void modificarInsumoMed(ActionEvent event) {

        try {

            if (txtIDModificar.getText().isEmpty() || txtNuevoNombre.getText().isEmpty()
                    || txtNuevoCosto.getText().isEmpty() || txtNuevaExistencia.getText().isEmpty()) {
                mostrarAlerta("Error", "Todos los campos son obligatorios");
                return;
            }

            InsumoMedico i = new InsumoMedico(
                    Integer.parseInt(txtIDModificar.getText()),
                    txtNuevoNombre.getText(),
                    Double.parseDouble(txtNuevoCosto.getText()),
                    Integer.parseInt(txtNuevaExistencia.getText()),
                    "Insumo Medico",
                    txtModMarca.getText(),
                    comBoxModClasifInsumo.getValue()
            );

            boolean exito = dao.modificarProducto(i);

            if (exito) {
                cargarTabla();
                mostrarAlerta("Modificar", "Insumo modificado correctamente");
            } else {
                mostrarAlerta("Error", "No se pudo modificar");
            }

        } catch (NumberFormatException e) {
            mostrarAlerta("Error", "ID, costo o existencia deben ser numéricos");
        }
    }

    @FXML
    private void modificarAbarrotes(ActionEvent event) {

        try {

            if (txtIDModificar.getText().isEmpty() || txtNuevoNombre.getText().isEmpty()
                    || txtNuevoCosto.getText().isEmpty() || txtNuevaExistencia.getText().isEmpty()) {
                mostrarAlerta("Error", "Todos los campos son obligatorios");
                return;
            }

            Abarrote a = new Abarrote(
                    Integer.parseInt(txtIDModificar.getText()),
                    txtNuevoNombre.getText(),
                    Double.parseDouble(txtNuevoCosto.getText()),
                    Integer.parseInt(txtNuevaExistencia.getText()),
                    "Abarrote",
                    txtModfAbarrote.getText(),
                    comBoxDepartAba.getValue()
            );

            boolean exito = dao.modificarProducto(a);

            if (exito) {
                cargarTabla();
                mostrarAlerta("Modificar", "Abarrote modificado correctamente");
            } else {
                mostrarAlerta("Error", "No se pudo modificar");
            }

        } catch (NumberFormatException e) {
            mostrarAlerta("Error", "ID, costo o existencia deben ser numéricos");
        }
    }

    @FXML
    private void btnAgregarMedicamento(ActionEvent event) {

        try {

            if (txtIDAgregar.getText().isEmpty() || txtNombreAgregar.getText().isEmpty()
                    || txtCostoAgregar.getText().isEmpty() || txtExistenciaAgregar.getText().isEmpty()) {
                mostrarAlerta("Error", "Todos los campos son obligatorios");
                return;
            }

            Medicamento m = new Medicamento(
                    Integer.parseInt(txtIDAgregar.getText()),
                    txtNombreAgregar.getText(),
                    Double.parseDouble(txtCostoAgregar.getText()),
                    Integer.parseInt(txtExistenciaAgregar.getText()),
                    "Medicamento",
                    txtAgregarComponente.getText(),
                    txtAgregarLab.getText(),
                    comBoxClasifMed.getValue()
            );

            boolean exito = dao.agregarProducto(m);

            if (exito) {
                cargarTabla();
                mostrarAlerta("Agregar", "Medicamento agregado correctamente");
            } else {
                mostrarAlerta("Error", "No se pudo agregar");
                limpiarCamposAgregar();
            }

        } catch (NumberFormatException e) {
            mostrarAlerta("Error", "ID, costo o existencia deben ser numéricos");
            limpiarCamposAgregar();
        }
    }

    @FXML
    private void btnAgregarInsumoMedico(ActionEvent event) {

        try {

            if (txtIDAgregar.getText().isEmpty() || txtNombreAgregar.getText().isEmpty()
                    || txtCostoAgregar.getText().isEmpty() || txtExistenciaAgregar.getText().isEmpty()) {
                mostrarAlerta("Error", "Todos los campos son obligatorios");
                return;
            }

            InsumoMedico i = new InsumoMedico(
                    Integer.parseInt(txtIDAgregar.getText()),
                    txtNombreAgregar.getText(),
                    Double.parseDouble(txtCostoAgregar.getText()),
                    Integer.parseInt(txtExistenciaAgregar.getText()),
                    "Insumo Medico",
                    txtAgregarMarcaInsumo.getText(),
                    comBoxAgregarClasifInsumo.getValue()
            );

            boolean exito = dao.agregarProducto(i);

            if (exito) {
                cargarTabla();
                mostrarAlerta("Agregar", "Insumo agregado correctamente");
            } else {
                mostrarAlerta("Error", "No se pudo agregar");
                limpiarCamposAgregar();
            }

        } catch (NumberFormatException e) {
            mostrarAlerta("Error", "ID, costo o existencia deben ser numéricos");
            limpiarCamposAgregar();
        }
    }

    @FXML
    private void btnAgregarAbarrote(ActionEvent event) {

        try {

            if (txtIDAgregar.getText().isEmpty() || txtNombreAgregar.getText().isEmpty()
                    || txtCostoAgregar.getText().isEmpty() || txtExistenciaAgregar.getText().isEmpty()) {
                mostrarAlerta("Error", "Todos los campos son obligatorios");
                return;
            }

            Abarrote a = new Abarrote(
                    Integer.parseInt(txtIDAgregar.getText()),
                    txtNombreAgregar.getText(),
                    Double.parseDouble(txtCostoAgregar.getText()),
                    Integer.parseInt(txtExistenciaAgregar.getText()),
                    "Abarrote",
                    txtAgregarMarcaAbarrote.getText(),
                    comBoxAgregarDepartAbarrote.getValue()
            );

            boolean exito = dao.agregarProducto(a);

            if (exito) {
                cargarTabla();
                mostrarAlerta("Agregar", "Abarrote agregado correctamente");
            } else {
                mostrarAlerta("Error", "No se pudo agregar");
                limpiarCamposAgregar();
            }

        } catch (NumberFormatException e) {
            mostrarAlerta("Error", "ID, costo o existencia deben ser numéricos");
            limpiarCamposAgregar();
        }
    }

    @FXML
    private void atrasAdmProductos(ActionEvent event) throws IOException {
        Stage stageActual = (Stage) ((Node) event.getSource()).getScene().getWindow();
        VentanasPosicion.abrirVentana(stageActual, "/Vista/Dueño.fxml", "Inventario");
    }
}
