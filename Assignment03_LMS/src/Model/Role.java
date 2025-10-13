/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import javax.swing.JPanel;

/**
 *
 * @author rithwikvarma
 */
public abstract class Role {

    public enum Type {
        SYSTEM_ADMIN,
        BRANCH_MANAGER,
        CUSTOMER
    }

    private final Type type;

    protected Role(Type type) {
        this.type = type;
    }

    public Type getType() {
        return type;
    }

    // Each concrete role will return its work area JPanel
    public abstract JPanel createWorkArea(JPanel container, LibrarySystem system, UserAccount account);
}
