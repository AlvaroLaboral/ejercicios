package es.laboral.desin.altasocio2;

import java.util.Optional;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.GridPane;

public class AltaSocioController {

    @FXML private TextField txtNombre;
    @FXML private TextField txtApellidos;
    @FXML private TextField txtDni;
    @FXML private DatePicker dpNacimiento;
    @FXML private ComboBox<String> cmbAbono;
    @FXML private CheckBox chkEstudiante;
    @FXML private RadioButton rbTarjeta;
    @FXML private RadioButton rbDomiciliacion;
    @FXML private Label lblTotal;
    @FXML private RadioButton rbManana;
    @FXML private RadioButton rbTarde;
    @FXML private RadioButton rbNoche;
    @FXML private ToggleGroup tgHorario;
    @FXML private CheckBox chkSpinning;
    @FXML private CheckBox chkYoga;
    @FXML private CheckBox chkMusculacion;
    @FXML private TextArea txtObservaciones;
    @FXML private Label lblMensaje;
    @FXML private Button btnGuardar;
    @FXML private Button btnLimpiar;
    @FXML private GridPane grdCentral;

    private static final String ESTILO_ERROR = "-fx-text-fill: #c62828;";
    private static final String ESTILO_OK = "-fx-text-fill: #2e7d32;";

    @FXML
    public void initialize() {
        cmbAbono.getItems().addAll("Mensual", "Trimestral", "Anual");

        cmbAbono.valueProperty().addListener((obs, viejo, nuevo) -> calcular());
        chkEstudiante.selectedProperty().addListener((obs, viejo, nuevo) -> calcular());
        rbDomiciliacion.selectedProperty().addListener((obs, viejo, nuevo) -> calcular());

        calcular();
    }

    private void calcular() {
        if (cmbAbono.getValue() == null) {
            lblTotal.setText("Total: 0,00 €");
            return;
        }

        double abono = 0;

        if (cmbAbono.getValue().equals("Mensual")) {
            abono = 35;
        } else if (cmbAbono.getValue().equals("Trimestral")) {
            abono = 95;
        } else if (cmbAbono.getValue().equals("Anual")) {
            abono = 300;
        }

        if (chkEstudiante.isSelected()) {
            abono = abono - (abono * 0.15);
        }

        if (rbDomiciliacion.isSelected()) {
            abono = abono - 5;
        }

        lblTotal.setText(String.format("Total: %.2f €", abono));
    }

    @FXML
    void onGuardar(ActionEvent event) {
        if (txtNombre.getText().isBlank()) {
            mostrarError("El nombre no puede estar vacío.");
            txtNombre.requestFocus();
            return;
        }

        if (!txtDni.getText().matches("\\d{8}[A-Za-z]")) {
            mostrarError("El DNI debe tener 8 números y una letra.");
            txtDni.requestFocus();
            return;
        }

        if (cmbAbono.getValue() == null) {
            mostrarError("Debes elegir un tipo de abono.");
            cmbAbono.requestFocus();
            return;
        }

        Alert alerta = new Alert(Alert.AlertType.CONFIRMATION);
        alerta.setTitle("Confirmar datos");
        alerta.setHeaderText(null);
        alerta.setContentText("¿Dar de alta al socio " + txtNombre.getText()
                + "? " + lblTotal.getText());

        Optional<ButtonType> respuesta = alerta.showAndWait();

        if (respuesta.isPresent() && respuesta.get() == ButtonType.OK) {
            limpiar();
            lblMensaje.setStyle(ESTILO_OK);
            lblMensaje.setText("Socio dado de alta correctamente.");
        } else {
            mostrarError("Alta cancelada.");
        }
    }

    @FXML
    void onLimpiar(ActionEvent event) {
        limpiar();
    }

    private void limpiar() {
        txtNombre.clear();
        txtApellidos.clear();
        txtDni.clear();
        txtObservaciones.clear();
        dpNacimiento.setValue(null);
        cmbAbono.getSelectionModel().clearSelection();
        chkEstudiante.setSelected(false);
        chkSpinning.setSelected(false);
        chkYoga.setSelected(false);
        chkMusculacion.setSelected(false);
        rbManana.setSelected(true);
        rbTarjeta.setSelected(true);
        lblMensaje.setText("");
        calcular();
        txtNombre.requestFocus();
    }

    private void mostrarError(String mensaje) {
        lblMensaje.setStyle(ESTILO_ERROR);
        lblMensaje.setText(mensaje);
    }
}