module org.example.oop_week11lab2 {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.smartcardio;


    opens org.example.oop_week11lab2 to javafx.fxml;
    exports org.example.oop_week11lab2;
}
