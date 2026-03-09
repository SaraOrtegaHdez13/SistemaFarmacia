package Controller;

import Modelo.Usuario;
import DAO.*;

import Util.VentanasPosicion;
import java.io.IOException;
import java.net.URL;
import java.util.*;
import javax.swing.*;
import javafx.event.ActionEvent;
import javafx.fxml.*;
import javafx.scene.*;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.collections.*;

public class AdministracionDeUsuariosController implements Initializable {

    @FXML
    private TableView<Usuario> tablaUsuarios;
    @FXML
    private TableColumn<Usuario, Integer> columID;
    @FXML
    private TableColumn<Usuario, String> columNombre;
    @FXML
    private TableColumn<Usuario, String> columContraseña;
    @FXML
    private TableColumn<Usuario, String> columPuesto;

    @FXML
    private AnchorPane APAgregar;
    @FXML
    private AnchorPane APEliminar;
    @FXML
    private AnchorPane APModificar;

    @FXML
    private Label labID;
    @FXML
    private TextField txtID;
    @FXML
    private Label labNombre;
    @FXML
    private TextField txtNombre;
    @FXML
    private Label labContraseña;
    @FXML
    private TextField txtContraseña;
    @FXML
    private Label labPuesto;
    @FXML
    private ComboBox<String> combPuesto;
    @FXML
    private Button btnGuardar;

    @FXML
    private Label labIDEliminar;
    @FXML
    private TextField txtIDEliminar;
    @FXML
    private Button btnEliminar;

    @FXML
    private Label labIDModificar;
    @FXML
    private TextField txtIDModificar;
    @FXML
    private Label labNuevoNombre;
    @FXML
    private TextField txtNuevoNombre;
    @FXML
    private Label labNuevaContraseña;
    @FXML
    private TextField txtNuevaContraseña;
    @FXML
    private Button btnModificar;
    @FXML
    private Button btn2Modificar;

    @FXML
    private Pane fondoPane;

    private UsuarioDAO usuarioDAO = new UsuarioDAOImp();

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        fondoPane.getStylesheets().add(getClass().getResource("/CSS/fondos.css").toExternalForm());
        fondoPane.getStyleClass().add("fondoPane");

        columID.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("id"));
        columNombre.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("nombre"));
        columContraseña.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("password"));
        columPuesto.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("puesto"));

        cargarTabla();

        combPuesto.setItems(FXCollections.observableArrayList("Dueño", "Vendedor", "Gerente"));

        APAgregar.setVisible(false);
        APEliminar.setVisible(false);
        APModificar.setVisible(false);
    }

    private void cargarTabla() {
        List<Usuario> listaDeUsuarios = usuarioDAO.obtenerUsuarios();
        tablaUsuarios.getItems().setAll(listaDeUsuarios);
    }

    @FXML
    private void mostrarAgregar() {
        APAgregar.setVisible(true);
        APEliminar.setVisible(false);
        APModificar.setVisible(false);
    }

    @FXML
    private void mostrarEliminar() {
        APAgregar.setVisible(false);
        APEliminar.setVisible(true);
        APModificar.setVisible(false);
    }

    @FXML
    private void mostrarModificar() {
        APAgregar.setVisible(false);
        APEliminar.setVisible(false);
        APModificar.setVisible(true);
    }

    @FXML
    private void agregarUsuario(ActionEvent event) {

        try {

            if (txtID.getText().isEmpty() || txtNombre.getText().isEmpty() || txtContraseña.getText().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Todos los campos son obligatorios");
                return;
            }

            if (combPuesto.getValue() == null) {
                JOptionPane.showMessageDialog(null, "Debe seleccionar un puesto");
                return;
            }

            int id = Integer.parseInt(txtID.getText());
            String nombre = txtNombre.getText();
            String contraseña = txtContraseña.getText();
            String puesto = combPuesto.getValue();

            Usuario u = new Usuario(id, nombre, contraseña, puesto);

            boolean exito = usuarioDAO.agregar(u);

            if (exito) {
                cargarTabla();

                txtID.clear();
                txtNombre.clear();
                txtContraseña.clear();
                combPuesto.setValue(null);

                JOptionPane.showMessageDialog(null, "Usuario creado con éxito");

            } else {
                JOptionPane.showMessageDialog(null, "Error al crear usuario");
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "El ID debe ser numérico");
        }
    }

    @FXML
    private void eliminarUsuario(ActionEvent event) {

        try {

            if (txtIDEliminar.getText().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Debe ingresar el ID del usuario");
                return;
            }

            int id = Integer.parseInt(txtIDEliminar.getText());

            boolean exito = usuarioDAO.eliminar(id);

            if (exito) {
                cargarTabla();
                txtIDEliminar.clear();
                JOptionPane.showMessageDialog(null, "Usuario eliminado con éxito");

            } else {
                JOptionPane.showMessageDialog(null, "Error al eliminar usuario");
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "El ID debe ser numerico");
        }
    }

    @FXML
    private void modificarNombre(ActionEvent event) {

        try {

            if (txtIDModificar.getText().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Ingrese el ID del usuario");
                return;
            }

            int id = Integer.parseInt(txtIDModificar.getText());
            String nombre = txtNuevoNombre.getText().trim();

            if (nombre.isEmpty()) {
                JOptionPane.showMessageDialog(null, "El nombre no puede estar vacío");
                return;
            }

            Usuario u = new Usuario(id, nombre, null);
            boolean exito = usuarioDAO.modificar(u);

            if (exito) {
                cargarTabla();
                txtNuevoNombre.clear();
                JOptionPane.showMessageDialog(null, "Nombre modificado correctamente");

            } else {
                JOptionPane.showMessageDialog(null, "Error al modificar el nombre");
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "El ID debe ser numérico");
        }
    }

    @FXML
    private void modificarContraseña(ActionEvent event) {

        try {

            if (txtIDModificar.getText().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Ingrese el ID del usuario");
                return;
            }

            int id = Integer.parseInt(txtIDModificar.getText());
            String contraseña = txtNuevaContraseña.getText().trim();

            if (contraseña.isEmpty()) {
                JOptionPane.showMessageDialog(null, "La contraseña no puede estar vacía");
                return;
            }

            Usuario u = new Usuario(id, null, contraseña);
            boolean exito = usuarioDAO.modificar(u);

            if (exito) {
                cargarTabla();
                txtNuevaContraseña.clear();
                JOptionPane.showMessageDialog(null, "Contraseña modificada correctamente");

            } else {
                JOptionPane.showMessageDialog(null, "Error al modificar la contraseña");
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "El ID debe ser numérico");
        }
    }

    @FXML
    private void atrasAdmUsuarios(ActionEvent event) throws IOException {
        Stage stageActual = (Stage) ((Node) event.getSource()).getScene().getWindow();
        VentanasPosicion.abrirVentana(stageActual, "/Vista/Dueño.fxml", "Inventario");

    }

}
