module es.laboral.desin.centroSalud {
    requires javafx.controls;
    requires javafx.fxml;

    opens es.laboral.desin.centroSalud to javafx.fxml;
    exports es.laboral.desin.centroSalud;
}
