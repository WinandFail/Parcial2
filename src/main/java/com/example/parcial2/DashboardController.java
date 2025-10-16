package com.example.parcial2;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.layout.AnchorPane;
import java.io.IOException;

public class DashboardController {
    @FXML
    private AnchorPane contenedorPrincipal;
    @FXML
    private Button btnAdd;
    @FXML
    private Button btnList;

    @FXML
    protected void onAddClick() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("formulario.fxml"));
            Parent formulario = loader.load();

            FormularioController controller = loader.getController();
            controller.setDashboardController(this);

            contenedorPrincipal.getChildren().clear();
            contenedorPrincipal.getChildren().add(formulario);

        } catch (IOException e) {
            mostrarAlerta("Error", "No se pudo cargar el formulario", Alert.AlertType.ERROR);
            e.printStackTrace();
        }
    }

    @FXML
    protected void onListButtonClick() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("listado.fxml"));
            Parent listado = loader.load();

            ListadoController controller = loader.getController();
            controller.setDashboardController(this);

            contenedorPrincipal.getChildren().clear();
            contenedorPrincipal.getChildren().add(listado);

        } catch (IOException e) {
            mostrarAlerta("Error", "No se pudo cargar el listado", Alert.AlertType.ERROR);
            e.printStackTrace();
        }
    }

    public void mostrarDashboard() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("dashboard.fxml"));
            Parent dashboard = loader.load();

            DashboardController controller = loader.getController();
            controller.setContenedorPrincipal(this.contenedorPrincipal);

            contenedorPrincipal.getChildren().clear();
            contenedorPrincipal.getChildren().add(dashboard);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public AnchorPane getContenedorPrincipal() {
        return contenedorPrincipal;
    }

    public void setContenedorPrincipal(AnchorPane contenedorPrincipal) {
        this.contenedorPrincipal = contenedorPrincipal;
    }

    private void mostrarAlerta(String titulo, String mensaje, Alert.AlertType tipo) {
        Alert alerta = new Alert(tipo);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}




