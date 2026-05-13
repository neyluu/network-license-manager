module org.example.mls {
    requires javafx.controls;
    requires javafx.fxml;
    requires com.fasterxml.jackson.databind;


    opens org.example.mls to javafx.fxml;
    exports org.example.mls;
    exports org.example.mls.logs;
    opens org.example.mls.logs to javafx.fxml;
    exports org.example.mls.server;
    opens org.example.mls.server to javafx.fxml;
    exports org.example.mls.utils;
    opens org.example.mls.utils to javafx.fxml;
}