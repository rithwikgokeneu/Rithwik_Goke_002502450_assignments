/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author  rithwikvarma
 */
public class OrderDirectory {

    private List<Order> orderList;

    public OrderDirectory() {
        this.orderList = new ArrayList<>();
    }

    public Order addOrder(Order order) {
        orderList.add(order);
        return order;
    }

    public void deleteOrder(Order order) {
        orderList.remove(order);
        
        // When an order is deleted, remove it from the customer's history as well
        Customer customer = order.getCustomer();
        if (customer != null && customer.getOrderHistory() != null) {
            customer.getOrderHistory().remove(order);
        }
    }
    
    public List<Order> getOrderList() {
        return orderList;
    }

    /**
     * Finds an order by its unique ID (trimmed, case-sensitive).
     * @param id The order ID to search for.
     * @return The Order object if found, otherwise null.
     */
    public Order findOrderById(String id) {
        String searchId = id.trim();
        for (Order order : orderList) {
            // Checks for exact match after trimming whitespace from both sides
            if (order.getOrderId().trim().equals(searchId)) {
                return order;
            }
        }
        return null;
    }

    /**
     * Checks if an order ID already exists (required by ManageOrdersJPanel).
     * @param id The order ID to check.
     * @return true if the ID is unique, false otherwise.
     */
    public boolean isOrderIdUnique(String id) {
        return findOrderById(id) == null;
    }
}
