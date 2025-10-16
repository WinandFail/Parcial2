package com.example.parcial2;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;
import java.io.IOException;

public class ListadoController {
    @FXML
    private TableView<Inmueble> tablaInmuebles;
    @FXML
    private TableColumn<Inmueble, String> colTipo;
    @FXML
    private TableColumn<Inmueble, String> colCiudad;
    @FXML
    private TableColumn<Inmueble, String> colNumHabitaciones;
    @FXML
    private TableColumn<Inmueble, String> colNumPisos;
    @FXML
    private TableColumn<Inmueble, String> colPrecio;
    @FXML
    private Button btnVolver;
    @FXML
    private Button btnEliminar;

    private InmuebleRepository inmuebleRepository;
    private ObservableList<Inmueble> listaInmuebles;
    private DashboardController dashboardController;

    @FXML
    public void initialize() {
        inmuebleRepository = InmuebleRepository.getInstancia();


        colTipo.setCellValueFactory(new PropertyValueFactory<>("tipo"));
        colCiudad.setCellValueFactory(new PropertyValueFactory<>("ciudad"));
        colNumHabitaciones.setCellValueFactory(new PropertyValueFactory<>("numHabitaciones"));
        colNumPisos.setCellValueFactory(new PropertyValueFactory<>("numPisos"));
        colPrecio.setCellValueFactory(new PropertyValueFactory<>("precio"));

        cargarInmueble();

    }

    public void setDashboardController(DashboardController dashboardController) {
        this.dashboardController = dashboardController;
    }

    public void cargarInmueble() {
        listaInmuebles = FXCollections.observableArrayList(inmuebleRepository.getInmuebles());
        tablaInmuebles.setItems(listaInmuebles);
    }


    @FXML
    private void onVolver() {
        if (dashboardController != null) {
            dashboardController.mostrarDashboard();
        }
    }

    @FXML
    private void onEliminar() {
        Inmueble inmuebleSeleccionado = tablaInmuebles.getSelectionModel().getSelectedItem();
        if (inmuebleSeleccionado == null) {
            mostrarAlerta("Advertencia", "Por favor seleccione un inmueble para eliminar", Alert.AlertType.WARNING);
            return;
        }

        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacion.setTitle("Confirmar eliminación");
        confirmacion.setHeaderText("¿Está seguro de eliminar el inmueble?");
        confirmacion.setContentText("Inmueble: " + inmuebleSeleccionado.getTipo() + " - " + inmuebleSeleccionado.getCiudad());

        confirmacion.showAndWait().ifPresent(response -> {
            if (response == ButtonType.OK) {
                inmuebleRepository.eliminarInmueble(inmuebleSeleccionado);
                cargarInmueble();
                mostrarAlerta("Éxito", "Inmueble eliminada correctamente", Alert.AlertType.INFORMATION);
            }
        });
    }

    private void mostrarAlerta(String titulo, String mensaje, Alert.AlertType tipo) {
        Alert alerta = new Alert(tipo);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}

