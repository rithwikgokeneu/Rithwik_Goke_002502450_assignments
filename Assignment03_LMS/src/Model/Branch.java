/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author rithwikvarma
 */
public class Branch {
    private static int COUNTER = 1;

    private int id;
    private String name;
    private String code;
    private Employee branchManager;
    private Library library;

    public Branch(String name, String code, Employee manager) {
        this.id = COUNTER++;
        this.name = name;
        this.code = code;
        this.branchManager = manager;
        this.library = new Library(); // optional
    }

    // Getters & setters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public Employee getBranchManager() {
        return branchManager;
    }

    public void setBranchManager(Employee branchManager) {
        this.branchManager = branchManager;
    }

    public Library getLibrary() {
        return library;
    }

    public void setLibrary(Library library) {
        this.library = library;
    }

    @Override
    public String toString() {
        return name + " (Branch #" + id + ")";
    }
}
