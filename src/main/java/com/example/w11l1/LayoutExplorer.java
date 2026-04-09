package com.example.w11l1;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.io.IOException;

public class LayoutExplorer extends Application {
    @Override
    public void start(Stage stage) throws IOException {

        BorderPane root = new BorderPane();

        Button file = new Button("File");
        Button save = new Button("Save");
        Button cancel = new Button("Cancel");

        HBox hbox = new HBox(10, file, save, cancel);
        hbox.setStyle("-fx-background-color: gold;");
        hbox.setPadding(new Insets(10));
        root.setTop(hbox);

        Label title = new Label("Courses:");
        Label cs101 = new Label("CS101");
        Label cs201 = new Label("CS201");
        Label cs221 = new Label("CS221");
        Label cs301 = new Label("CS301");

        VBox vbox = new VBox(8, title,  cs101, cs201, cs221, cs301);
        vbox.setPadding(new Insets(10));
        vbox.setAlignment(Pos.CENTER_LEFT);
        root.setLeft(vbox);

        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.setHgap(5);
        grid.setVgap(5);
        grid.setPadding(new Insets(10));
        root.setCenter(grid);

        grid.add(new Label("First Name:"), 0, 0);
        grid.add(new TextField(), 1, 0);

        grid.add(new Label("Last Name:"), 0, 1);
        grid.add(new TextField(), 1, 1);

        stage.setTitle("Layout Explorer");
        stage.setScene(new Scene(root, 450, 300));
        stage.show();
    }
}