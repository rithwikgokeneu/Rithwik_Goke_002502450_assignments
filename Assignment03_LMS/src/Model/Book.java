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
public class Book {
    private static int SERIAL_COUNTER = 10001;
    private final int serialNumber;
    private String name;
    private LocalDate registeredDate;
    private int numberOfPages;
    private String language;
    private boolean isRented;
    private Author author;

    public Book(String name, LocalDate registeredDate, int numberOfPages, String language, Author author) {
        this.serialNumber = SERIAL_COUNTER++;
        this.name = name;
        this.registeredDate = registeredDate;
        this.numberOfPages = numberOfPages;
        this.language = language;
        this.author = author;
        this.isRented = false;
    }

    public int getSerialNumber() { return serialNumber; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public LocalDate getRegisteredDate() { return registeredDate; }
    public void setRegisteredDate(LocalDate registeredDate) { this.registeredDate = registeredDate; }
    public int getNumberOfPages() { return numberOfPages; }
    public void setNumberOfPages(int numberOfPages) { this.numberOfPages = numberOfPages; }
    public String getLanguage() { return language; }
    public void setLanguage(String language) { this.language = language; }
    public boolean isRented() { return isRented; }
    public void setRented(boolean rented) { isRented = rented; }
    public Author getAuthor() { return author; }
    public void setAuthor(Author author) { this.author = author; }

    

    // ------------------- Backward Compatibility (UI aliases) -------------------
    /** Returns the same as getSerialNumber(), used for older UI code */
    public int getId() {
        return getSerialNumber();
    }

    /** Returns the same as getRegisteredDate(), used for older UI code */
    public LocalDate getRegistered() {
        return getRegisteredDate();
    }

    /** Returns opposite of isRented() for legacy UI expecting isAvailable() */
    public boolean isAvailable() {
        return !isRented();
    }
    
    @Override
    public String toString() {
        return name + " (" + (isRented ? "Rented" : "Available") + ")";
    }
}
