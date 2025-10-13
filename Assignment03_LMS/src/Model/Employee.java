/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author rithwikvarma
 */
public class Employee extends Person {

    private static int EMP_COUNTER = 1000;
    private final int employeeId;
    private int yearsExperience;

    public Employee(String name, int yearsExperience) {
        super(name);
        this.employeeId = EMP_COUNTER++;
        this.yearsExperience = yearsExperience;
    }

    public int getEmployeeId() { return employeeId; }
    public int getYearsExperience() { return yearsExperience; }
    public void setYearsExperience(int y) { this.yearsExperience = y; }

    @Override
    public String toString() {
        return getName() + " (ID: " + employeeId + ")";
    }
}
