package org.example.controller;

import org.example.entity.Product;
import org.example.model.InventarioImpl; // Usamos tu nueva clase de servicio

import javax.swing.JOptionPane;
import java.util.List;

public class ProductController {


    public static void addProduct() {
        // Cada metodo crea su propia instancia del servicio.
        InventarioImpl servicio = new InventarioImpl();

        try {
            String name = JOptionPane.showInputDialog(null, "Enter product name:");
            if (name == null || name.trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Product name cannot be empty");
                return;
            }

            double price = Double.parseDouble(JOptionPane.showInputDialog(null, "Enter product price:"));
            if (price < 0) {
                JOptionPane.showMessageDialog(null, "Price cannot be negative");
                return;
            }

            int stock = Integer.parseInt(JOptionPane.showInputDialog(null, "Enter product stock:"));
            if (stock < 0) {
                JOptionPane.showMessageDialog(null, "Stock cannot be negative");
                return;
            }

            Product newProduct = new Product();
            newProduct.setName(name);
            newProduct.setPrice(price);
            newProduct.setStock(stock);

            servicio.agregarProducto(newProduct);

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Invalid number format for price or stock.");
        }
    }

    public static void listProducts() {
        InventarioImpl servicio = new InventarioImpl();
        List<Product> products = servicio.buscarTodos();

        if (products.isEmpty()) {
            JOptionPane.showMessageDialog(null, "The inventory is empty.");
            return;
        }

        StringBuilder productList = new StringBuilder("--- INVENTORY ---\n");
        for (Product product : products) {
            productList.append(product.toString()).append("\n");
        }
        JOptionPane.showMessageDialog(null, productList.toString());
    }

    public static void updatePrice() {
        InventarioImpl servicio = new InventarioImpl();
        try {
            int id = Integer.parseInt(JOptionPane.showInputDialog(null, "Enter the ID of the product to update:"));
            double newPrice = Double.parseDouble(JOptionPane.showInputDialog(null, "Enter the new price:"));

            if (newPrice < 0) {
                JOptionPane.showMessageDialog(null, "Price cannot be negative");
                return;
            }
            // El servicio se encarga de buscar y actualizar
            servicio.actualizarPrecio(id, newPrice);

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Invalid number format for ID or price");
        }
    }

    public static void updateStock() {
        InventarioImpl servicio = new InventarioImpl();
        try {
            int id = Integer.parseInt(JOptionPane.showInputDialog(null, "Enter the ID of the product to update:"));
            int newStock = Integer.parseInt(JOptionPane.showInputDialog(null, "Enter the new stock:"));

            if (newStock < 0) {
                JOptionPane.showMessageDialog(null, "Stock cannot be negative");
                return;
            }
            servicio.actualizarStock(id, newStock);

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Invalid number format for ID or stock");
        }
    }

    public static void deleteProduct() {
        InventarioImpl servicio = new InventarioImpl();
        try {
            int id = Integer.parseInt(JOptionPane.showInputDialog(null, "Enter the ID of the product to delete:"));

            int confirm = JOptionPane.showConfirmDialog(null, "Are you sure?", "Confirm Deletion", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                servicio.eliminarProducto(id);
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Invalid number format for ID");
        }
    }

    public static void searchByName() {
        InventarioImpl servicio = new InventarioImpl();
        String name = JOptionPane.showInputDialog(null, "Enter the name to search for:");

        if (name == null || name.trim().isEmpty()) {
            return;
        }

        List<Product> products = servicio.buscarPorNombre(name);
        if (products.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No products found with that name");
            return;
        }

        StringBuilder productList = new StringBuilder("--- SEARCH RESULTS ---\n");
        for (Product product : products) {
            productList.append(product.toString()).append("\n");
        }
        JOptionPane.showMessageDialog(null, productList.toString());
    }
}
