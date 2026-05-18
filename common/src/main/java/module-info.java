module org.example.common {
    exports org.example.dto;
    opens org.example.dto to com.fasterxml.jackson.databind;
    exports org.example.logs;
    exports org.example.utils;
    requires com.fasterxml.jackson.annotation;
    requires javafx.graphics;
    requires javafx.controls;
}