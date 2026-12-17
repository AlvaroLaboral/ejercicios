module es.laboral.desin.pizzeria {
    requires javafx.controls;
    requires javafx.fxml;

    opens es.laboral.desin.pizzeria to javafx.fxml;
    exports es.laboral.desin.pizzeria;
}
