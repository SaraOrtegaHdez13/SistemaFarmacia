package Controller;

import DAO.*;
import Modelo.*;

import Util.VentanasPosicion;
import java.io.IOException;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.stage.Stage;

import javafx.print.PrinterJob;
import javafx.scene.text.Text;
import javafx.scene.text.Font;
import javafx.scene.layout.VBox;
import javafx.geometry.Insets;

import java.util.List;
import java.util.ArrayList;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class DueñoController {

    ProductoDAO productoDAO = new ProductoDAOImp();

    @FXML
    private void imprimirInventario() {

        List<String> lineas = generarLineasInventario();

        PrinterJob job = PrinterJob.createPrinterJob();

        if (job != null && job.showPrintDialog(null)) {

            double altoPagina = job.getJobSettings().getPageLayout().getPrintableHeight();

            double alturaLinea = 18; // altura aproximada de cada línea
            int lineasPorPagina = (int) (altoPagina / alturaLinea) - 5; // margen para encabezado

            int totalPaginas = (int) Math.ceil((double) lineas.size() / lineasPorPagina);

            DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
            String fecha = LocalDateTime.now().format(formato);

            int indiceLinea = 0;

            for (int pagina = 0; pagina < totalPaginas; pagina++) {

                VBox contenedor = new VBox();
                contenedor.setPadding(new Insets(30));
                contenedor.setSpacing(4);

                Text titulo = new Text("REPORTE DE INVENTARIO - FARMACIA");
                titulo.setFont(Font.font("Arial", 18));

                Text fechaTxt = new Text("Fecha: " + fecha);
                fechaTxt.setFont(Font.font("Arial", 11));

                Text paginaTxt = new Text("Página " + (pagina + 1) + " de " + totalPaginas);
                paginaTxt.setFont(Font.font("Arial", 11));

                contenedor.getChildren().addAll(titulo, fechaTxt, paginaTxt, new Text(" "));

                int contador = 0;

                while (indiceLinea < lineas.size() && contador < lineasPorPagina) {

                    String contenido = lineas.get(indiceLinea);

                    Text linea = new Text(contenido);

                    if (contenido.contains("Medicamento")
                            || contenido.contains("Abarrote")
                            || contenido.contains("Insumo Médico")) {

                        linea.setFont(Font.font("Arial", 14));

                    } else if (contenido.contains("TOTAL")) {

                        linea.setFont(Font.font("Arial", 13));

                    } else {

                        linea.setFont(Font.font("Consolas", 11));
                    }

                    contenedor.getChildren().add(linea);

                    indiceLinea++;
                    contador++;
                }

                boolean exito = job.printPage(contenedor);

                if (!exito) {
                    break;
                }
            }

            job.endJob();
        }
    }

    private List<String> generarLineasInventario() {

        List<String> lineas = new ArrayList<>();

        int totalProductos = 0;
        int totalMedicamentos = 0;
        int totalAbarrotes = 0;
        int totalInsumos = 0;

        lineas.add("========== INVENTARIO ==========");
        lineas.add("");

        for (Producto p : productoDAO.obtenerProductos()) {

            totalProductos++;

            if (p instanceof Medicamento m) {

                lineas.add("Medicamento");
                lineas.add("SKU: " + m.getSku());
                lineas.add("Nombre: " + m.getNombre());
                lineas.add("Precio: " + m.getPrecio());
                lineas.add("Existencia: " + m.getExistencia());
                lineas.add("Componente: " + m.getComponente());
                lineas.add("Laboratorio: " + m.getLaboratorio());
                lineas.add("Clasificación: " + m.getClasificacion());
                lineas.add("--------------------------------");

                totalMedicamentos++;

            } else if (p instanceof Abarrote a) {

                lineas.add("Abarrote");
                lineas.add("SKU: " + a.getSku());
                lineas.add("Nombre: " + a.getNombre());
                lineas.add("Precio: " + a.getPrecio());
                lineas.add("Existencia: " + a.getExistencia());
                lineas.add("Marca: " + a.getMarca());
                lineas.add("Departamento: " + a.getDepartamento());
                lineas.add("--------------------------------");

                totalAbarrotes++;

            } else if (p instanceof InsumoMedico i) {

                lineas.add("Insumo Médico");
                lineas.add("SKU: " + i.getSku());
                lineas.add("Nombre: " + i.getNombre());
                lineas.add("Precio: " + i.getPrecio());
                lineas.add("Existencia: " + i.getExistencia());
                lineas.add("Marca: " + i.getMarca());
                lineas.add("Clasificación: " + i.getClasificacion());
                lineas.add("--------------------------------");

                totalInsumos++;
            }
        }

        lineas.add("");
        lineas.add("========== TOTALES ==========");
        lineas.add("Total de productos: " + totalProductos);
        lineas.add("Medicamentos: " + totalMedicamentos);
        lineas.add("Abarrotes: " + totalAbarrotes);
        lineas.add("Insumos Médicos: " + totalInsumos);

        return lineas;
    }

    @FXML
    private void abrirRegistroProductos(ActionEvent event) throws IOException {
        Stage stageActual = (Stage) ((Node) event.getSource()).getScene().getWindow();
        VentanasPosicion.abrirVentana(stageActual, "/Vista/AdministracionDeProductos.fxml", "Inventario");
    }

    @FXML
    private void administracionDeUsuarios(ActionEvent event) throws IOException {
        Stage stageActual = (Stage) ((Node) event.getSource()).getScene().getWindow();
        VentanasPosicion.abrirVentana(stageActual, "/Vista/AdministracionDeUsuarios.fxml", "Inventario");
    }

    @FXML
    private void verInventario(ActionEvent event) throws IOException {
        Stage stageActual = (Stage) ((Node) event.getSource()).getScene().getWindow();
        VentanasPosicion.abrirVentana(stageActual, "/Vista/Inventario.fxml", "Inventario");
    }

    @FXML
    private void salir(ActionEvent event) throws IOException {
        Stage stageActual = (Stage) ((Node) event.getSource()).getScene().getWindow();
        VentanasPosicion.abrirVentana(stageActual, "/Vista/Login.fxml", "Inventario");
    }

}
