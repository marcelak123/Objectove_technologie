module com.example.__1 {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens com.example.__1 to javafx.fxml;
    exports com.example.__1;
}