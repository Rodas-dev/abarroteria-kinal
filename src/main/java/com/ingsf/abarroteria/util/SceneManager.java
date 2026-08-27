package main.java.com.ingsf.abarroteria.util;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import main.java.com.ingsf.abarroteria.controller.LoginController;
import main.java.com.ingsf.abarroteria.repository.AuthRepository;
import main.java.com.ingsf.abarroteria.service.AuthService;


public class SceneManager {
    //atributos
    private final Stage stage;
    //constructor
    public SceneManager(Stage stage ){
        this.stage = stage;
        
    }
    
   //metodos
    public void showLoginView()throws Exception{
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/main/resource/view/login-view.fxml"));
        
        loader.setControllerFactory(
        clazz ->{
        if(clazz == LoginController.class) {  
           AuthRepository authRepository = new AuthRepository();
           AuthService authService = new AuthService(authRepository);
           return new LoginController(authService, this);
        }
        try{
            return clazz.getDeclaredConstructor().newInstance();
        }catch(Exception e) {
            throw new RuntimeException("error al crear el constructor "+e.getMessage() );
        }
             
           } );
Parent root = loader.load();
Scene scene = new Scene(root, 600, 600);
stage.setScene(scene);
stage.centerOnScreen();
stage.show();
       
}
    
        
 }
