/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import UI.admin.AdminWorkAreaJPanel;
import javax.swing.JPanel;

/**
 *
 * @author rithwikvarma
 */
public class SystemAdminRole extends Role {

    public SystemAdminRole() {
        super(Type.SYSTEM_ADMIN);
    }

    @Override
    public JPanel createWorkArea(JPanel container, LibrarySystem system, UserAccount account) {
        return new UI.admin.AdminWorkAreaJPanel(container, system, account);

    }
    }
