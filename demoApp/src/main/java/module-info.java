module org.example.demoapp {
    requires javafx.controls;
    requires javafx.fxml;
    requires mlsAPI;
    requires org.example.common;


    opens org.example.demoapp to javafx.fxml;
    exports org.example.demoapp;
}