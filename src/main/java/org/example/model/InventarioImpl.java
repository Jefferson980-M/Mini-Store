package org.example.model;

import org.example.database.ServicioInventario;
import org.example.entity.Product;

import java.util.List;

public class InventarioImpl implements ServicioInventario {

    private final ProductModel productModel;

    public InventarioImpl() {
        this.productModel = new ProductModel();
    }


    @Override
    public void agregarProducto(Product producto) {
        this.productModel.crear(producto);
    }

    @Override
    public void actualizarPrecio(int id, double precio) {
        Product producto = this.productModel.buscarPorId(id);
        if (producto != null) {
            producto.setPrice(precio);
            this.productModel.actualizar(producto);
        }
    }

    @Override
    public void actualizarStock(int id, int stock) {
        Product producto = this.productModel.buscarPorId(id);
        if (producto != null) {
            producto.setStock(stock);
            this.productModel.actualizar(producto);
        }
    }

    @Override
    public void eliminarProducto(int id) {
        this.productModel.eliminar(id);
    }

    @Override
    public List<Product> buscarPorNombre(String nombre) {
        return this.productModel.buscarPorNombre(nombre);
    }

    @Override
    public List<Product> buscarTodos() {
        return this.productModel.buscarTodos();
    }
}
