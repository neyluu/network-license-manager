module mlsAPI
{
    exports org.example.api;
    requires com.fasterxml.jackson.databind;
    requires com.fasterxml.jackson.datatype.jsr310;

    requires org.example.common;
}