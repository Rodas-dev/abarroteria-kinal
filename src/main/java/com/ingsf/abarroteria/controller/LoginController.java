package main.java.com.ingsf.abarroteria.controller;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import main.java.com.ingsf.abarroteria.service.AuthService;
import main.java.com.ingsf.abarroteria.util.SceneManager;

public class LoginController implements Initializable {
    private final AuthService authService;
    private final SceneManager sceneManager;
    @FXML
    private Button btnIniciarSesion;
    @FXML
    private TextField txtFieldEmail;
    @FXML
    private PasswordField txtFieldPassword;
    public LoginController(
            AuthService authService,
            SceneManager sceneManager) {
        this.authService = authService;
        this.sceneManager = sceneManager;
    }

    @Override
    public void initialize(URL url, ResourceBundle rb) {
    }

    @FXML
    public void handleLogin() {
        try {
            sceneManager.showDashboardView();
        } catch (Exception e) {
            e.printStackTrace();
            sceneManager.showAlertlnfo(
                    "Error",
                    "Error al abrir el Dashboard",
                    "No fue posible cargar la pantalla principal.\n\n"
                    + e.getMessage(),
                    javafx.scene.control.Alert.AlertType.ERROR
            );
        }
    }
    @FXML
private Button btnRegistrar;

@FXML
public void handleIrARegistro() {
    try {
        sceneManager.showRegisterView();
    } catch (Exception e) {
        e.printStackTrace();
        sceneManager.showAlertlnfo(
                "Error",
                "Error al abrir el registro",
                "No fue posible cargar la pantalla de registro.\n\n" + e.getMessage(),
                javafx.scene.control.Alert.AlertType.ERROR
        );
    }
}

}
