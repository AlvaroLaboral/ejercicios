package es.laboral.desin.pizzeria;

import java.util.Optional;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;

public class PizzeriaController {
	

	
	
	
	@FXML
	public void initialize() {
		
		 lblMensaje.setStyle("-fx-text-fill:Red;");
		cmbPizza.getItems().addAll( "Margarita", "Barbacoa", "Cuatro quesos");
		spnCantidad.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 9999, 1));
		
		cmbPizza.valueProperty().addListener((obs, viejo, nuevo) -> calcular());
		rbFamiliar.selectedProperty().addListener((obs, viejo, nuevo) -> calcular());
		chkQueso.selectedProperty().addListener((obs, viejo, nuevo) -> calcular());
		chkBacon.selectedProperty().addListener((obs, viejo, nuevo) -> calcular());
		chkChampiniones.selectedProperty().addListener((obs, viejo, nuevo) -> calcular());
		spnCantidad.valueProperty().addListener((obs, viejo, nuevo) -> calcular());
		rbDomicilio.selectedProperty().addListener((obs, viejo, nuevo) -> calcular());
		
		txtDireccion.disableProperty().bind(rbDomicilio.selectedProperty().not());
		
		calcular();
		
		
	}
	
	
	
	private void calcular() {
		
        if (cmbPizza.getValue() == null) {
            lblTotal.setText("Total: 0,00 €");
            return;
        }
		
        double precio=0;
        
        
        if (cmbPizza.getValue().equals("Margarita")) precio=8; 
        else if (cmbPizza.getValue().equals("Barbacoa")) precio=10;
        else if (cmbPizza.getValue().equals("Cuatro quesos")) precio=11;
        
        
        
        
        if (rbFamiliar.isSelected()) {
        	precio=precio+4;
        	
        }
        
        if (chkQueso.isSelected()) {
        	precio=precio+1.50;
        }
		
        if (chkBacon.isSelected()) {
        	precio=precio+1.50;
        }
        
        if (chkChampiniones.isSelected()) {
        	precio=precio+1;
        }
        
        precio=precio*spnCantidad.getValue();
        
        if (rbDomicilio.isSelected()) {
        precio=precio+2.5;	
        	
        }
        
        
        
        
        
        lblTotal.setText(String.format("Total: %.2f €", precio));
        
	}

    @FXML
    private Button btnLimpiar;

    @FXML
    private Button btnPedido;

    @FXML
    private CheckBox chkBacon;

    @FXML
    private CheckBox chkChampiniones;

    @FXML
    private CheckBox chkQueso;

    @FXML
    private ComboBox<String> cmbPizza;

    @FXML
    private RadioButton rbDomicilio;

    @FXML
    private RadioButton rbFamiliar;

    @FXML
    private RadioButton rbMediana;

    @FXML
    private RadioButton rbRecoger;

    @FXML
    private Spinner<Integer> spnCantidad;

    @FXML
    private ToggleGroup tgEntrega;

    @FXML
    private ToggleGroup tgTamano;

    @FXML
    private TextArea txtComentarios;

    @FXML
    private TextField txtDireccion;

    @FXML
    private Label lblMensaje;

    @FXML
    private TextField txtNombre;

    @FXML
    private TextField txtTelefono;

    @FXML
    private Label lblTotal;

    @FXML
    void onHacerPedido(ActionEvent event) {
    	
    	if (txtNombre.getText().isBlank()) {
    		lblMensaje.setText("El nombre no puede estar vacío.");
    		return;
    	}

    	if (txtTelefono.getText().length()!=9) {
    		lblMensaje.setText("El teléfono debe tener 9 números.");
    		return;
    	}
    	
    	if (cmbPizza.getValue()==null) {
    		lblMensaje.setText("Debes elegir una pizza.");
    		return;
    	}
    	
    	if (rbDomicilio.isSelected()&& txtDireccion.getText().isBlank() ) {
    		
    		lblMensaje.setText("Para envío a domicilio hace falta la dirección.");
    		return;
    		
    	}
    	
    	
    	  Alert alerta = new Alert(Alert.AlertType.CONFIRMATION);
          alerta.setTitle("Confirmar pedido");
          alerta.setHeaderText(null);
          alerta.setContentText("¿confirnmar pedido de " + txtNombre.getText()
                  + "? " + lblTotal.getText());

          Optional<ButtonType> respuesta = alerta.showAndWait();

          if (respuesta.isPresent() && respuesta.get() == ButtonType.OK) {
          
          lblMensaje.setStyle("-fx-text-fill: #2e7d32;");
          lblMensaje.setText("Pedido registrado");
             limpiar();
          }
          else {
        	  
        	  lblMensaje.setStyle("-fx-text-fill:Red;");
          lblMensaje.setText("Pedido Cancelado");
          }
    }
    
    
          private void limpiar() {
          txtNombre.clear();
          txtTelefono.clear();
          cmbPizza.getSelectionModel().clearSelection();
          rbMediana.setSelected(true);
          rbFamiliar.setSelected(false);
          chkQueso.setSelected(false);
          chkBacon.setSelected(false);
          chkChampiniones.setSelected(false);
          spnCantidad.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 9999, 1));
          rbRecoger.setSelected(true);
          rbDomicilio.setSelected(false);
          txtDireccion.clear();
          txtComentarios.clear();
          }
    

    @FXML
    void onLimpiar(ActionEvent event) {

    }

}
