module com.mycompany.laboratorycalculator {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.base;

    opens com.mycompany.laboratorycalculator to javafx.fxml;
    exports com.mycompany.laboratorycalculator;
}
