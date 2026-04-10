package com.example.w11l2;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class RotatingEllipses extends Application {
    @Override
    public void start(Stage stage) throws IOException {

        EllipsePane root = new EllipsePane();

        Scene scene = new Scene(root, 400, 400);
        stage.setTitle("Ellipse Pane");
        stage.setScene(scene);
        stage.show();
    }
}