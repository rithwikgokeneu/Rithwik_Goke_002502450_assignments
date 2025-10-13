/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import java.time.LocalDate;

/**
 *
 * @author rithwikvarma
 */
public class Rental {
    private static int COUNTER = 1;
    private int id;
    private Book book;
    private Customer customer;
    private LocalDate rentedOn;
    private LocalDate returnedOn;
    private RentalStatus status;

    public Rental(Book book, Customer customer) {
        this.id = COUNTER++;
        this.book = book;
        this.customer = customer;
        this.rentedOn = LocalDate.now();
        this.status = RentalStatus.RENTED;
        book.setRented(true);
    }

    public int getId() { return id; }
    public Book getBook() { return book; }
    public Customer getCustomer() { return customer; }
    public LocalDate getRentedOn() { return rentedOn; }
    public LocalDate getReturnedOn() { return returnedOn; }
    public RentalStatus getStatus() { return status; }

    public void markReturned() {
        this.returnedOn = LocalDate.now();
        this.status = RentalStatus.RETURNED;
        book.setRented(false);
    }
}
