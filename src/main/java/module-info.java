module com.tsix.lanmessagerie {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.kordamp.bootstrapfx.core;

    opens com.tsix.lanmessagerie to javafx.fxml;
    exports com.tsix.lanmessagerie;
    exports com.tsix.lanmessagerie.controller;
    opens com.tsix.lanmessagerie.controller to javafx.fxml;
}