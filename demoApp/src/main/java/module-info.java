module org.example.demoapp {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.demoapp to javafx.fxml;
    exports org.example.demoapp;
}