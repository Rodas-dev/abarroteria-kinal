package main.java.com.ingsf.abarroteria.repository;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import main.java.com.ingsf.abarroteria.config.DataBaseConnection;
import main.java.com.ingsf.abarroteria.model.Producto;

public class ProductoRepository {

    public ObservableList<Producto> findAll() {

        String sql = "SELECT * FROM productos";

        ObservableList<Producto> lista =
                FXCollections.observableArrayList();

        try (
            PreparedStatement pstm =
                    DataBaseConnection
                            .getDataBaseConnection()
                            .prepareStatement(sql);

            ResultSet rs = pstm.executeQuery()
        ) {

            while (rs.next()) {

                lista.add(
                    new Producto(
                        rs.getString("id_producto"),
                        rs.getString("nombre_producto"),
                        rs.getInt("stock"),
                        rs.getBigDecimal("precio")
                    )
                );
            }

            return lista;

        } catch (SQLException e) {

            System.err.println("ERROR EN EL PRODUCTO-REPOSITORY");
            System.err.println("Mensaje: " + e.getMessage());
            System.err.println("Código SQL: " + e.getErrorCode());
            System.err.println("Estado SQL: " + e.getSQLState());

            e.printStackTrace();

            throw new RuntimeException(
                    "Error al consultar los productos: "
                    + e.getMessage(),
                    e
            );
        }
    }
}

 