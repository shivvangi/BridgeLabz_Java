
package JavaConstructors.level1;

/*
 * Author: Shivangi Singh
 * Date: December 19, 2026
 * Program: Book
 *
 * Explanation:
 * This program creates a Book class with title, author, and price
 * as its attributes. It implements both a default constructor and
 * a parameterized constructor.
 * The default constructor initializes the book attributes with
 * default values, whereas the parameterized constructor initializes
 * them with values provided by the user.
 * A displayDetails() method displays the details of the book.
 * The main() method creates Book objects using both constructors
 * and displays their details. Finally, it closes the Scanner object.
 */

import java.util.Scanner;

public class Book {

    // Declare private attributes to store book details
    private String title;
    private String author;
    private double price;

    // Default constructor to initialize default values
    public Book() {
        title = "Unknown";
        author = "Unknown";
        price = 0.0;
    }

    // Parameterized constructor to initialize user-provided values
    public Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    // Define a method to display book details
    public void displayDetails() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: " + price);
    }

    public static void main(String[] args) {

        // Create a Scanner object to take input from the user
        Scanner sc = new Scanner(System.in);

        // Create a Book object using the default constructor
        Book book1 = new Book();

        System.out.println("Default Book Details:");
        book1.displayDetails();

        // Take book details as input from the user
        System.out.println("\nEnter book title: ");
        String title = sc.nextLine();

        System.out.println("Enter author name: ");
        String author = sc.nextLine();

        System.out.println("Enter book price: ");
        double price = sc.nextDouble();

        // Create a Book object using the parameterized constructor
        Book book2 = new Book(title, author, price);

        // Display the parameterized book details
        System.out.println("\nParameterized Book Details:");
        book2.displayDetails();

        // Close the Scanner object
        sc.close();
    }
}
