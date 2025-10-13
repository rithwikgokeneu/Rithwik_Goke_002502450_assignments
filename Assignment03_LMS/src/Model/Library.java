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
public class Library {
    private String buildingNo;
    private List<Book> books;
    private List<RentalRecord> rentals;

    public Library() {
        this.books = new ArrayList<>();
        this.rentals = new ArrayList<>();
        this.buildingNo = "N/A";
    }

    public String getBuildingNo() {
        return buildingNo;
    }

    public void setBuildingNo(String buildingNo) {
        this.buildingNo = buildingNo;
    }

    public List<Book> getBooks() {
        return books;
    }

    public void setBooks(List<Book> books) {
        this.books = books;
    }

    public List<RentalRecord> getRentals() {
        return rentals;
    }

    public void setRentals(List<RentalRecord> rentals) {
        this.rentals = rentals;
    }

    @Override
    public String toString() {
        return "Library{buildingNo='" + buildingNo + "', books=" + books.size() + "}";
    }
}