//package org.example.oop_week11lab2;
//
//import javafx.application.Application;
//import javafx.scene.Scene;
//import javafx.scene.layout.Pane;
//import javafx.scene.paint.Color;
//import javafx.scene.shape.Line;
//import javafx.stage.Stage;
//
//public class DiagonalLine extends Application {
//    @Override
//    public void start(Stage stage) throws Exception {
//        Pane root = new Pane();
//
//        Line line = new Line();
//        line.endXProperty().bind(root.widthProperty());
//        line.endYProperty().bind(root.heightProperty());
//        line.setStrokeWidth(3);
//        line.setStroke(Color.GREEN);
//
//        root.getChildren().add(line);
//
//        Scene scene = new Scene(root, 400, 300);
//        stage.setScene(scene);
//        stage.show();
//
//    }
//}
