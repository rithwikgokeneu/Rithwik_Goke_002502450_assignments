/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import java.time.LocalDateTime;

/**
 * Represents a single Order placed in the Cafe POS system.
 * Orders link a Customer and a Product.
 * @author  rithwikvarma
 */
public class Order {

    // Static arrays for ComboBox population
    public static final String[] ORDER_TYPES = {"Dine-in", "Takeout", "Pickup"};
    public static final String[] PAYMENT_METHODS = {"Cash", "Card", "Mobile"};
    public static final String[] ORDER_STATUSES = {"Pending", "Preparing", "Ready", "Completed"};
    
    private String orderId;
    private LocalDateTime orderDate;
    private String orderType;
    private String paymentMethod;
    private String orderStatus;
    private Product product;
    private int quantity;
    private boolean paid;
    private Customer customer;

    // Constructor
    public Order(String orderId, LocalDateTime orderDate, String orderType, String paymentMethod, 
                 String orderStatus, Product product, int quantity, boolean paid, Customer customer) {
        this.orderId = orderId;
        this.orderDate = orderDate;
        this.orderType = orderType;
        this.paymentMethod = paymentMethod;
        this.orderStatus = orderStatus;
        this.product = product;
        this.quantity = quantity;
        this.paid = paid;
        this.customer = customer;
        
        // Add this order to the customer's order history immediately
        if (customer != null && customer.getOrderHistory() != null) {
            customer.getOrderHistory().add(this);
        }
    }
    
    /**
     * Calculates the total price of the order (required by OrderList/SearchCustomer).
     * @return The total price (product price * quantity).
     */
    public double getTotalPrice() {
        if (product != null) {
            return product.getPrice() * quantity;
        }
        return 0.0;
    }

    // --- Getters and Setters ---
    
    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public LocalDateTime getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(LocalDateTime orderDate) {
        this.orderDate = orderDate;
    }

    public String getOrderType() {
        return orderType;
    }

    public void setOrderType(String orderType) {
        this.orderType = orderType;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public String getOrderStatus() {
        return orderStatus;
    }

    public void setOrderStatus(String orderStatus) {
        this.orderStatus = orderStatus;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public boolean isPaid() {
        return paid;
    }

    public void setPaid(boolean paid) {
        this.paid = paid;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }
}
