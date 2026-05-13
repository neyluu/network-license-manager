module org.example.common {
    exports org.example.dto;
    opens org.example.dto to com.fasterxml.jackson.databind;
    requires com.fasterxml.jackson.annotation;
}