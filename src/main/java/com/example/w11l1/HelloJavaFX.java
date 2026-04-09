package com.example.w11l1;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloJavaFX extends Application {
    @Override
    public void start(Stage stage) throws IOException {

        Text name = new Text("Abdurakhmon");
        name.setFont(Font.font("Times New Roman", FontWeight.BOLD, FontPosture.ITALIC, 20));

        Text id = new Text("250055");
        id.setFill(Color.RED);

        VBox box = new VBox(10, name, id);
        box.setAlignment(Pos.CENTER);

        StackPane pane = new StackPane(box);
        stage.setTitle("Student Card");
        stage.setScene(new Scene(pane, 300, 200));
        stage.show();
    }
}
