
package JavaConstructors.level1.library;

/*
 * Author: Shivangi Singh
 * Date: December 19, 2026
 * Program: Book
 *
 * Explanation:
 * This program creates a Book class with title, author, price,
 * and availability as its attributes.
 * It uses a parameterized constructor to initialize book details.
 * A borrowBook() method checks whether the book is available.
 * If the book is available, it updates its availability status
 * to false and displays a successful borrowing message.
 * Otherwise, it displays that the book is not available.
 * A displayDetails() method displays all book details.
 * The main() method takes book details as input, creates a Book
 * object, allows the user to borrow the book, and displays its
 * updated details. Finally, it closes the Scanner object.
 */

import java.util.Scanner;

public class LibraryBook {

    // Declare private attributes to store book details
    private String title;
    private String author;
    private double price;
    private boolean availability;

    // Create a constructor to initialize book attributes
    public Book(String title, String author, double price, boolean availability) {
        this.title = title;
        this.author = author;
        this.price = price;
        this.availability = availability;
    }

    // Define a method to borrow a book
    public void borrowBook() {

        // Check whether the book is available
        if (availability) {

            // Update availability after borrowing the book
            availability = false;

            System.out.println("Book borrowed successfully.");
        } else {
            System.out.println("Sorry, the book is not available.");
        }
    }

    // Define a method to display book details
    public void displayDetails() {
        System.out.println("Book Details:");
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: " + price);
        System.out.println("Availability: " + (availability ? "Available" : "Not Available"));
    }

    public static void main(String[] args) {

        // Create a Scanner object to take input from the user
        Scanner sc = new Scanner(System.in);

        // Ask the user to enter book title
        System.out.println("Enter book title: ");
        String title = sc.nextLine();

        // Ask the user to enter author name
        System.out.println("Enter author name: ");
        String author = sc.nextLine();

        // Ask the user to enter book price
        System.out.println("Enter book price: ");
        double price = sc.nextDouble();

        // Ask the user whether the book is available
        System.out.println("Is the book available? (true/false): ");
        boolean availability = sc.nextBoolean();

        // Create a Book object using the entered details
        Book book = new Book(title, author, price, availability);

        // Display the original book details
        System.out.println("\nBefore Borrowing:");
        book.displayDetails();

        // Call the method to borrow the book
        System.out.println("\nBorrowing Book:");
        book.borrowBook();

        // Display updated book details
        System.out.println("\nAfter Borrowing:");
        book.displayDetails();

        // Close the Scanner object
        sc.close();
    }
}

