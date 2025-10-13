/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import java.util.List;
import java.util.ArrayList;

/**
 *
 * @author rithwikvarma
 */
public class UserAccountDirectory {
    private final List<UserAccount> userAccounts = new ArrayList<>();

    public UserAccount createUserAccount(String username, String password, Role role, Person person) {
        UserAccount ua = new UserAccount(username, password, role, person);
        userAccounts.add(ua);
        return ua;
    }

    public UserAccount authenticate(String username, String password) {
        for (UserAccount ua : userAccounts) {
            if (ua.getUsername().equals(username) && ua.getPassword().equals(password)) {
                return ua;
            }
        }
        return null;
    }

    public List<UserAccount> getUserAccounts() {
        return userAccounts;
    }
}
