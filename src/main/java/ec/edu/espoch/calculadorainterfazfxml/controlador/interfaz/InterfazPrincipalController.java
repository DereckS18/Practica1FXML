package ec.edu.espoch.calculadorainterfazfxml.controlador.interfaz;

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

    public InterfazPrincipalController() {
        // Formato legible, sin notación científica y con punto decimal estándar
        DecimalFormatSymbols simbolos = new DecimalFormatSymbols(Locale.US);
        this.formatoNumero = new DecimalFormat("#,##0.##########", simbolos);
    }

    /**
     * Se ejecuta automáticamente tras cargar el FXML.
     * Quita el estado de error de un campo cuando el usuario vuelve a escribir.
     */
    @FXML
    private void initialize() {
        configurarLimpiezaAlEditar(txtPrimerNumero);
        configurarLimpiezaAlEditar(txtSegundoNumero);
        restablecerEstadoVisual();
    }

    /**
     * Acción del botón "Sumar" (onAction="#onSumar").
     */
    @FXML
    private void onSumar() {
        limpiarEstilosErrorCampos();

        String textoPrimero = txtPrimerNumero.getText() == null ? "" : txtPrimerNumero.getText().trim();
        String textoSegundo = txtSegundoNumero.getText() == null ? "" : txtSegundoNumero.getText().trim();

        BigDecimal primerNumero = validarYParsearNumero(textoPrimero, txtPrimerNumero, "primer número");
        if (primerNumero == null) {
            return;
        }
        BigDecimal segundoNumero = validarYParsearNumero(textoSegundo, txtSegundoNumero, "segundo número");
        if (segundoNumero == null) {
            return;
        }

        BigDecimal suma = primerNumero.add(segundoNumero);
        lblResultado.setText(formatoNumero.format(suma));
        aplicarEstadoResultadoExito("Suma calculada correctamente.");
    }

    /**
     * Acción del botón "Limpiar" (onAction="#onLimpiar").
     */
    @FXML
    private void onLimpiar() {
        txtPrimerNumero.clear();
        txtSegundoNumero.clear();
        limpiarEstilosErrorCampos();
        restablecerEstadoVisual();
        txtPrimerNumero.requestFocus();
    }

    /**
     * Valida que el texto no esté vacío y represente un número decimal válido.
     * Devuelve null (y marca el error en pantalla) si no lo es.
     */
    private BigDecimal validarYParsearNumero(String valor, TextField campo, String nombreCampo) {
        if (valor.isEmpty()) {
            marcarErrorCampo(campo, "Ingrese un valor en el campo " + nombreCampo + ".");
            return null;
        }

        // Permite coma decimal convirtiéndola a punto
        String normalizado = valor.replace(',', '.');

        try {
            return new BigDecimal(normalizado);
        } catch (NumberFormatException ex) {
            marcarErrorCampo(campo, "El valor del " + nombreCampo + " no es un número válido.");
            return null;
        }
    }

    private void marcarErrorCampo(TextField campo, String mensajeError) {
        if (!campo.getStyleClass().contains(CLASE_CAMPO_ERROR)) {
            campo.getStyleClass().add(CLASE_CAMPO_ERROR);
        }
        lblResultado.setText("—");
        aplicarEstadoResultadoError(mensajeError);
        campo.requestFocus();
    }

    private void limpiarEstilosErrorCampos() {
        txtPrimerNumero.getStyleClass().remove(CLASE_CAMPO_ERROR);
        txtSegundoNumero.getStyleClass().remove(CLASE_CAMPO_ERROR);
    }

    private void aplicarEstadoResultadoExito(String mensaje) {
        panelResultado.getStyleClass().removeAll(CLASE_PANEL_ERROR, CLASE_PANEL_EXITO);
        panelResultado.getStyleClass().add(CLASE_PANEL_EXITO);

        lblMensajeValidacion.getStyleClass().removeAll(CLASE_MENSAJE_ERROR, CLASE_MENSAJE_EXITO);
        lblMensajeValidacion.getStyleClass().add(CLASE_MENSAJE_EXITO);
        lblMensajeValidacion.setText(mensaje);
    }

    private void aplicarEstadoResultadoError(String mensaje) {
        panelResultado.getStyleClass().removeAll(CLASE_PANEL_ERROR, CLASE_PANEL_EXITO);
        panelResultado.getStyleClass().add(CLASE_PANEL_ERROR);

        lblMensajeValidacion.getStyleClass().removeAll(CLASE_MENSAJE_ERROR, CLASE_MENSAJE_EXITO);
        lblMensajeValidacion.getStyleClass().add(CLASE_MENSAJE_ERROR);
        lblMensajeValidacion.setText(mensaje);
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
