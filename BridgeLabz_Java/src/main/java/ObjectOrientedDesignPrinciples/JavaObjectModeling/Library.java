
package ObjectOrientedDesignPrinciples.JavaObjectModeling;

/*
 * Author: Shivangi Singh
 * Program: Library
 *
 * Explanation:
 * This program demonstrates aggregation between Library and Book.
 * The Book class stores the title and author of a book.
 * The Library class contains an ArrayList of Book objects.
 * A library can contain multiple books, but Book objects can
 * exist independently of a Library.
 * The addBook() method adds an existing book to a library.
 * The displayBooks() method displays all books in a library.
 * The main() method creates books independently and adds them
 * to different libraries to demonstrate aggregation.
 */

import java.util.ArrayList;

class Book {

    // Declare instance variables to store book details
    private String title;
    private String author;

    // Create a constructor to initialize book details
    public Book(String title, String author) {
        this.title = title;
        this.author = author;
    }

    // Define a method to display book details
    public void displayBook() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
    }
}

public class Library {

    // Store multiple Book objects using ArrayList
    private ArrayList<Book> books;

    // Declare library name
    private String libraryName;

    // Create a constructor to initialize library
    public Library(String libraryName) {
        this.libraryName = libraryName;
        books = new ArrayList<>();
    }

    // Add an existing Book object to the library
    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book added to " + libraryName);
    }

    // Display all books in the library
    public void displayBooks() {
        System.out.println("\nBooks in " + libraryName + ":");

        // Iterate through the ArrayList
        for (Book book : books) {
            book.displayBook();
            System.out.println();
        }
    }

    public static void main(String[] args) {

        // Create Book objects independently
        Book book1 = new Book("The Alchemist", "Paulo Coelho");
        Book book2 = new Book("Wings of Fire", "A.P.J. Abdul Kalam");
        Book book3 = new Book("Atomic Habits", "James Clear");

        // Create two Library objects
        Library library1 = new Library("Central Library");
        Library library2 = new Library("College Library");

        // Add existing books to different libraries
        library1.addBook(book1);
        library1.addBook(book2);

        library2.addBook(book2);
        library2.addBook(book3);

        // Display books in both libraries
        library1.displayBooks();
        library2.displayBooks();
    }
}

