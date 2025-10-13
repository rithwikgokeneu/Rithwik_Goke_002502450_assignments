/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author rithwikvarma
 */
public class UserAccount {
    private String username;
    private String password;
    private Role role;
    private Person person;

    public UserAccount(String username, String password, Role role, Person person) {
        this.username = username;
        this.password = password;
        this.role = role;
        this.person = person;
       
    }
    
    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public Role getRole() { return role; }
    public Person getPerson() { return person; }

    @Override
    public String toString() {
        return username + " (" + role.getType() + ")";
    }
}
