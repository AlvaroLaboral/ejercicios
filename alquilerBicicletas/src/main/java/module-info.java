module es.laboral.desin.alquilerBicicletas {
    requires javafx.controls;
    requires javafx.fxml;

    opens es.laboral.desin.alquilerBicicletas to javafx.fxml;
    exports es.laboral.desin.alquilerBicicletas;
}
