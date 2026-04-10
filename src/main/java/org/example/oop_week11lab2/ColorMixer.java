//package org.example.oop_week11lab2;
//
//import javafx.application.Application;
//import javafx.geometry.Insets;
//import javafx.geometry.Pos;
//import javafx.scene.Scene;
//import javafx.scene.layout.VBox;
//import javafx.scene.paint.Color;
//import javafx.scene.shape.Rectangle;
//import javafx.scene.text.Text;
//import javafx.stage.Stage;
//
//public class ColorMixer extends Application {
//
//    public static void main(String[] args) {
//        launch(args);
//    }
//
//    @Override
//    public void start(Stage stage) throws Exception {
//        double r = Math.random();
//        double g = Math.random();
//        double b = Math.random();
//
//        Rectangle rectangle = new Rectangle(200, 200);
//        rectangle.setFill(Color.color(r, g, b, 1));
//
//        Text red = new Text("R: "+ String.format("%.2f", r));
//        Text green = new Text("G: "+ String.format("%.2f", g));
//        Text blue = new Text("B: "+ String.format("%.2f", b));
//
//        int redInt = (int) Math.round(r * 255);
//        int greenInt = (int) Math.round(g * 255);
//        int blueInt = (int) Math.round(b * 255);
//
//        Text hexCode = new Text(String.format("#%02X%02X%02X", redInt, greenInt, blueInt));
//
//
//        VBox root = new VBox(8);
//        root.setPadding(new Insets(20));
//        root.setAlignment(Pos.CENTER);
//        root.getChildren().addAll(rectangle ,red, green, blue, hexCode);
//        Scene scene = new Scene(root, 300, 300);
//        stage.setScene(scene);
//        stage.setTitle("Color Mixer");
//        stage.show();
//
//    }
//}
