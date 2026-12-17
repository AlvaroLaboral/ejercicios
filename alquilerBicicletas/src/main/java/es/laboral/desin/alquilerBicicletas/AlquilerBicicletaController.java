package es.laboral.desin.alquilerBicicletas;

import java.time.LocalDate;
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
import javafx.scene.control.ListView;
import javafx.scene.control.RadioButton;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;

public class AlquilerBicicletaController {

	@FXML
	public void initialize() {
		cmbBici.getItems().addAll("Paseo","Montaña", "Eléctrica");
		spnHoras.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 8, 1));
		lvAlquileres.setPlaceholder(new Label("Todavía no hay alquileres"));
		dpFecha.setValue(LocalDate.now());

		// NUEVO: Eliminar desactivado si no hay nada seleccionado en la lista
		// (quita el disable="true" del FXML, que ya lo hace esto)
		btnEliminar.disableProperty().bind(lvAlquileres.getSelectionModel().selectedItemProperty().isNull());

		cmbBici.valueProperty().addListener((obs, viejo, nuevo) -> calcular());
		spnHoras.valueProperty().addListener((obs, viejo, nuevo) -> calcular());
		chkCandado.selectedProperty().addListener((obs, viejo, nuevo) -> calcular());
		chkCasco.selectedProperty().addListener((obs, viejo, nuevo) -> calcular());
		rbCompleto.selectedProperty().addListener((obs, viejo, nuevo) -> calcular());

		calcular();
	}

	private void calcular() {

		if (cmbBici.getValue()==null) {

            lblTotal.setText("Importe: 0,00 €");
            return;

		}

		double precio=0;

		if (spnHoras.getValue() < 4) {


		if (cmbBici.getValue().equals("Paseo")) precio=5*spnHoras.getValue();
		else if (cmbBici.getValue().equals("Montaña")) precio=8 *spnHoras.getValue();
		else if (cmbBici.getValue().equals("Eléctrica")) precio=12 *spnHoras.getValue();

		}

		else {
			if (cmbBici.getValue().equals("Paseo")) precio=(5-(5*0.1))*spnHoras.getValue();
			else if (cmbBici.getValue().equals("Montaña")) precio=(8-(8*0.1)) *spnHoras.getValue();
			else if (cmbBici.getValue().equals("Eléctrica")) precio=(12-(12*0.1)) *spnHoras.getValue();

		}


        if (chkCandado.isSelected()) {
        	precio=precio+1;
        }

        if (chkCasco.isSelected()) {
        	precio=precio+2;
        }

        if (rbCompleto.isSelected()) {
        	precio=precio+3;

        }

		lblTotal.setText(String.format("Importe: %.2f €", precio));

	}

	// NUEVO: actualiza el "N alquileres" de debajo de la lista
	private void actualizarResumen() {
		lblAlquleres.setText(lvAlquileres.getItems().size() + " alquileres");
	}


    @FXML
    private Button btnAlquilar;

    @FXML
    private Button btnEliminar;

    @FXML
    private Button btnLimipiar;

    @FXML
    private CheckBox chkCandado;

    @FXML
    private CheckBox chkCasco;

    @FXML
    private ComboBox<String> cmbBici;

    @FXML
    private DatePicker dpFecha;

    @FXML
    private Label lblAlquleres;

    @FXML
    private Label lblMensaje;

    @FXML
    private Label lblTotal;

    @FXML
    private ListView<String> lvAlquileres;

    @FXML
    private RadioButton rbBasico;

    @FXML
    private RadioButton rbCompleto;

    @FXML
    private Spinner<Integer> spnHoras;

    @FXML
    private ToggleGroup tgSeguro;

    @FXML
    private TextField txtCliente;

    @FXML
    private TextField txtDni;

    @FXML
    void onAlquilar(ActionEvent event) {

    	if (txtCliente.getText().isBlank()) {
    		lblMensaje.setStyle("-fx-text-fill:Red;");
    		lblMensaje.setText("El cliente no puede estar vacío.");
    		txtCliente.requestFocus();   // NUEVO: foco al campo que falla
    		return;
    	}

    	if (!txtDni.getText().matches("\\d{8}[A-Za-z]")) {
    		lblMensaje.setStyle("-fx-text-fill:Red;");
    		lblMensaje.setText("El DNI debe tener 8 números y una letra.");
    		txtDni.requestFocus();
    		return;
    	}

    	// NUEVO: primero comprobar null, si no revienta al borrar la fecha
    	if (dpFecha.getValue()==null || dpFecha.getValue().isBefore(LocalDate.now())) {
    		lblMensaje.setStyle("-fx-text-fill:Red;");
    		lblMensaje.setText("La fecha no puede ser anterior a hoy.");
    		dpFecha.requestFocus();
    		return;

    	}

    	if (cmbBici.getValue() == null) {
    		lblMensaje.setStyle("-fx-text-fill:Red;");
    		lblMensaje.setText("Debes elegir una bicicleta.");
    		cmbBici.requestFocus();
            return;
        }

    	// lblTotal ya tiene "Importe: XX,XX €", así que quito "Importe: " para la línea
    	lvAlquileres.getItems().add(txtCliente.getText() + " · " + cmbBici.getValue() + " · " +
    	spnHoras.getValue() + " h · " + lblTotal.getText().replace("Importe: ", ""));

    	// NUEVO: resumen, limpiar y mensaje verde (en este orden: limpiar borra el mensaje)
    	actualizarResumen();
    	limpiar();
    	lblMensaje.setStyle("-fx-text-fill: #2e7d32;");
    	lblMensaje.setText("Alquiler añadido.");

    }

    // NUEVO: botón Eliminar (en el FXML: onAction="#onEliminar")
    @FXML
    void onEliminar(ActionEvent event) {

    	String seleccionado = lvAlquileres.getSelectionModel().getSelectedItem();

    	Alert alerta = new Alert(Alert.AlertType.CONFIRMATION);
    	alerta.setTitle("Eliminar alquiler");
    	alerta.setHeaderText(null);
    	alerta.setContentText("¿Eliminar este alquiler?\n" + seleccionado);

    	Optional<ButtonType> respuesta = alerta.showAndWait();

    	if (respuesta.isPresent() && respuesta.get() == ButtonType.OK) {
    		lvAlquileres.getItems().remove(seleccionado);
    		actualizarResumen();
    	}
    }

    @FXML
    void onLimpiar(ActionEvent event) {
    	limpiar();
    }

    // NUEVO: deja todo como al abrir. La lista NO se toca.
    private void limpiar() {
    	txtCliente.clear();
    	txtDni.clear();
    	dpFecha.setValue(LocalDate.now());
    	cmbBici.getSelectionModel().clearSelection();
    	spnHoras.getValueFactory().setValue(1);
    	chkCasco.setSelected(false);
    	chkCandado.setSelected(false);
    	rbBasico.setSelected(true);
    	lblMensaje.setText("");
    	calcular();
    	txtCliente.requestFocus();
    }

}