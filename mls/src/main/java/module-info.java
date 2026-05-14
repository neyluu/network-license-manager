module org.example.mls {
    requires javafx.controls;
    requires javafx.fxml;
    requires com.fasterxml.jackson.databind;
    requires com.fasterxml.jackson.datatype.jsr310;
    requires org.example.common;

    opens org.example.mls to javafx.fxml;
    opens org.example.mls.server to com.fasterxml.jackson.databind;

    exports org.example.mls;
    exports org.example.mls.logs;
    exports org.example.mls.server;
    exports org.example.mls.utils;
    exports org.example.mls.licence;
    exports org.example.mls.ui;
    opens org.example.mls.ui to javafx.fxml;
}