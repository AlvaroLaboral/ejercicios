package es.laboral.desin.centroSalud;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckMenuItem;
import javafx.scene.control.Label;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuItem;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class AdminController {

	@FXML
	public void initialize() {
		
		colUsuario.setCellValueFactory(new PropertyValueFactory<>("usuario"));
		colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
		colRol.setCellValueFactory(new PropertyValueFactory<>("rol"));
		colActivo.setCellValueFactory(new PropertyValueFactory<>("activoTexto"));
		
		tblUsuarios.getItems().addAll(ServicioUsuarios.getUsuarios());
		
		System.out.println("initialize de Administración ejecutado");
		
		
		
		lblUsuarios.setText(ServicioUsuarios.getUsuarios().size() + (ServicioUsuarios.getUsuarios().size()==1 ? " usuario":" usuarios"));
		
		
	}

    @FXML
    private Button btnEliminar;

    @FXML
    private Button btnNuevoUsuario;

    @FXML
    private CheckMenuItem cmiBarraEstado;

    @FXML
    private TableColumn<Usuario, String> colActivo;

    @FXML
    private TableColumn<Usuario, String> colNombre;

    @FXML
    private TableColumn<Usuario, String> colRol;

    @FXML
    private TableColumn<Usuario, String> colUsuario;

    @FXML
    private Label lblSesion;

    @FXML
    private Label lblUsuarios;

    @FXML
    private Menu menuArchivo;

    @FXML
    private Menu menuAyuda;

    @FXML
    private Menu menuUsuarios;

    @FXML
    private MenuItem miAcercaDe;

    @FXML
    private MenuItem miCerrarSesion;

    @FXML
    private MenuItem miEditarUsuario;

    @FXML
    private MenuItem miEliminarUsuario;

    @FXML
    private MenuItem miNuevoUsuario;

    @FXML
    private MenuItem miSalir;

    @FXML
    private TableView<Usuario> tblUsuarios;

    @FXML
    private TextField txtBuscar;

}
