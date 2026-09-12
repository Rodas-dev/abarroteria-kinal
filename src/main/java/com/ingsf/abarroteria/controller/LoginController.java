package main.java.com.ingsf.abarroteria.controller;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.animation.FadeTransition;
import javafx.animation.Interpolator;
import javafx.animation.ParallelTransition;
import javafx.animation.RotateTransition;
import javafx.animation.ScaleTransition;
import javafx.animation.TranslateTransition;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.util.Duration;
import main.java.com.ingsf.abarroteria.dto.request.LoginDTORequest;
import main.java.com.ingsf.abarroteria.dto.response.LoginDTOResponse;
import main.java.com.ingsf.abarroteria.service.AuthService;
import main.java.com.ingsf.abarroteria.util.SceneManager;

public class LoginController implements Initializable {

    private final AuthService authService;
    private final SceneManager sceneManager;

    @FXML
    private Button btnIniciarSesion;

    @FXML
    private Button btnRegistrar;

    @FXML
    private TextField txtFieldEmail;

    @FXML
    private PasswordField txtFieldPassword;

    @FXML
    private ImageView imgCarrito;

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

        LoginDTOResponse response;

        try {

            LoginDTORequest request = new LoginDTORequest(
                    txtFieldEmail.getText(),
                    txtFieldPassword.getText()
            );

            response = authService.login(request);

        } catch (Exception ex) {

            sceneManager.showAlertlnfo(
                    "Error",
                    "No se pudo iniciar sesión",
                    ex.getMessage(),
                    javafx.scene.control.Alert.AlertType.ERROR
            );

            return;
        }

        if (response == null) {

            sceneManager.showAlertlnfo(
                    "Error",
                    "Credenciales incorrectas",
                    "El correo o la contraseña no son correctos.",
                    javafx.scene.control.Alert.AlertType.ERROR
            );

            return;
        }

        btnIniciarSesion.setDisable(true);
        btnRegistrar.setDisable(true);

        ScaleTransition escala = new ScaleTransition(
                Duration.millis(1200),
                imgCarrito
        );

        escala.setFromX(1.0);
        escala.setFromY(1.0);
        escala.setToX(2.4);
        escala.setToY(2.4);
        escala.setInterpolator(Interpolator.EASE_BOTH);

        TranslateTransition movimiento = new TranslateTransition(
                Duration.millis(1200),
                imgCarrito
        );

        movimiento.setFromX(0);
        movimiento.setToX(-270);
        movimiento.setFromY(0);
        movimiento.setToY(5);
        movimiento.setInterpolator(Interpolator.EASE_BOTH);

        RotateTransition giro = new RotateTransition(
                Duration.millis(1200),
                imgCarrito
        );

        giro.setFromAngle(0);
        giro.setToAngle(-5);
        giro.setInterpolator(Interpolator.EASE_BOTH);

        ParallelTransition movimientoPrincipal = new ParallelTransition(
                escala,
                movimiento,
                giro
        );

        movimientoPrincipal.setOnFinished(event -> {

            FadeTransition desaparicion = new FadeTransition(
                    Duration.millis(600),
                    imgCarrito.getScene().getRoot()
            );

            desaparicion.setFromValue(1.0);
            desaparicion.setToValue(0.0);
            desaparicion.setInterpolator(Interpolator.EASE_IN);

            desaparicion.setOnFinished(e -> {

                try {

                    sceneManager.showDashboardView();

                } catch (Exception ex) {

                    ex.printStackTrace();

                    btnIniciarSesion.setDisable(false);
                    btnRegistrar.setDisable(false);

                    sceneManager.showAlertlnfo(
                            "Error",
                            "Error al abrir el Dashboard",
                            "No fue posible cargar la pantalla principal.\n\n"
                            + ex.getMessage(),
                            javafx.scene.control.Alert.AlertType.ERROR
                    );
                }
            });

            desaparicion.play();
        });

        movimientoPrincipal.play();
    }

    @FXML
    public void handleIrARegistro() {

        try {

            sceneManager.showRegisterView();

        } catch (Exception e) {

            e.printStackTrace();

            sceneManager.showAlertlnfo(
                    "Error",
                    "Error al abrir el registro",
                    "No fue posible cargar la pantalla de registro.\n\n"
                    + e.getMessage(),
                    javafx.scene.control.Alert.AlertType.ERROR
            );
        }
    }
}