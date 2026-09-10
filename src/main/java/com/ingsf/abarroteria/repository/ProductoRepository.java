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

        String sql = "SELECT * FROM producto";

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
                        rs.getInt("stock_producto"),
                        rs.getBigDecimal("precio_producto"),
                        rs.getString("descripcion_producto")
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

    public boolean actualizarStockYDescripcion(Producto producto) {
        String sql = "UPDATE producto SET stock_producto = ?, descripcion_producto = ? WHERE id_producto = ?";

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

    public boolean actualizarNombreYPrecio(Producto producto) {
        String sql = "UPDATE producto SET nombre_producto = ?, precio_producto = ? WHERE id_producto = ?";

        try (
            Connection conn = DataBaseConnection.getDataBaseConnection();
            PreparedStatement pstm = conn.prepareStatement(sql)
        ) {
            pstm.setString(1, producto.getNombreProducto());
            pstm.setBigDecimal(2, producto.getPrecio());
            pstm.setString(3, producto.getIdProducto());

            int filasAfectadas = pstm.executeUpdate();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.err.println("ERROR AL ACTUALIZAR NOMBRE Y PRECIO");
            System.err.println("Mensaje: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    public boolean eliminar(String idProducto) {
        String sql = "DELETE FROM producto WHERE id_producto = ?";

        try (
            Connection conn = DataBaseConnection.getDataBaseConnection();
            PreparedStatement pstm = conn.prepareStatement(sql)
        ) {
            pstm.setString(1, idProducto);

            int filasAfectadas = pstm.executeUpdate();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.err.println("ERROR AL ELIMINAR EL PRODUCTO");
            System.err.println("Mensaje: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
}