package com.example.parcial2;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import java.io.IOException;

public class FormularioController {
    @FXML
    private TextField txtTipo;
    @FXML
    private TextField txtCiudad;
    @FXML
    private TextField txtNumHabitaciones;
    @FXML
    private TextField txtNumPisos;
    @FXML
    private TextField txtPrecio;
    @FXML
    private Button btnGuardar;
    @FXML
    private Button btnCancelar;

    private InmuebleRepository inmuebleRepository;
    private DashboardController dashboardController;
    private AnchorPane contenedorPrincipal;

    @FXML
    public void initialize() {
        inmuebleRepository = InmuebleRepository.getInstancia();
    }

    public void setDashboardController(DashboardController dashboardController) {
        this.dashboardController = dashboardController;
        this.contenedorPrincipal = dashboardController.getContenedorPrincipal();
    }

    @FXML
    private void onGuardar() {
        if (!validarCampos()) {
            return;
        }

        try {
            String tipo = txtTipo.getText().trim();
            String ciudad = txtCiudad.getText().trim();
            int numHabitaciones = Integer.parseInt(txtNumHabitaciones.getText().trim());
            int numPisos = Integer.parseInt(txtNumPisos.getText().trim());
            double precio = Double.parseDouble(txtPrecio.getText().trim());

            Inmueble nuevoInmueble = new Inmueble(tipo, ciudad, numHabitaciones, numPisos, precio);
            inmuebleRepository.agregarInmueble(nuevoInmueble);

            mostrarAlerta("Éxito", "Inmueble registrado correctamente", Alert.AlertType.INFORMATION);
            volverAlDashboard();

        } catch (NumberFormatException e) {
            mostrarAlerta("Error", "Número de habitaciones, pisos y precio deben ser valores numéricos", Alert.AlertType.ERROR);
        }
    }

    @FXML
    private void onCancelar() {
        volverAlDashboard();
    }

    private void volverAlDashboard() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("dashboard.fxml"));
            Parent dashboard = loader.load();

            DashboardController controller = loader.getController();
            controller.setContenedorPrincipal(this.contenedorPrincipal);

            contenedorPrincipal.getChildren().clear();
            contenedorPrincipal.getChildren().add(dashboard);

        } catch (IOException e) {
            mostrarAlerta("Error", "No se pudo volver al dashboard", Alert.AlertType.ERROR);
            e.printStackTrace();
        }
    }

    private boolean validarCampos() {
        // Validar campo tipo
        if (txtTipo.getText().trim().isEmpty()) {
            mostrarAlerta("Error de validación", "El tipo es obligatorio", Alert.AlertType.WARNING);
            txtTipo.requestFocus();
            return false;
        }

        // Validar campo ciudad
        if (txtCiudad.getText().trim().isEmpty()) {
            mostrarAlerta("Error de validación", "La ciudad es obligatoria", Alert.AlertType.WARNING);
            txtCiudad.requestFocus();
            return false;
        }

        // Validar campo número de habitaciones
        if (txtNumHabitaciones.getText().trim().isEmpty()) {
            mostrarAlerta("Error de validación", "El número de habitaciones es obligatorio", Alert.AlertType.WARNING);
            txtNumHabitaciones.requestFocus();
            return false;
        }

        // Validar campo número de pisos
        if (txtNumPisos.getText().trim().isEmpty()) {
            mostrarAlerta("Error de validación", "El número de pisos es obligatorio", Alert.AlertType.WARNING);
            txtNumPisos.requestFocus();
            return false;
        }

        // Validar campo precio
        if (txtPrecio.getText().trim().isEmpty()) {
            mostrarAlerta("Error de validación", "El precio es obligatorio", Alert.AlertType.WARNING);
            txtPrecio.requestFocus();
            return false;
        }

        // Validar que los números sean positivos
        try {
            int habitaciones = Integer.parseInt(txtNumHabitaciones.getText().trim());
            if (habitaciones < 0) {
                mostrarAlerta("Error de validación", "El número de habitaciones debe ser positivo", Alert.AlertType.WARNING);
                txtNumHabitaciones.requestFocus();
                return false;
            }

            int pisos = Integer.parseInt(txtNumPisos.getText().trim());
            if (pisos < 0) {
                mostrarAlerta("Error de validación", "El número de pisos debe ser positivo", Alert.AlertType.WARNING);
                txtNumPisos.requestFocus();
                return false;
            }

            double precio = Double.parseDouble(txtPrecio.getText().trim());
            if (precio < 0) {
                mostrarAlerta("Error de validación", "El precio debe ser positivo", Alert.AlertType.WARNING);
                txtPrecio.requestFocus();
                return false;
            }

        } catch (NumberFormatException e) {
            mostrarAlerta("Error de validación", "Los campos numéricos deben contener números válidos", Alert.AlertType.WARNING);
            return false;
        }

        return true;
    }

    private void mostrarAlerta(String titulo, String mensaje, Alert.AlertType tipo) {
        Alert alerta = new Alert(tipo);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}