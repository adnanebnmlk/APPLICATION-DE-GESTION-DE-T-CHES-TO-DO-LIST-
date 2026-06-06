module todolist_JavaFX {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires mysql.connector.j;

    opens controllers to javafx.fxml, javafx.graphics;
    opens models to javafx.base;
    exports controllers;
    opens application to javafx.graphics, javafx.fxml;
}