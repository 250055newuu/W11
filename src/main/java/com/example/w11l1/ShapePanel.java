package com.example.w11l1;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Ellipse;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

import java.io.IOException;

public class ShapePanel extends Application {
    @Override
    public void start(Stage stage) throws IOException {

        Rectangle r1 = new Rectangle(80,60);
        r1.setFill(Color.RED);
        r1.setStroke(Color.BLACK);
        r1.setStrokeWidth(2);
        r1.setArcWidth(20);
        r1.setArcHeight(20);

        Circle c1 = new Circle(40);
        c1.setFill(Color.BLUE);
        c1.setStroke(Color.BLACK);
        c1.setStrokeWidth(2);

        Ellipse e1 = new Ellipse(50, 40);
        e1.setFill(Color.GREEN);
        e1.setStroke(Color.BLACK);
        e1.setStrokeWidth(2);


        HBox box = new HBox(20, r1, c1, e1);
        box.setAlignment(Pos.CENTER);
        box.setPadding(new Insets(20));

        StackPane pane = new StackPane(box);
        stage.setTitle("Shapes");
        stage.setScene(new Scene(pane, 400, 200));
        stage.show();
    }
}
