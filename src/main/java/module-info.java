module com.madesystems.lineas2 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;
    requires javafx.graphics;

    opens com.madesystems.lineas2 to javafx.fxml;
    exports com.madesystems.lineas2;
    exports com.madesystems.lineas2.controller;
    opens com.madesystems.lineas2.controller to javafx.fxml;
}