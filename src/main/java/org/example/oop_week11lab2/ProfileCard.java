//package org.example.oop_week11lab2;
//
//import javafx.application.Application;
//import javafx.geometry.Insets;
//import javafx.geometry.Pos;
//import javafx.scene.Scene;
//import javafx.scene.control.Label;
//import javafx.scene.layout.BorderPane;
//import javafx.scene.layout.GridPane;
//import javafx.scene.layout.HBox;
//import javafx.scene.paint.Color;
//import javafx.scene.text.Font;
//import javafx.scene.text.FontWeight;
//import javafx.stage.Stage;
//
//import javax.smartcardio.Card;
//
//public class ProfileCard extends Application {
//    public static void main(String[] args) {
//        launch(args);
//    }
//
//    @Override
//    public void start(Stage stage) throws Exception {
//        BorderPane root = new BorderPane();
//
//        HBox hBox = new HBox();
//        hBox.setPadding(new Insets(12));
//        hBox.setStyle("-fx-background-color: #2C3E50");
//
//        Label label = new Label("Sasuke");
//        label.setTextFill(Color.WHITE);
//        label.setFont(Font.font("Arial", FontWeight.BOLD, 20));
//
//        hBox.getChildren().add(label);
//
//        GridPane gridPane = new GridPane();
//        gridPane.setHgap(10);
//        gridPane.setVgap(10);
//        gridPane.setPadding(new Insets(20));
//
//        gridPane.add(new Label("Department:"), 0, 0);
//        gridPane.add(new Label("CS"), 1, 0);
//
//        gridPane.add(new Label("Year:"), 0, 1);
//        gridPane.add(new Label("1"), 1, 1);
//
//        gridPane.add(new Label("GPA:"), 0, 2);
//        gridPane.add(new Label("3.77"), 1, 2);
//
//        Label label1 = new Label("New Uzbekistan University");
//        label1.setPadding(new Insets(8));
//        label1.setAlignment(Pos.CENTER);
//        label1.setStyle("-fx-background-color: #ECF0F1; -fx-font-size: 13;");
//
//        root.setTop(hBox);
//        root.setCenter(gridPane);
//        root.setBottom(label1);
//
//        Scene scene = new Scene(root, 400, 250);
//        stage.setScene(scene);
//        stage.setTitle("Profile Card");
//        stage.show();
//
//
//    }
//}
