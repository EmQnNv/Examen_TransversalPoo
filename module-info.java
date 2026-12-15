module com.duoc.floristeriayvivero {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens com.duoc.floristeriayvivero to javafx.fxml;
    opens com.duoc.floristeriayvivero.Controller to javafx.fxml;
    opens com.duoc.floristeriayvivero.Model to javafx.base;

    exports com.duoc.floristeriayvivero;
}