module ec.edu.espoch.calculadorainterfazfxml {
    requires javafx.controls;
    requires javafx.fxml;

    // El paquete principal debe ser accesible para JavaFX (lanzar la Application)
    exports ec.edu.espoch.calculadorainterfazfxml;

    // FXMLLoader necesita reflexión sobre el controlador (@FXML) y acceso al .fxml/.css
    // que viven en este mismo paquete (carpeta resources).
    opens ec.edu.espoch.calculadorainterfazfxml.controlador.interfaz to javafx.fxml;
}
