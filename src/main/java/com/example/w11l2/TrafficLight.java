package com.example.w11l2;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.io.IOException;

public class TrafficLight extends Application {
    @Override
    public void start(Stage stage) throws IOException {

        Circle c1 = new Circle(30);
        c1.setFill(Color.RED);
        c1.setStroke(Color.GRAY);
        c1.setStrokeWidth(2);

        Circle c2 = new Circle(30);
        c2.setFill(Color.YELLOW);
        c2.setOpacity(0.3);
        c2.setStroke(Color.GRAY);
        c2.setStrokeWidth(2);

        Circle c3 = new Circle(30);
        c3.setFill(Color.GREEN);
        c3.setOpacity(0.3);
        c3.setStroke(Color.GRAY);
        c3.setStrokeWidth(2);

        Text text = new Text("Stop!");
        text.setFont(Font.font("Merriweather", FontWeight.BOLD, FontPosture.REGULAR, 18));

        VBox box = new VBox(5,  c1, c2, c3, text);
        box.setAlignment(Pos.CENTER);
        box.setPadding(new Insets(20));

        Scene scene = new Scene(box, 200, 300, Color.DARKGRAY);
        stage.setScene(scene);
        stage.setTitle("Traffic Light");
        stage.show();
    }
}