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
    @FXML
    private TextField txtNombre;
    @FXML
    private TextField txtPrecio;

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
                txtNombre.setText(newSelection.getNombreProducto() != null ? newSelection.getNombreProducto() : "");
                txtPrecio.setText(newSelection.getPrecio() != null ? newSelection.getPrecio().toString() : "");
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

    @FXML
    private void handleEditarNombrePrecio() {
        Producto productoSeleccionado = tableProducto.getSelectionModel().getSelectedItem();

        if (productoSeleccionado != null) {
            try {
                String nuevoNombre = txtNombre.getText().trim();
                BigDecimal nuevoPrecio = new BigDecimal(txtPrecio.getText().trim());

                if (nuevoNombre.isEmpty()) {
                    System.out.println("Por favor, ingresa un nombre válido.");
                    return;
                }

                productoSeleccionado.setNombreProducto(nuevoNombre);
                productoSeleccionado.setPrecio(nuevoPrecio);

                boolean actualizado = productoRepository.actualizarNombreYPrecio(productoSeleccionado);

                if (actualizado) {
                    System.out.println("¡Nombre y precio actualizados con éxito!");
                    handleLoadDataTableView();
                    limpiarCampos();
                } else {
                    System.out.println("Error al actualizar en la base de datos.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Por favor, ingresa un precio válido.");
            }
        } else {
            System.out.println("Por favor, selecciona un producto de la tabla.");
        }
    }

    @FXML
    private void handleEliminarProducto() {
        Producto productoSeleccionado = tableProducto.getSelectionModel().getSelectedItem();

        if (productoSeleccionado != null) {
            boolean eliminado = productoRepository.eliminar(productoSeleccionado.getIdProducto());

            if (eliminado) {
                System.out.println("¡Producto eliminado con éxito!");
                handleLoadDataTableView();
                limpiarCampos();
            } else {
                System.out.println("Error al eliminar el producto en la base de datos.");
            }
        } else {
            System.out.println("Por favor, selecciona un producto de la tabla.");
        }
    }

    private void limpiarCampos() {
        txtStock.clear();
        txtDescripcion.clear();
        txtNombre.clear();
        txtPrecio.clear();
        tableProducto.getSelectionModel().clearSelection();
    }
}