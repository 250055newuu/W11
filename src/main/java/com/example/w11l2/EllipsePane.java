package com.example.w11l2;

import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Ellipse;

public class EllipsePane extends Pane {

    public EllipsePane(){
        paintEllipses();
    }

    @Override
    public void setWidth(double width) {
        super.setWidth(width);
        paintEllipses();
    }

    public void setHeight(double height) {
        super.setHeight(height);
        paintEllipses();
    }

    private void paintEllipses() {
        double width = getWidth();
        double height = getHeight();

        for (int i = 0; i < 16; i++){
            Ellipse ellipse = new Ellipse();

            ellipse.setCenterX(width/2);
            ellipse.setCenterY(height/2);
            ellipse.setRadiusX((width/2) - 50);
            ellipse.setRadiusY((height/2) - 50);
            ellipse.setFill(Color.WHITE);
            ellipse.setStroke(Color.color(Math.random(),Math.random(), Math.random()));
            ellipse.setStrokeWidth(2);

            ellipse.setRotate(i * 180.0/16);

            getChildren().add(ellipse);
        }
    }
}
