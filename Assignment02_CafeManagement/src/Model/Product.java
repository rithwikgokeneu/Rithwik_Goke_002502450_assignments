/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 * Represents a single Product in the Cafe POS system.
 * @author  rithwikvarma
 */
public class Product {
    
    private String productId;
    private String productName;
    private String category;
    private double price; // double primitive datatype
    private int quantity; // int primitive datatype
    private int preparationTime; // int primitive datatype (in minutes)

    // Constructor
    public Product(String productId, String productName, String category, double price, int quantity, int preparationTime) {
        this.productId = productId;
        this.productName = productName;
        this.category = category;
        this.price = price;
        this.quantity = quantity;
        this.preparationTime = preparationTime;
    }

    // --- Getters and Setters ---
    
    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public int getPreparationTime() {
        return preparationTime;
    }

    public void setPreparationTime(int preparationTime) {
        this.preparationTime = preparationTime;
    }
    
    // Custom toString for display in JComboBoxes in ManageOrdersJPanel
    @Override
    public String toString() {
        return productName + " (#" + productId + ")";
    }
}
