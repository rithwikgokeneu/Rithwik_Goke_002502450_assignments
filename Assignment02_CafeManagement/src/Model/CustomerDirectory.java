package Model;

import java.util.ArrayList;
import java.util.List;

/**
 * Manages the collection of Customer objects.
 * Contains methods for adding, deleting, listing, and searching customers.
 * @author  rithwikvarma
 */
public class CustomerDirectory {

    private List<Customer> customerList;

    public CustomerDirectory() {
        this.customerList = new ArrayList<>();
    }

    public Customer addCustomer(Customer customer) {
        customerList.add(customer);
        // Also ensure the customer object maintains its order history reference
        customer.setOrderHistory(new ArrayList<Order>()); 
        return customer;
    }

    public void deleteCustomer(Customer customer) {
        customerList.remove(customer);
    }
    
    public List<Customer> getCustomerList() {
        return customerList;
    }

    /**
     * Finds a customer by their exact ID (trimmed, case-sensitive).
     * This method is robust against leading/trailing spaces in the search input.
     * @param id The customer ID to search for.
     * @return The matching Customer object or null.
     */
    public Customer findCustomerById(String id) {
        String searchId = id.trim();
        for (Customer customer : customerList) {
            // Checks for exact match after trimming whitespace from both sides
            if (customer.getCustomerId().trim().equals(searchId)) {
                return customer;
            }
        }
        return null;
    }

    /**
     * Finds all customers whose first name exactly matches the search query (trimmed, case-insensitive).
     * @param name The first name to search for.
     * @return A list of matching Customer objects.
     */
    public List<Customer> findCustomerByName(String name) {
        List<Customer> matches = new ArrayList<>();
        String searchNameLower = name.trim().toLowerCase(); // Trim and lower case the search query

        for (Customer customer : customerList) {
            // Compare the customer's first name, trimmed and lowercased, with the search query
            if (customer.getFirstName().trim().toLowerCase().equals(searchNameLower)) {
                matches.add(customer);
            }
        }
        return matches;
    }

    /**
     * Checks if a customer ID already exists.
     * @param id The customer ID to check.
     * @return true if the ID exists, false otherwise.
     */
    public boolean isCustomerIdUnique(String id) {
        return findCustomerById(id) == null;
    }
}
