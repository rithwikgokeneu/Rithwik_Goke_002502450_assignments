/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 *
 * @author rithwikvarma
 */
public class RentalRecord {
    private static int COUNTER = 1;
    private final int id;
    private final Book book;
    private final Customer customer;
    private LocalDate rentedOn;
    private LocalDate returnedOn;
    private RentalStatus status;

    public RentalRecord(Book book, Customer customer) {
        this.id = COUNTER++;
        this.book = book;
        this.customer = customer;
        this.rentedOn = LocalDate.now();
        this.status = RentalStatus.RENTED;
    }

    public int getId() { return id; }
    public Book getBook() { return book; }
    public Customer getCustomer() { return customer; }
    public LocalDate getRentedOn() { return rentedOn; }
    public LocalDate getReturnedOn() { return returnedOn; }
    public RentalStatus getStatus() { return status; }
    
    public void setRentedOn(LocalDate date) {
    this.rentedOn = date;
}

public void setReturnedOn(LocalDate date) {
    this.returnedOn = date;
}

public void setStatus(RentalStatus status) {
    this.status = status;
}


    public void markReturned() {
        this.returnedOn = LocalDate.now();
        this.status = RentalStatus.RETURNED;
    }

    @Override
    public String toString() {
        return "RentalRecord{" +
            "id=" + id +
            ", book=" + (book != null ? book.getName() : "N/A") +
            ", customer=" + (customer != null ? customer.getName() : "N/A") +
            ",    status=" + status +
            '}';
    }
}