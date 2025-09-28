package org.example.database;



import org.example.entity.Product;

import java.util.List;

public interface ServicioInventario {
    void agregarProducto(Product product);
    void actualizarPrecio(int id, double precio);
    void actualizarStock(int id, int stock);
    void eliminarProducto(int id);
    List<Product> buscarPorNombre(String nombre);
    List<Product> buscarTodos();
}
