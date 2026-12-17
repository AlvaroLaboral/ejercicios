package es.laboral.desin.centroSalud;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckMenuItem;
import javafx.scene.control.Label;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuItem;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

public class RecepcionController {

    @FXML
    private Button btnNuevaCita;

    @FXML
    private CheckMenuItem cmiBarraEstado;

    @FXML
    private TableColumn<?, ?> colEstado;

    @FXML
    private TableColumn<?, ?> colHora;

    @FXML
    private TableColumn<?, ?> colMedico;

    @FXML
    private TableColumn<?, ?> colPaciente;

    @FXML
    private Label lblCitas;

    @FXML
    private Menu menuArchivo;

    @FXML
    private Menu menuAyuda;

    @FXML
    private Menu menuUsuarios;

    @FXML
    private MenuItem miAcercaDe;

    @FXML
    private MenuItem miAnularCita;

    @FXML
    private MenuItem miCerrarSesion;

    @FXML
    private MenuItem miNuevaCita;

    @FXML
    private MenuItem miSalir;

    @FXML
    private TableView<?> tblCitas;

}
