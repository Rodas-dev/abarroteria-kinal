package main.java.com.ingsf.abarroteria.service;

import javafx.collections.ObservableList;
import main.java.com.ingsf.abarroteria.model.Producto;
import main.java.com.ingsf.abarroteria.repository.ProductoRepository;

public class DashboardService {
    private final ProductoRepository productoRepository;
    public DashboardService(ProductoRepository productoRepository){
        this.productoRepository = productoRepository;
    }
    
    
    public ObservableList<Producto> findProducto(){
        if(productoRepository.findAll() == null) {
            throw new RuntimeException("Sin productos");
        }else{
            return productoRepository.findAll();
        }
    }
}