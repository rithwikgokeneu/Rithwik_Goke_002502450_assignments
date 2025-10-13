/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author rithwikvarma
 */
public class Customer extends Person {

    private static int CUST_COUNTER = 5000;
    private final int customerId;

    public Customer(String name) {
        super(name);
        this.customerId = CUST_COUNTER++;
    }

    public int getCustomerId() { return customerId; }

    @Override
    public String toString() {
        return getName() + " (CID: " + customerId + ")";
    }
}
