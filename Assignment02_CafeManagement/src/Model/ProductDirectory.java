/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 * Add CRUD and lookup methods to directories (customers, products, orders)
 */
package Model;

import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author  rithwikvarma
 */
public class ProductDirectory {

    private List<Product> productList;

    public ProductDirectory() {
        this.productList = new ArrayList<>();
    }

    /**
     * Adds a new product to the directory.
     * @param product The Product object to add.
     * @return The added Product object.
     */
    public Product addProduct(Product product) {
        productList.add(product);
        return product;
    }

    /**
     * Deletes a specific product from the directory.
     * @param product The Product object to delete.
     */
    public void deleteProduct(Product product) {
        productList.remove(product);
    }
    
    /**
     * Gets the list of all products.
     * @return The complete list of products.
     */
    public List<Product> getProductList() {
        return productList;
    }

    /**
     * Finds a product by its unique ID (trimmed, case-sensitive).
     * This is used for lookup in ManageProductsJPanel and Order.
     * @param id The product ID to search for.
     * @return The Product object if found, otherwise null.
     */
    public Product findProductById(String id) {
        String searchId = id.trim();
        for (Product product : productList) {
            // Checks for exact match after trimming whitespace
            if (product.getProductId().trim().equals(searchId)) {
                return product;
            }
        }
        return null;
    }
}
