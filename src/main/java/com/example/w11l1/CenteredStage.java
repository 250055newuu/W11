package com.example.w11l1;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;

import javax.swing.*;
import java.io.IOException;

public class CenteredStage extends Application {
    @Override
    public void start(Stage stage) throws IOException {

        Circle c1 = new Circle(50);
        c1.setFill(Color.WHITE);
        c1.setStroke(Color.BLACK);
        c1.setStrokeWidth(2);

        Pane p1 = new Pane(c1);

        c1.centerXProperty().bind(p1.widthProperty().divide(2));
        c1.centerYProperty().bind(p1.heightProperty().divide(2));

        stage.setTitle("Centered Circle");
        stage.setScene(new Scene(p1, 300,300));
        stage.show();
    }
}