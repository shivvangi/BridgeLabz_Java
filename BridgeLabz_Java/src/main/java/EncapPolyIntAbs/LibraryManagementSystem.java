
package EncapPolyIntAbs;

/*
 * Author: Shivangi Singh
 * Program: LibraryManagementSystem
 *
 * Explanation:
 * This program demonstrates abstraction, encapsulation,
 * interfaces, and polymorphism in a library management system.
 * LibraryItem is an abstract class containing itemId, title,
 * and author as private attributes.
 * It declares an abstract getLoanDuration() method and
 * provides a concrete getItemDetails() method.
 * Book, Magazine, and DVD extend LibraryItem and provide
 * different loan durations.
 * Reservable is an interface that defines reserveItem()
 * and checkAvailability().
 * Each item implements the Reservable interface.
 * The main() method manages different library items using
 * an array of LibraryItem references.
 */

interface Reservable {

    // Declare reservation-related methods
    void reserveItem();
    boolean checkAvailability();
}

abstract class LibraryItem implements Reservable {

    // Declare private library item attributes
    private int itemId;
    private String title;
    private String author;

    // Store item availability
    private boolean available;

    // Create a constructor to initialize item details
    public LibraryItem(int itemId, String title, String author) {
        this.itemId = itemId;
        this.title = title;
        this.author = author;
        this.available = true;
    }

    // Getter for item ID
    public int getItemId() {
        return itemId;
    }

    // Getter for title
    public String getTitle() {
        return title;
    }

    // Getter for author
    public String getAuthor() {
        return author;
    }

    // Declare abstract method to return loan duration
    public abstract int getLoanDuration();

    // Display library item details
    public void getItemDetails() {
        System.out.println("\nItem ID: " + itemId);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Loan Duration: " + getLoanDuration() + " days");
        System.out.println("Available: " + available);
    }

    // Reserve an item if it is available
    @Override
    public void reserveItem() {
        if (available) {
            available = false;
            System.out.println(title + " reserved successfully.");
        } else {
            System.out.println(title + " is not available.");
        }
    }

    // Check item availability
    @Override
    public boolean checkAvailability() {
        return available;
    }
}

class Book extends LibraryItem {

    // Create a constructor for Book
    public Book(int id, String title, String author) {
        super(id, title, author);
    }

    // Return book loan duration
    @Override
    public int getLoanDuration() {
        return 14;
    }
}

class Magazine extends LibraryItem {

    // Create a constructor for Magazine
    public Magazine(int id, String title, String author) {
        super(id, title, author);
    }

    // Return magazine loan duration
    @Override
    public int getLoanDuration() {
        return 7;
    }
}

class DVD extends LibraryItem {

    // Create a constructor for DVD
    public DVD(int id, String title, String author) {
        super(id, title, author);
    }

    // Return DVD loan duration
    @Override
    public int getLoanDuration() {
        return 3;
    }
}

public class LibraryManagementSystem {

    public static void main(String[] args) {

        // Create an array of LibraryItem references
        LibraryItem[] items = new LibraryItem[3];

        // Create different library item objects
        items[0] = new Book(101, "Wings of Fire", "A.P.J. Abdul Kalam");
        items[1] = new Magazine(102, "Science Today", "Editorial Team");
        items[2] = new DVD(103, "Planet Earth", "BBC");

        // Display and process all library items
        for (LibraryItem item : items) {

            // Display item information
            item.getItemDetails();

            // Check availability before reservation
            if (item.checkAvailability()) {
                item.reserveItem();
            }
        }
    }
}
