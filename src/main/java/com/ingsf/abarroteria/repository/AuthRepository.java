
package main.java.com.ingsf.abarroteria.repository;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import main.java.com.ingsf.abarroteria.config.DataBaseConnection;
import main.java.com.ingsf.abarroteria.dto.request.LoginDTORequest;
import main.java.com.ingsf.abarroteria.dto.response.LoginDTOResponse;
import main.java.com.ingsf.abarroteria.model.Usuario;

public class AuthRepository {

    private static final int ID_ROL_POR_DEFECTO = 2;

    public LoginDTOResponse findUserByEmail(LoginDTORequest request){
        String sql = "select u.nombre, u.apellido, u.contrasena_hash, r.nombre_rol from usuarios as u\n" +
                            "inner join roles as r\n" +
                            "on u.id_rol = r.id_rol\n" +
                            "where u.email = ?";
        try(PreparedStatement pstm = DataBaseConnection.getDataBaseConnection().prepareCall(sql)){
            pstm.setString(1, request.getEmail());
            ResultSet rs = pstm.executeQuery();
            if(rs.next()){
                return new LoginDTOResponse(
                rs.getString("nombre"),
                rs.getString("apellido"),
                rs.getString("contrasena_hash"),
                rs.getString("nombre_rol")
                );
            }
        }catch(SQLException e){
                    System.out.println("Error al buscar el usuario.");
                    }
        return null;
    }

    public boolean existeEmail(String email) {
        String sql = "select id_usuario from usuarios where email = ?";
        try (PreparedStatement pstm = DataBaseConnection.getDataBaseConnection().prepareCall(sql)) {
            pstm.setString(1, email);
            ResultSet rs = pstm.executeQuery();
            return rs.next();
        } catch (SQLException e) {
            System.out.println("Error al validar el email.");
        }
        return false;
    }

    public boolean registrarUsuario(Usuario usuario) {
        String sql = "insert into usuarios (nombre, apellido, email, contrasena_hash, id_rol) values (?, ?, ?, ?, ?)";
        try (PreparedStatement pstm = DataBaseConnection.getDataBaseConnection().prepareCall(sql)) {
            pstm.setString(1, usuario.getNombre());
            pstm.setString(2, usuario.getApellido());
            pstm.setString(3, usuario.getEmail());
            pstm.setString(4, usuario.getContrasenaHash());
            pstm.setInt(5, usuario.getIdRol() > 0 ? usuario.getIdRol() : ID_ROL_POR_DEFECTO);
            return pstm.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al registrar el usuario.");
        }
        return false;
    }
}