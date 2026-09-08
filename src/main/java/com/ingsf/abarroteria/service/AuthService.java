package main.java.com.ingsf.abarroteria.service;

import main.java.com.ingsf.abarroteria.dto.request.LoginDTORequest;
import main.java.com.ingsf.abarroteria.dto.request.RegisterDTORequest;
import main.java.com.ingsf.abarroteria.dto.response.LoginDTOResponse;
import main.java.com.ingsf.abarroteria.dto.response.RegisterDTOResponse;
import main.java.com.ingsf.abarroteria.model.Usuario;
import main.java.com.ingsf.abarroteria.repository.AuthRepository;
import main.java.com.ingsf.abarroteria.security.BCrypt;

public class AuthService {
    private final AuthRepository authRepository;

    public AuthService(AuthRepository authRepository) {
        this.authRepository = authRepository;
    }

    public LoginDTOResponse login(LoginDTORequest request){
        if(request == null){
            throw new RuntimeException("Los datos están vacios");
        }else if(request.getEmail() == null || request.getPassword() == null){
            throw new RuntimeException("Uno o los dos campos están vacios");           
        }else if(request.getEmail().isEmpty() || request.getPassword().isEmpty()){
            throw new RuntimeException("No puedes dejar compos en blanco");
        }
        LoginDTOResponse response = authRepository.findUserByEmail(request);
        if(response.getContrasenaHash() == null){
            throw new RuntimeException("No se ha podido concretar la operación.");
        }else{
            if(BCrypt.checkpw(request.getPassword(), response.getContrasenaHash())){
                return response; 
            }
        }
        return null;
    }

    public RegisterDTOResponse registrar(RegisterDTORequest request) {
        if (request == null) {
            return new RegisterDTOResponse(false, "Los datos están vacíos");
        }
        if (esVacio(request.getNombre()) || esVacio(request.getApellido())
                || esVacio(request.getEmail()) || esVacio(request.getPassword())
                || esVacio(request.getConfirmarPassword())) {
            return new RegisterDTOResponse(false, "No puedes dejar campos en blanco");
        }
        if (!request.getPassword().equals(request.getConfirmarPassword())) {
            return new RegisterDTOResponse(false, "Las contraseñas no coinciden");
        }
        if (authRepository.existeEmail(request.getEmail())) {
            return new RegisterDTOResponse(false, "Ya existe un usuario registrado con ese email");
        }

        String contrasenaHash = BCrypt.hashpw(request.getPassword(), BCrypt.gensalt());
        Usuario usuario = new Usuario(
                request.getNombre(),
                request.getApellido(),
                request.getEmail(),
                contrasenaHash,
                0
        );

        boolean guardado = authRepository.registrarUsuario(usuario);
        if (guardado) {
            return new RegisterDTOResponse(true, "Usuario registrado correctamente");
        }
        return new RegisterDTOResponse(false, "No se ha podido concretar el registro");
    }

    private boolean esVacio(String valor) {
        return valor == null || valor.trim().isEmpty();
    }
}