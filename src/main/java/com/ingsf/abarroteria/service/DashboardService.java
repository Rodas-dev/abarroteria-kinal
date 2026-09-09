package main.java.com.ingsf.abarroteria.service;

import javafx.collections.ObservableList;

import main.java.com.ingsf.abarroteria.model.Producto;
import main.java.com.ingsf.abarroteria.repository.ProductoRepository;

public class DashboardService {
    private final ProductoRepository productoRepository;
    public DashboardService(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    public ObservableList<Producto> findProducto() {
        ObservableList<Producto> productos =
                productoRepository.findAll();
        if (productos == null || productos.isEmpty()) {
            System.out.println("No hay productos registrados.");

        }

        return productos;
    }

    public boolean actualizarStockYDescripcion(Producto producto) {
        return productoRepository.actualizarStockYDescripcion(producto);
    }

    public boolean actualizarNombreYPrecio(Producto producto) {
        return productoRepository.actualizarNombreYPrecio(producto);
    }

    public boolean eliminarProducto(String idProducto) {
        return productoRepository.eliminar(idProducto);
    }
}