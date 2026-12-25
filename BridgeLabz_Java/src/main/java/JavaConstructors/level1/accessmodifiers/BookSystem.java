
package JavaConstructors.level1.accessmodifiers;

/*
 * Author: Shivangi Singh
 * Date: December 19, 2026
 * Program: Book
 *
 * Explanation:
 * This program creates a Book class with ISBN as a public
 * attribute, title as a protected attribute, and author as
 * a private attribute.
 * It uses a constructor to initialize book details.
 * Public getter and setter methods are implemented to access
 * and modify the private author attribute.
 * An EBook subclass is created to demonstrate how public and
 * protected attributes can be accessed through inheritance.
 * The main() method creates Book and EBook objects, displays
 * their details, and demonstrates the use of access modifiers.
 * Finally, it closes the Scanner object.
 */

import java.util.Scanner;

public class BookSystem {

    // Declare a public attribute accessible from anywhere
    public String ISBN;

    // Declare a protected attribute accessible within the package and subclasses
    protected String title;

    // Declare a private attribute accessible only within the Book class
    private String author;

    // Create a constructor to initialize book details
    public Book(String ISBN, String title, String author) {
        this.ISBN = ISBN;
        this.title = title;
        this.author = author;
    }

    // Define a public getter method to access private author
    public String getAuthor() {
        return author;
    }

    // Define a public setter method to modify private author
    public void setAuthor(String author) {
        this.author = author;
    }

    // Define a method to display book details
    public void displayDetails() {
        System.out.println("ISBN: " + ISBN);
        System.out.println("Title: " + title);
        System.out.println("Author: " + getAuthor());
    }

    public static void main(String[] args) {

        // Create a Scanner object to take input from the user
        Scanner sc = new Scanner(System.in);

        // Ask the user to enter ISBN
        System.out.println("Enter ISBN: ");
        String ISBN = sc.nextLine();

        // Ask the user to enter book title
        System.out.println("Enter book title: ");
        String title = sc.nextLine();

        // Ask the user to enter author name
        System.out.println("Enter author name: ");
        String author = sc.nextLine();

        // Create a Book object using the entered details
        Book book = new Book(ISBN, title, author);

        // Display original book details
        System.out.println("\nBook Details:");
        book.displayDetails();

        // Ask the user to enter updated author name
        System.out.println("\nEnter updated author name: ");
        String updatedAuthor = sc.nextLine();

        // Call the setter method to modify private author
        book.setAuthor(updatedAuthor);

        // Display updated book details
        System.out.println("\nUpdated Book Details:");
        book.displayDetails();

        // Create an EBook object to demonstrate inheritance
        EBook ebook = new EBook(ISBN, title, updatedAuthor);

        // Display inherited public and protected attributes
        System.out.println("\nEBook Details:");
        ebook.displayEBookDetails();

        // Close the Scanner object
        sc.close();
    }
}

// Create a subclass to demonstrate public and protected member access
class EBook extends Book {

    // Create a constructor to initialize EBook details
    public EBook(String ISBN, String title, String author) {
        super(ISBN, title, author);
    }

    // Define a method to access inherited public and protected attributes
    public void displayEBookDetails() {
        System.out.println("ISBN: " + ISBN);
        System.out.println("Title: " + title);
        System.out.println("Author: " + getAuthor());
    }
}

