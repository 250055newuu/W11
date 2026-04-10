package com.example.w11l2;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.io.IOException;

public class ColorMixer extends Application {
    @Override
    public void start(Stage stage) throws IOException {

        double R = Math.random();
        double G = Math.random();
        double B = Math.random();

        Rectangle r1 = new Rectangle(200,200);
        r1.setArcHeight(20);
        r1.setArcWidth(20);
        r1.setFill(new Color(R, G, B, 1));

        Label t1 = new Label("R:  " + R);
        Label t2 = new Label("G: " + G);
        Label t3 = new Label("B: " + B);

        int r = (int) (R * 255);
        int g = (int) (G * 255);
        int b = (int) (B * 255);

        String hex = String.format("#%02X%02X%02X", r, g, b);
        Text t4 = new Text(hex);
        t4.setFont(Font.font("Merriweather",  FontWeight.BOLD, FontPosture.REGULAR, 20));

        VBox box = new VBox(8, r1, t1, t2, t3, t4);
        box.setAlignment(Pos.CENTER);
        box.setPadding(new Insets(20));

        Scene scene = new Scene(box, 400, 400);
        stage.setScene(scene);
        stage.setTitle("Color mixer");
        stage.show();
    }
}