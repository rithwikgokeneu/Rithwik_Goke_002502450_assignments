/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import UI.customer.CustomerWorkAreaJPanel;
import javax.swing.JPanel;

/**
 *
 * @author rithwikvarma
 */
public class CustomerRole extends Role {

    public CustomerRole() {
        super(Type.CUSTOMER);
    }

    @Override
    public JPanel createWorkArea(JPanel container, LibrarySystem system, UserAccount account) {
        return new UI.customer.CustomerWorkAreaJPanel(container, system, account);
    }
}