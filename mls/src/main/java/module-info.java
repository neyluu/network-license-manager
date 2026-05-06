module org.example.mls {
    requires javafx.controls;
    requires javafx.fxml;
    requires com.fasterxml.jackson.databind;


    opens org.example.mls to javafx.fxml;
    exports org.example.mls;
}