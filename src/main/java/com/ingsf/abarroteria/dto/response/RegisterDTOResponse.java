package main.java.com.ingsf.abarroteria.dto.response;

public class RegisterDTOResponse {

    private boolean exito;
    private String mensaje;

    public RegisterDTOResponse(boolean exito, String mensaje) {
        this.exito = exito;
        this.mensaje = mensaje;
    }

    public boolean isExito() {
        return exito;
    }

    public void setExito(boolean exito) {
        this.exito = exito;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }
}