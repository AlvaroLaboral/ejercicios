package es.laboral.desin.centroSalud;

import java.io.IOException;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;



public class LoginController {

    @FXML
    private Button btnEntrar;

    @FXML
    private Button btnSalir;

    @FXML
    private Label lblContrasenia;

    @FXML
    private Label lblIncorrecto;

    @FXML
    private Label lblUsuario;

    @FXML
    private PasswordField pswContrasenia;

    @FXML
    private TextField txtUsuario;

    @FXML
    void onEntrar(ActionEvent event) throws IOException {
    	
    	Usuario u=ServicioUsuarios.login(txtUsuario.getText(), pswContrasenia.getText());
    	
    	if (txtUsuario.getText().isBlank()) {
    		lblIncorrecto.setText("Introduce nombre de usuario");
    		txtUsuario.clear();
    		txtUsuario.requestFocus();
    		return;
    	}
    	
    	
    	if (pswContrasenia.getText().isBlank()) {
    		lblIncorrecto.setText("Introduce contraseña");
    		pswContrasenia.clear();
      	    pswContrasenia.requestFocus();
    		return;
    	}
    	
    	if (u==null) {
    	    lblIncorrecto.setText("Usuario o contraseña incorrectos. Revisa los datos y vuelve a intentarlo.");
    	    pswContrasenia.clear();
    	    pswContrasenia.requestFocus();
    	    return;
    		
    		
    	}
    	
    	
    	if (u.getRol().equals("Administracion")) {
    	
    	Stage stage = (Stage) btnEntrar.getScene().getWindow();
        Parent raiz = FXMLLoader.load(App.class.getResource("Pantalla.fxml"));
        stage.setScene(new Scene(raiz));
    	}
    	
    	if (u.getRol().equals("Recepcion")) {
        	
    		Stage stage = (Stage) btnEntrar.getScene().getWindow();
    	    Parent raiz = FXMLLoader.load(App.class.getResource("Pantalla2.fxml"));
    	    stage.setScene(new Scene(raiz));
    		}
    	
    }
    
    
    



    @FXML
    void onSalir(ActionEvent event) {

    }

    private static Scene scene;
    
}
