package ec.edu.espoch.calculadorainterfazfxml;

import ec.edu.espoch.calculadorainterfazfxml.controlador.interfaz.InterfazPrincipalController;
import java.io.IOException;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * Aplicación JavaFX: suma de dos números.
 */
public class App extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader loader = new FXMLLoader(
                InterfazPrincipalController.class.getResource("InterfazPrincipal.fxml"));
        Parent raiz = loader.load();

        stage.setTitle("Suma de dos números");
        stage.setScene(new Scene(raiz));
        stage.setMinWidth(420);
        stage.setMinHeight(380);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
