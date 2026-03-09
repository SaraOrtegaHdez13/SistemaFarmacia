package DAO;

import Modelo.Producto;
import java.util.List;

public interface ProductoDAO {

    boolean agregarProducto(Producto p);

    boolean modificarProducto(Producto p);

    boolean eliminarProducto(int sku);

    Producto buscarProducto(int sku);

    List<Producto> obtenerProductos();
    
    boolean eliminarTodoInventario();
}
