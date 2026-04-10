package com.example.w11l2;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.stage.Stage;

import javax.swing.*;
import java.io.IOException;

public class DiagonalLine extends Application {
    @Override
    public void start(Stage stage) throws IOException {

        Line line = new Line();
        line.setStartX(0);
        line.setStartY(0);

        Pane root = new Pane(line);

        line.endXProperty().bind(root.widthProperty());
        line.endYProperty().bind(root.heightProperty());
        line.setStroke(Color.GREEN);
        line.setStrokeWidth(3);

        Scene scene = new Scene(root, 400, 300);
        stage.setTitle("Diagonal Line");
        stage.setScene(scene);
        stage.show();
    }
}