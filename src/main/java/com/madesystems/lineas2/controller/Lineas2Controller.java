package com.madesystems.lineas2.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Group;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.shape.Line;

public class Lineas2Controller {
    @FXML
    Button btnDibujarLineas;

    @FXML
    public void onDraw(ActionEvent actionEvent) {

        Line line = new Line();
        line.setStartX(100.0);
        line.setStartY(150.0);
        line.setEndX(500.0);
        line.setEndY(150.0);
        Group root = new Group(line);
        btnDibujarLineas.getScene().setRoot(root);
        // Canvas miCanvas = new Canvas(400, 300);
        Canvas miCanvas = new Canvas(600, 400);
        GraphicsContext gc = miCanvas.getGraphicsContext2D();
        gc.strokeLine(10, 10, 100, 100); // dibuja una línea desde (10,10) hasta (100,100)
        root.getChildren();

    }
}



