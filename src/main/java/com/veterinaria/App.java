package com.veterinaria;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/veterinaria/veterinaria.fxml"));
        Scene scene = new Scene(loader.load(), 800, 500);
        scene.getStylesheets().add(getClass().getResource("/com/veterinaria/styles.css").toExternalForm());

        stage.setTitle("Registro de Paciente Veterinario");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
