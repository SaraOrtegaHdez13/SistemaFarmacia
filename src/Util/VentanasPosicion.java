package Util;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class VentanasPosicion {

    private static int idUsuarioLogueado;

    public static void setIdUsuarioLogueado(int id) {
        idUsuarioLogueado = id;
    }

    public static int getIdUsuarioLogueado() {
        return idUsuarioLogueado;
    }

    public static void abrirVentana(Stage ventanaActual, String fxml, String titulo) {

        try {

            Parent root = FXMLLoader.load(VentanasPosicion.class.getResource(fxml));
            Scene scene = new Scene(root);

            Stage nuevaVentana = new Stage();
            nuevaVentana.setTitle(titulo);
            nuevaVentana.setScene(scene);

            nuevaVentana.setResizable(false);
            nuevaVentana.show();
            nuevaVentana.centerOnScreen();
            
            ventanaActual.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
