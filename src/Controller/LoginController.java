package Controller;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

import DAO.UsuarioDAO;
import DAO.UsuarioDAOImp;
import Modelo.Usuario;
import Util.PasswordUtils;
import Util.VentanasPosicion;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

public class LoginController implements Initializable {

    @FXML
    private TextField txtId;
    @FXML
    private PasswordField txtPassword;
    @FXML
    private AnchorPane fondoLogin;

    private UsuarioDAO usuarioDAO = new UsuarioDAOImp();

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        fondoLogin.getStylesheets().add(getClass().getResource("/CSS/fondos.css").toExternalForm());
        fondoLogin.getStyleClass().add("fondoLogin");
    }

    @FXML
    private void login(ActionEvent event) throws IOException {

        try {

            if (txtId.getText().isEmpty() || txtPassword.getText().isEmpty()) {
                System.out.println("Debe ingresar ID y contraseña");
                return;
            }

            int id = Integer.parseInt(txtId.getText());
            String pass = txtPassword.getText();

            Usuario usuario = usuarioDAO.obtenerPorId(id);

            if (usuario != null) {

                VentanasPosicion.setIdUsuarioLogueado(usuario.getId());
                String hashBD = usuario.getPassword();

                if (PasswordUtils.verificar(pass, hashBD)) {

                    Stage stageActual = (Stage) ((Node) event.getSource()).getScene().getWindow();

                    switch (usuario.getPuesto()) {

                        case "Dueño":
                            VentanasPosicion.abrirVentana(stageActual, "/Vista/Dueño.fxml", "Sistema Farmacia");
                            break;

                        case "Gerente":

                        case "Vendedor":
                            VentanasPosicion.abrirVentana(stageActual, "/Vista/Venta.fxml", "Sistema Farmacia");
                            break;

                        default:
                            System.out.println("Rol no reconocido");
                            break;
                    }

                } else {
                    System.out.println("Contraseña incorrecta");
                }

            } else {
                System.out.println("Usuario no encontrado con ID: " + id);
            }

        } catch (NumberFormatException e) {

            System.out.println("El ID debe ser numérico");

        } catch (Exception e) {

            System.out.println("Error al intentar iniciar sesión");
        }
    }
}
