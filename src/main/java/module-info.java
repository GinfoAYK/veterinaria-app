module cl.vet {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires com.oracle.database.jdbc;
    opens cl.vet.controller to javafx.fxml;
    exports cl.vet;
}
