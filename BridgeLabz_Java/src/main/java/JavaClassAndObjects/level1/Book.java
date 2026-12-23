
package JavaClassObjects.level1;

/*
 * Author: Shivangi Singh
 * Date: December 16, 2026
 * Program: Book
 *
 * Explanation:
 * This program creates a Book class with title, author, and price
 * as its attributes. It uses a constructor to initialize the book
 * details entered by the user.
 * A displayDetails() method is defined to display the title,
 * author, and price of the book.
 * The main() method takes the book details as input, creates a
 * Book object, and calls the displayDetails() method to display
 * the information. Finally, it closes the Scanner object.
 */

import java.util.Scanner;

public class Book {

    // Declare private attributes to store book details
    private String title;
    private String author;
    private double price;

    // Create a constructor to initialize book attributes
    public Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    // Define a method to display book details
    public void displayDetails() {
        System.out.println("Book Details:");
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: " + price);
    }

    public static void main(String[] args) {

        // Create a Scanner object to take input from the user
        Scanner sc = new Scanner(System.in);

        // Ask the user to enter the book title
        System.out.println("Enter book title: ");
        String title = sc.nextLine();

        // Ask the user to enter the author name
        System.out.println("Enter author name: ");
        String author = sc.nextLine();

        // Ask the user to enter the book price
        System.out.println("Enter book price: ");
        double price = sc.nextDouble();

        // Create a Book object using the entered details
        Book book = new Book(title, author, price);

        // Call the method to display book details
        book.displayDetails();

        // Close the Scanner object
        sc.close();
    }
}
