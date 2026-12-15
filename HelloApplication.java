package com.duoc.floristeriayvivero;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("floristeria-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 1240, 720);

        stage.setTitle("Sistema de Gestión — Floristería y Vivero (POO 01 · MVC · Oracle DB)");
        stage.setMinWidth(1120);
        stage.setMinHeight(650);
        stage.setScene(scene);
        stage.show();
    }
}