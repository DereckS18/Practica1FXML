package ec.edu.espoch.calculadorainterfazfxml.controlador.interfaz;

import ec.edu.espoch.calculadorainterfazfxml.controlador.modelo.ControladorOperaciones;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;

/**
 * Controlador de la interfaz "Suma de dos números".
 *
 * @author EQUIPO
 */
public class InterfazPrincipalController {

    // Clases CSS (definidas en interfazprincipal.css)
    private static final String CLASE_CAMPO_ERROR = "campo-error";
    private static final String CLASE_PANEL_ERROR = "panel-error";
    private static final String CLASE_PANEL_EXITO = "panel-exito";
    private static final String CLASE_MENSAJE_ERROR = "mensaje-error";
    private static final String CLASE_MENSAJE_EXITO = "mensaje-exito";

    @FXML
    private AnchorPane rootPane;

    @FXML
    private TextField txtPrimerNumero;

    @FXML
    private TextField txtSegundoNumero;

    @FXML
    private Button btnLimpiar;

    @FXML
    private Button btnSumar;

    @FXML
    private VBox panelResultado;

    @FXML
    private Label lblResultado;

    @FXML
    private Label lblMensajeValidacion;

    private final DecimalFormat formatoNumero;
    
    ControladorOperaciones controladorModelo= new ControladorOperaciones();

    public InterfazPrincipalController() {
        // Formato legible, sin notación científica y con punto decimal estándar
        DecimalFormatSymbols simbolos = new DecimalFormatSymbols(Locale.US);
        this.formatoNumero = new DecimalFormat("#,##0.##########", simbolos);
    }

    
    @FXML
    private void initialize() {

    }

    @FXML
    private void onSumar() {
     String numOne=txtPrimerNumero.getText();
     String numTwo=txtSegundoNumero.getText();
     String respuesta=controladorModelo.controlarOperacion(numOne, numTwo);
     lblResultado.setText(respuesta);
    }

                                                                        
    @FXML
    private void onLimpiar() {
        txtPrimerNumero.setText("");
        txtSegundoNumero.setText("");
    }

    private void restablecerEstadoVisual() {
        panelResultado.getStyleClass().removeAll(CLASE_PANEL_ERROR, CLASE_PANEL_EXITO);
        lblMensajeValidacion.getStyleClass().removeAll(CLASE_MENSAJE_ERROR, CLASE_MENSAJE_EXITO);
        lblResultado.setText("—");
        lblMensajeValidacion.setText("");
    }

    private void configurarLimpiezaAlEditar(TextField campo) {
        campo.textProperty().addListener((obs, valorAnterior, valorNuevo)
                -> campo.getStyleClass().remove(CLASE_CAMPO_ERROR));
    }
    
   
}
