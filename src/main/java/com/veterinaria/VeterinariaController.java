package com.veterinaria;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

public class VeterinariaController {

    @FXML private TextField nombreMascotaField;
    @FXML private TextField tipoMascotaField;
    @FXML private TextField razaField;
    @FXML private TextField edadField;
    @FXML private TextField duenoField;
    @FXML private TextField motivoField;

    @FXML private Button registrarBtn;
    @FXML private Button limpiarBtn;

    @FXML
    private void initialize() {
        registrarBtn.setOnAction(e -> registrar());
        limpiarBtn.setOnAction(e -> limpiar());
    }

    private void registrar() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Registro exitoso");
        alert.setHeaderText(null);
        alert.setContentText("La visita del paciente ha sido registrada correctamente.");
        alert.showAndWait();
        limpiar();
    }

    private void limpiar() {
        nombreMascotaField.clear();
        tipoMascotaField.clear();
        razaField.clear();
        edadField.clear();
        duenoField.clear();
        motivoField.clear();
    }
}

