/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Config;
import Model.Author;
import Model.Book;
import Model.Branch;
import Model.BranchManagerRole;
import Model.Customer;
import Model.CustomerRole;
import Model.Employee;
import Model.Library;
import Model.LibrarySystem;
import Model.RentalRecord;
import Model.SystemAdminRole;
import static java.time.Clock.system;
import java.time.LocalDate;
/**
 *
 * @author rithwikvarma
 */


/**
 * Seed the application with demo data per the assignment:
 * - 2 branches (each has ONE Library and ONE Branch Manager)
 * - 5 customers
 * - 1 system admin
 * - Authors & Books
 * - User accounts for all (RBAC)
 */
public class ConfigureTheBusiness {

    public static LibrarySystem init() {
        LibrarySystem system = new LibrarySystem();

        // -------------------------
        // People (Employees/Managers)
        // -------------------------
        Employee mgr1 = new Employee("Alice Manager", 5);
        Employee mgr2 = new Employee("Bob Manager", 7);
        Employee mgr3 = new Employee("Ashlesha D", 10);

        // -------------------------
        // Customers (5)
        // -------------------------
        Customer c1 = new Customer("Charlie");
        Customer c2 = new Customer("Diana");
        Customer c3 = new Customer("Evan");
        Customer c4 = new Customer("Fiona");
        Customer c5 = new Customer("Gabe");

        // -------------------------
        // Branches + Libraries (2)
        // -------------------------
        Branch downtown = system.addBranch("Downtown", "B1", mgr1);
        Branch riverside = system.addBranch("Riverside", "B2", mgr2);
        Branch charlesriver = system.addBranch("Charles River", "B3", mgr3);

        // -------------------------
        // Global Author registry
        // -------------------------
        Author a1 = new Author("Isaac Asimov");
        Author a2 = new Author("Agatha Christie");
        Author a3 = new Author("Haruki Murakami");
        system.getAuthors().add(a1);
        system.getAuthors().add(a2);
        system.getAuthors().add(a3);

        
        // Downtown Library
        downtown.getLibrary().getBooks().add(
                new Book("Foundation", LocalDate.now().minusYears(2), 255, "English", a1));
        downtown.getLibrary().getBooks().add(
                new Book("The Caves of Steel", LocalDate.now().minusYears(3), 300, "English", a1));

        // Riverside Library
        riverside.getLibrary().getBooks().add(
                new Book("Murder on the Orient Express", LocalDate.now().minusYears(5), 274, "English", a2));
        riverside.getLibrary().getBooks().add(
                new Book("Kafka on the Shore", LocalDate.now().minusYears(1), 505, "English", a3));

        // Charles River Library (optional)
        charlesriver.getLibrary().getBooks().add(
        new Book("Norwegian Wood", LocalDate.now().minusYears(4), 296, "English", a3));
        
        // -------------------------
        // User Accounts (RBAC)
        // -------------------------
        // System Admin
        system.getUserAccounts().createUserAccount("admin", "admin", new SystemAdminRole(), null);

        // Managers
        system.getUserAccounts().createUserAccount("mgr1", "pass", new BranchManagerRole(), mgr1);
        system.getUserAccounts().createUserAccount("mgr2", "pass", new BranchManagerRole(), mgr2);
        system.getUserAccounts().createUserAccount("mgr3", "pass", new BranchManagerRole(), mgr3);

        // Customers
        system.getUserAccounts().createUserAccount("c1", "pass", new CustomerRole(), c1);
        system.getUserAccounts().createUserAccount("c2", "pass", new CustomerRole(), c2);
        system.getUserAccounts().createUserAccount("c3", "pass", new CustomerRole(), c3);
        system.getUserAccounts().createUserAccount("c4", "pass", new CustomerRole(), c4);
        system.getUserAccounts().createUserAccount("c5", "pass", new CustomerRole(), c5);

        // -------------------------
        // Optional: a couple of seeded rentals to show history
        // -------------------------
        // Downtown rentals for customer c1
        system.rentBook(downtown.getLibrary(), c1, downtown.getLibrary().getBooks().get(0)); // Foundation
        system.rentBook(downtown.getLibrary(), c1, downtown.getLibrary().getBooks().get(1)); // The Caves of Steel

        // Riverside rental for customer c2
        system.rentBook(riverside.getLibrary(), c2, riverside.getLibrary().getBooks().get(0)); // Murder on the Orient Express

        // -------------------------
// Sample Rentals
// -------------------------

// Downtown Branch Rentals
Library downtownLibrary = downtown.getLibrary();
if (downtownLibrary != null && !downtownLibrary.getBooks().isEmpty()) {
    Book book1 = downtownLibrary.getBooks().get(0);
    RentalRecord r1 = new RentalRecord(book1, c1);
    r1.setRentedOn(LocalDate.of(2025, 10, 1));
    r1.setReturnedOn(LocalDate.of(2025, 10, 5));
    r1.setStatus(Model.RentalStatus.RETURNED);
    downtownLibrary.getRentals().add(r1);
}

// Riverside Branch Rentals
Library riversideLibrary = riverside.getLibrary();
if (riversideLibrary != null && !riversideLibrary.getBooks().isEmpty()) {
    Book book2 = riversideLibrary.getBooks().get(0);
    RentalRecord r2 = new RentalRecord(book2, c2);
    r2.setRentedOn(LocalDate.of(2025, 10, 6));
    r2.setReturnedOn(null);
    r2.setStatus(Model.RentalStatus.RENTED);
    riversideLibrary.getRentals().add(r2);
}

// Charles River Branch Rentals
Library charlesLibrary = charlesriver.getLibrary();
if (charlesLibrary != null && !charlesLibrary.getBooks().isEmpty()) {
    Book book3 = charlesLibrary.getBooks().get(0);
    RentalRecord r3 = new RentalRecord(book3, c3);
    r3.setRentedOn(LocalDate.of(2025, 10, 3));
    r3.setReturnedOn(LocalDate.of(2025, 10, 8));
    r3.setStatus(Model.RentalStatus.RETURNED);
    charlesLibrary.getRentals().add(r3);
}
System.out.println("Downtown Rentals: " + downtownLibrary.getRentals().size());

        
        return system;
    }
    
}

