//package org.example.oop_week11lab2;
//
//import javafx.application.Application;
//import javafx.scene.Scene;
//import javafx.scene.layout.Pane;
//import javafx.scene.paint.Color;
//import javafx.scene.shape.Ellipse;
//import javafx.stage.Stage;
//class EllipsePane extends Pane {
//    @Override
//    public void setWidth(double width) {
//        super.setWidth(width);
//        paintEllipses();
//    }
//    @Override
//    public void setHeight(double height) {
//        super.setHeight(height);
//        paintEllipses();
//    }
//
//    private void paintEllipses() {
//
//        double x = getWidth() / 2;
//        double y = getHeight() / 2;
//        double radiusX = getWidth() / 2 - 50;
//        double radiusY = getHeight() / 2 - 50;
//
//        for (int i = 0; i < 16; i++) {
//            Ellipse ellipse = new Ellipse(x, y, radiusX, radiusY);
//            ellipse.setFill(Color.WHITE);
//            ellipse.setStroke(Color.color(Math.random(), Math.random(), Math.random()));
//            ellipse.setRotate(i*(180.0/16));
//
//            getChildren().add(ellipse);
//        }
//
//    }
//
//}
//public class RotatingEllipses extends Application {
//    @Override
//    public void start(Stage stage) throws Exception {
//        EllipsePane ellipsePane = new EllipsePane();
//        Scene scene = new Scene(ellipsePane, 500, 500);
//        stage.setScene(scene);
//        stage.setTitle("Rotating Ellipses");
//        stage.show();
//    }
//}
