/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import java.util.ArrayList;
import java.util.List;

/**
 * @author rithwikvarma
 */
public class Customer {
    
    private String customerId;
    private String firstName;
    private String lastName;
    private String contact;
    private List<Order> orderHistory; // List to store orders placed by this customer

    // Constructor
    public Customer(String customerId, String firstName, String lastName, String contact) {
        this.customerId = customerId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.contact = contact;
        // Initialize the list when the customer is created
        this.orderHistory = new ArrayList<>(); 
    }

    // --- Getters and Setters ---
    
    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public List<Order> getOrderHistory() {
        return orderHistory;
    }

    // FIX: This setter method is required by CustomerDirectory.addCustomer()
    public void setOrderHistory(List<Order> orderHistory) {
        this.orderHistory = orderHistory;
    }
    
    // Custom toString for display in JComboBoxes in ManageOrdersJPanel
    @Override
    public String toString() {
        return firstName + " " + lastName + " (#" + customerId + ")";
    }
}
