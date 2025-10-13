/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import java.util.ArrayList;
import java.util.List;


/**
 *
 * @author rithwikvarma
 */
public class LibrarySystem {

    private final List<Branch> branches = new ArrayList<>();
    private final List<Author> authors = new ArrayList<>();
    private final List<Customer> customers = new ArrayList<>();
    private final List<Employee> employees = new ArrayList<>();
    private final UserAccountDirectory userAccounts = new UserAccountDirectory();

    // ---------------------------
    // GETTERS
    // ---------------------------
    public List<Branch> getBranches() { return branches; }
    public List<Author> getAuthors() { return authors; }
    public List<Customer> getCustomers() { return customers; }
    public List<Employee> getEmployees() { return employees; }
    public UserAccountDirectory getUserAccounts() { return userAccounts; }

    // ======================================================
    // BRANCH MANAGEMENT
    // ======================================================
    public Branch addBranch(String name, String code, Employee manager) {
        Branch branch = new Branch(name, code, manager); // ✅ Only pass name, code
        branch.setBranchManager(manager);
        branch.setLibrary(new Library());       // ✅ Initialize library explicitly
        branches.add(branch);
        employees.add(manager);
        return branch;
    }

    // ======================================================
    // RENTALS MANAGEMENT
    // ======================================================
    public RentalRecord rentBook(Library library, Customer customer, Book book) {
        if (book.isRented()) return null;

        book.setRented(true);
        RentalRecord rental = new RentalRecord(book, customer);
        library.getRentals().add(rental);
        return rental;
    }

    public boolean returnBook(Library library, Customer customer, Book book) {
        if (!book.isRented()) return false;
        book.setRented(false);

        // ✅ Find the active rental and mark it returned
        List<RentalRecord> rentals = library.getRentals();
        for (int i = rentals.size() - 1; i >= 0; i--) {
            RentalRecord r = rentals.get(i);
            if (r.getBook() == book &&
                r.getCustomer() == customer &&
                r.getStatus() == RentalStatus.RENTED) {

                r.markReturned(); // ✅ properly marks as returned
                return true;
            }
        }
        return false;
    }

    @Override
    public String toString() {
        return "LibrarySystem{" +
            "branches=" + branches.size() +
            ", authors=" + authors.size() +
            ", customers=" + customers.size() +
            ", employees=" + employees.size() +
            ", accounts=" + userAccounts.getUserAccounts().size() +
            '}';
    }
}
