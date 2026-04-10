package com.example.w11l2;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.io.IOException;

public class ProfileCard extends Application {
    @Override
    public void start(Stage stage) throws IOException {

        BorderPane root = new BorderPane();

        Text name = new Text("Ashley");
        name.setFont(Font.font("Merriweather", FontWeight.BOLD, FontPosture.REGULAR, 20));
        name.setFill(Color.WHITE);

        HBox hBox = new HBox(name);
        hBox.setPadding(new Insets(12));
        hBox.setStyle("-fx-background-color:  #2C3E50;");
        root.setTop(hBox);

        GridPane gridPane = new GridPane();
        gridPane.setPadding(new Insets(20));
        gridPane.setHgap(10);
        gridPane.setVgap(10);
        root.setCenter(gridPane);

        gridPane.add(new Label("Department :"), 0, 0);
        gridPane.add(new TextField(), 1, 0);

        gridPane.add(new Label("Year :"), 0, 1);
        gridPane.add(new TextField(), 1, 1);

        gridPane.add(new Label("GPA :"), 0, 2);
        gridPane.add(new TextField(), 1, 2);

        Label text =  new Label("New Uzbekistan University");
        text.setPadding(new Insets(8));
        text.setStyle("-fx-background-color: #ECF0F1; -fx-font-size: 13;");
        root.setBottom(text);

        Scene scene = new Scene(root, 400,250);
        stage.setScene(scene);
        stage.setTitle("Profile Card");
        stage.show();
    }
}