package org.example;

import org.example.controller.ProductController;

import javax.swing.JOptionPane;

public class Main {
    public static void main(String[] args) {
        String option = "";
        int operationsCounter = 0;

        do {
            option = JOptionPane.showInputDialog(null, """
                    --- MINI-STORE MENU ---
                    1. Add a product
                    2. List inventory
                    3. Update price
                    4. Update stock
                    5. Delete a product
                    6. Search product by name
                    7. Exit
                                    
                    Choose an option:
                    """);

            if (option == null) {
                break;
            }

            switch (option) {
                case "1":
                    ProductController.addProduct();
                    operationsCounter++;
                    break;
                case "2":
                    ProductController.listProducts();
                    break;
                case "3":
                    ProductController.updatePrice();
                    operationsCounter++;
                    break;
                case "4":
                    ProductController.updateStock();
                    operationsCounter++;
                    break;
                case "5":
                    ProductController.deleteProduct();
                    operationsCounter++;
                    break;
                case "6":
                    ProductController.searchByName();
                    break;
                case "7":
                    JOptionPane.showMessageDialog(null, "Exiting program");
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Invalid option, please try again");
                    break;
            }
        } while (!"7".equals(option));

        JOptionPane.showMessageDialog(null, "Program finished.\nTotal operations performed (add, update, delete): " + operationsCounter);
    }
}
