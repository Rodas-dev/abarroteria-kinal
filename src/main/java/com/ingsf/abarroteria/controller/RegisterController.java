package main.java.com.ingsf.abarroteria.controller;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import main.java.com.ingsf.abarroteria.dto.request.RegisterDTORequest;
import main.java.com.ingsf.abarroteria.dto.response.RegisterDTOResponse;
import main.java.com.ingsf.abarroteria.service.AuthService;
import main.java.com.ingsf.abarroteria.util.SceneManager;

public class RegisterController implements Initializable {

    private final AuthService authService;
    private final SceneManager sceneManager;

    @FXML
    private TextField txtFieldNombre;
    @FXML
    private TextField txtFieldApellido;
    @FXML
    private TextField txtFieldEmail;
    @FXML
    private TextField txtFieldPassword;
    @FXML
    private TextField txtFieldConfirmarPassword;
    @FXML
    private Button btnRegistrar;
    @FXML
    private Button btnVolver;

    public RegisterController(AuthService authService, SceneManager sceneManager) {
        this.authService = authService;
        this.sceneManager = sceneManager;
    }

    @Override
    public void initialize(URL url, ResourceBundle rb) {
    }

    @FXML
    public void handleRegistrar() {
        RegisterDTORequest request = new RegisterDTORequest(
                txtFieldNombre.getText(),
                txtFieldApellido.getText(),
                txtFieldEmail.getText(),
                txtFieldPassword.getText(),
                txtFieldConfirmarPassword.getText()
        );

        RegisterDTOResponse response = authService.registrar(request);

        if (response.isExito()) {
            sceneManager.showAlertlnfo(
                    "Registro exitoso",
                    "Éxito",
                    response.getMensaje(),
                    AlertType.INFORMATION
            );
            try {
                sceneManager.showLoginView();
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            sceneManager.showAlertlnfo(
                    "No se pudo registrar",
                    "Error",
                    response.getMensaje(),
                    AlertType.ERROR
            );
        }
    }

    @FXML
    public void handleVolver() {
        try {
            sceneManager.showLoginView();
        } catch (Exception e) {
            e.printStackTrace();
            sceneManager.showAlertlnfo(
                    "Error",
                    "Error al volver al login",
                    "No fue posible cargar la pantalla de inicio de sesión.\n\n" + e.getMessage(),
                    AlertType.ERROR
            );
        }
    }
}