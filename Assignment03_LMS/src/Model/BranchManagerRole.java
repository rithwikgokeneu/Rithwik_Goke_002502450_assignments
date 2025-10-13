/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import UI.manager.ManagerWorkAreaJPanel;
import javax.swing.JPanel;

/**
 *
 * @author rithwikvarma
 */
public class BranchManagerRole extends Role {

    public BranchManagerRole() {
        super(Type.BRANCH_MANAGER);
    }

    @Override
    public JPanel createWorkArea(JPanel container, LibrarySystem system, UserAccount account) {
        return new UI.manager.ManagerWorkAreaJPanel(container, system, account);
    }
}