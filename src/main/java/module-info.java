module com.mycompany.kostapp {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires javafx.base;

    opens com.mycompany.kostapp to javafx.fxml, javafx.base;
    opens com.mycompany.kostapp.controller to javafx.fxml;
   
    exports com.mycompany.kostapp;
    exports com.mycompany.kostapp.controller;
}
