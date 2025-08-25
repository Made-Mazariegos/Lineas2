package com.madesystems.lineas2;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class Lineas2Application extends Application {

        @Override
        public void start(Stage stage) throws IOException {
            FXMLLoader fxmlLoader = new FXMLLoader(Lineas2Application.class.getResource("lineas-view.fxml"));
            Scene scene = new Scene(fxmlLoader.load(), 620, 520);
            stage.setTitle("Graficacion - Lineas2!");
            stage.setScene(scene);
            stage.show();
        }
    }


