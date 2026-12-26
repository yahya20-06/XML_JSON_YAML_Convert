module org.application {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.xml;

    requires com.fasterxml.jackson.databind;
    requires com.fasterxml.jackson.dataformat.xml;
    requires com.fasterxml.jackson.dataformat.yaml;

    opens org.application to javafx.fxml;
    exports org.application;
}