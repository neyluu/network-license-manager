module org.example.mls {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.mls to javafx.fxml;
    exports org.example.mls;
}