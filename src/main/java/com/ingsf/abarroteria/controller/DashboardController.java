package main.java.com.ingsf.abarroteria.controller;

import java.math.BigDecimal;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import main.java.com.ingsf.abarroteria.model.Producto;
import main.java.com.ingsf.abarroteria.repository.ProductoRepository;
import main.java.com.ingsf.abarroteria.service.DashboardService;
import main.java.com.ingsf.abarroteria.util.SceneManager;

public class DashboardController implements Initializable {
    private DashboardService dashboardService;
    private SceneManager sceneManager;
    private ProductoRepository productoRepository;

    @FXML
    private TableView<Producto> tableProducto;
    @FXML
    private TableColumn<Producto, String> tableColumnIdProducto;
    @FXML
    private TableColumn<Producto, String> tableColumnNombreProducto;
    @FXML
    private TableColumn<Producto, Integer> tableColumnStock;
    @FXML
    private TableColumn<Producto, BigDecimal> tableColumnPrecio;
    @FXML
    private TableColumn<Producto, String> tableColumnDescripcion;

    @FXML
    private TextField txtStock;
    @FXML
    private TextField txtDescripcion;

    public DashboardController(DashboardService dashboardService, SceneManager sceneManager){
        this.dashboardService = dashboardService;
        this.sceneManager = sceneManager;
        this.productoRepository = new ProductoRepository();
    }

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        handleLoadDataTableView();

        tableProducto.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            if (newSelection != null) {
                txtStock.setText(String.valueOf(newSelection.getStock()));
                txtDescripcion.setText(newSelection.getDescripcion() != null ? newSelection.getDescripcion() : "");
            }
        });
    }   
     
    @FXML
    private void handleLoadDataTableView(){
        tableColumnIdProducto.setCellValueFactory(new PropertyValueFactory<>("idProducto"));
        tableColumnNombreProducto.setCellValueFactory(new PropertyValueFactory<>("nombreProducto"));
        tableColumnStock.setCellValueFactory(new PropertyValueFactory<>("stock"));
        tableColumnPrecio.setCellValueFactory(new PropertyValueFactory<>("precio"));
        tableColumnDescripcion.setCellValueFactory(new PropertyValueFactory<>("descripcion"));
        tableProducto.setItems(dashboardService.findProducto());
    }

    @FXML
    private void handleEditarProducto() {
        Producto productoSeleccionado = tableProducto.getSelectionModel().getSelectedItem();
        
        if (productoSeleccionado != null) {
            try {
                int nuevoStock = Integer.parseInt(txtStock.getText().trim());
                String nuevaDescripcion = txtDescripcion.getText().trim();

                productoSeleccionado.setStock(nuevoStock);
                productoSeleccionado.setDescripcion(nuevaDescripcion);

                boolean actualizado = productoRepository.actualizarStockYDescripcion(productoSeleccionado);

                if (actualizado) {
                    System.out.println("¡Stock y descripción actualizados con éxito!");
                    handleLoadDataTableView();
                    limpiarCampos();
                } else {
                    System.out.println("Error al actualizar en la base de datos.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Por favor, ingresa un número entero válido para el stock.");
            }
        } else {
            System.out.println("Por favor, selecciona un producto de la tabla.");
        }
    }

    private void limpiarCampos() {
        txtStock.clear();
        txtDescripcion.clear();
        tableProducto.getSelectionModel().clearSelection();
    }
}
