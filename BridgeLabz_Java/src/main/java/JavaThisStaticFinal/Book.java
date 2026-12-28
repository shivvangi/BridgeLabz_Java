
package JavaThisStaticFinal;

/*
 * Author: Shivangi Singh
 * Program: Book
 *
 * Explanation:
 * This program creates a Book class with title, author, and ISBN
 * as its attributes.
 * It uses a static variable libraryName shared among all books
 * and a static method displayLibraryName() to display the library name.
 * The this keyword is used in the constructor to initialize
 * title, author, and ISBN.
 * The ISBN is declared as final so that the unique book identifier
 * cannot be modified after initialization.
 * The instanceof operator checks whether an object belongs to
 * the Book class before displaying its details.
 * The main() method creates multiple Book objects and demonstrates
 * static, this, final, and instanceof features.
 */

import java.util.Scanner;

public class Book {

    // Declare a static variable shared by all Book objects
    private static String libraryName = "Central Library";

    // Declare instance variables to store book details
    private String title;
    private String author;

    // Declare a final variable to store unique ISBN
    private final String isbn;

    // Create a constructor to initialize book details
    public Book(String title, String author, String isbn) {

        // Use this keyword to initialize instance variables
        this.title = title;
        this.author = author;
        this.isbn = isbn;
    }

    // Define a static method to display library name
    public static void displayLibraryName() {
        System.out.println("Library Name: " + libraryName);
    }

    // Define a method to display book details
    public void displayDetails() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("ISBN: " + isbn);
    }

    // Define a static method to check object type
    public static void checkBook(Object obj) {

        // Check whether the object belongs to Book class
        if (obj instanceof Book) {

            // Typecast the object into Book
            Book book = (Book) obj;

            // Display book details
            book.displayDetails();
        } else {
            System.out.println("Object is not a Book.");
        }
    }

    public static void main(String[] args) {

        // Create a Scanner object to take input from the user
        Scanner sc = new Scanner(System.in);

        // Display library name
        Book.displayLibraryName();

        // Take first book details as input
        System.out.println("\nEnter first book title: ");
        String title1 = sc.nextLine();

        System.out.println("Enter first book author: ");
        String author1 = sc.nextLine();

        System.out.println("Enter first book ISBN: ");
        String isbn1 = sc.nextLine();

        // Create the first Book object
        Book book1 = new Book(title1, author1, isbn1);

        // Take second book details as input
        System.out.println("\nEnter second book title: ");
        String title2 = sc.nextLine();

        System.out.println("Enter second book author: ");
        String author2 = sc.nextLine();

        System.out.println("Enter second book ISBN: ");
        String isbn2 = sc.nextLine();

        // Create the second Book object
        Book book2 = new Book(title2, author2, isbn2);

        // Display first book details using instanceof
        System.out.println("\nFirst Book Details:");
        checkBook(book1);

        // Display second book details using instanceof
        System.out.println("\nSecond Book Details:");
        checkBook(book2);

        // Close the Scanner object
        sc.close();
    }
}

