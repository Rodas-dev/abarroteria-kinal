package main.java.com.ingsf.abarroteria.repository;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Connection;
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
                        rs.getBigDecimal("precio"),
                        rs.getString("descripcion")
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

    // Método para actualizar el stock y la descripción de un producto
    public boolean actualizarStockYDescripcion(Producto producto) {
        String sql = "UPDATE productos SET stock = ?, descripcion = ? WHERE id_producto = ?";

        try (
            Connection conn = DataBaseConnection.getDataBaseConnection();
            PreparedStatement pstm = conn.prepareStatement(sql)
        ) {
            pstm.setInt(1, producto.getStock());
            pstm.setString(2, producto.getDescripcion());
            pstm.setString(3, producto.getIdProducto());

            int filasAfectadas = pstm.executeUpdate();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.err.println("ERROR AL ACTUALIZAR EL PRODUCTO");
            System.err.println("Mensaje: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
}


 