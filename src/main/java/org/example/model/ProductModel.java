package org.example.model;

import org.example.database.ConfigDb;
import org.example.database.Repositorio;
import org.example.entity.Product;

import javax.swing.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProductModel implements Repositorio<Product> {
    @Override
    public void crear(Product product) {
        //Abrir conexión a la base de datos
        Connection objConnection = ConfigDb.openConnection();

        try {
            String sql = "INSERT INTO products(name, price, stock) VALUES (?, ?, ?)";
            PreparedStatement objPrepare = objConnection.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);

            //Asignar el valor de los ???
            objPrepare.setString(1, product.getName());
            objPrepare.setDouble(2, product.getPrice());
            objPrepare.setInt(3, product.getStock());

            //Ejecutar la sentencia sql
            objPrepare.execute();

            //Obtener los resultados con los id generado
            ResultSet objRest = objPrepare.getGeneratedKeys();

            while (objRest.next()){
                product.setId(objRest.getInt(1));
            }
            JOptionPane.showMessageDialog(null, "✅ Product was succesfuly");

        } catch (SQLException error) {
            JOptionPane.showMessageDialog(null, "Error: "+ error.getMessage());
        }
        ConfigDb.closeConnection();
    }

    @Override
    public Product buscarPorId(int id) {
        //Abrir conexión
        Connection objConnection = ConfigDb.openConnection();

        Product product = null;

        try {
            String sql = "SELECT * FROM products WHERE id = ?";
            PreparedStatement objPrepare =objConnection.prepareStatement(sql);
            objPrepare.setInt(1, id);

            ResultSet objResult = objPrepare.executeQuery();
            if (objResult.next()){
                product = new Product();
                product.setId(objResult.getInt("id"));
                product.setName(objResult.getString("name"));
                product.setPrice(objResult.getDouble("price"));
                product.setStock(objResult.getInt("stock"));
            }

        } catch (SQLException error) {
            JOptionPane.showMessageDialog(null, "Error al buscar el producto: "+ error.getMessage());
        }

        ConfigDb.closeConnection();
        return product;
    }

    @Override
    public List<Product> buscarTodos() {
        //Abrir conexión
        Connection objConnection = ConfigDb.openConnection();

        //Guardamos los productos de la bd
        List<Product> products = new ArrayList<>();


        try {
            String sql = "SELECT * FROM products";
            PreparedStatement objPrepare = objConnection.prepareStatement(sql);

            //Ejecutamos la queryy la guardamos en una variable
            ResultSet objResult = objPrepare.executeQuery();

            while (objResult.next()){
                Product product = new Product();
                product.setId(objResult.getInt("id"));
                product.setName(objResult.getString("name"));
                product.setPrice(objResult.getDouble("price"));
                product.setStock(objResult.getInt("stock"));
                products.add(product);
            }

        } catch (SQLException error) {
            JOptionPane.showMessageDialog(null, "Error al listar los productos: "+error.getMessage());
        }
        ConfigDb.closeConnection();
        return products;
    }

    @Override
    public void actualizar(Product product) {
        //Abrir conexión
        Connection objConnection = ConfigDb.openConnection();

        try{
            String sql = "UPDATE products SET name = ?, price = ?, stock = ? WHERE id = ?";
            PreparedStatement objPrepare = objConnection.prepareStatement(sql);
            objPrepare.setString(1, product.getName());
            objPrepare.setDouble(2, product.getPrice());
            objPrepare.setInt(3, product.getStock());
            objPrepare.setInt(4, product.getId());

            int result =objPrepare.executeUpdate();
            if (result>0){
                JOptionPane.showMessageDialog(null, "Product updated");
            }else {
                JOptionPane.showMessageDialog(null, "Product not found");
            }

        } catch (SQLException error) {
            JOptionPane.showMessageDialog(null, "Error al actualizar el producto: "+error.getMessage());
        }
        ConfigDb.closeConnection();
    }

    @Override
    public void eliminar(int id) {
        //Abrir conexión
        Connection objConnection = ConfigDb.openConnection();

        try {
            String sql = "DELETE FROM products WHERE id = ?";
            PreparedStatement objPrepare = objConnection.prepareStatement(sql);

            //Le paso el id del producto que se paso por parametro para eliminarlo
            objPrepare.setInt(1, id);

            int result = objPrepare.executeUpdate();
            if (result>0){
                JOptionPane.showMessageDialog(null, "Product deleted");
            }else {
                JOptionPane.showMessageDialog(null, "Product not found");
            }

        } catch (SQLException error) {
            JOptionPane.showMessageDialog(null, "Error al eliminar el producto"+ error.getMessage());
        }

        ConfigDb.closeConnection();

    }

    public List<Product> buscarPorNombre(String name) {
        List<Product> productList = new ArrayList<>();
        try (Connection connection = ConfigDb.openConnection()) {
            String sql = "SELECT * FROM products WHERE name LIKE ?";
            try (PreparedStatement objPrepare = connection.prepareStatement(sql)) {
                objPrepare.setString(1, "%" + name + "%");
                try (ResultSet result = objPrepare.executeQuery()) {
                    while (result.next()) {
                        Product product = new Product();
                        product.setId(result.getInt("id"));
                        product.setName(result.getString("name"));
                        product.setPrice(result.getDouble("price"));
                        product.setStock(result.getInt("stock"));
                        productList.add(product);
                    }
                }
            }
        } catch (SQLException error) {
            JOptionPane.showMessageDialog(null, "Error searching products by name: " + error.getMessage());
        }
        return productList;
    }
}


