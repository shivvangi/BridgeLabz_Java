
package Inheritance;

/*
 * Author: Shivangi Singh
 * Program: Book
 *
 * Explanation:
 * This program demonstrates single inheritance.
 * Book is the superclass containing title and publicationYear.
 * Author is a subclass that inherits Book and adds name and bio.
 * The displayInfo() method displays both book and author details.
 * The super keyword is used to initialize superclass attributes.
 */

class LibraryManagement {

    // Declare common book attributes
    protected String title;
    protected int publicationYear;

    // Create a constructor to initialize book details
    public Book(String title, int publicationYear) {
        this.title = title;
        this.publicationYear = publicationYear;
    }

    // Display book information
    public void displayInfo() {
        System.out.println("Book Title: " + title);
        System.out.println("Publication Year: " + publicationYear);
    }
}

public class Author extends LibraryManagement {

    // Declare author-specific attributes
    private String name;
    private String bio;

    // Create a constructor to initialize book and author details
    public Author(String title, int publicationYear, String name, String bio) {
        super(title, publicationYear);
        this.name = name;
        this.bio = bio;
    }

    // Override displayInfo() to display complete information
    @Override
    public void displayInfo() {

        // Display superclass details
        super.displayInfo();

        // Display author details
        System.out.println("Author Name: " + name);
        System.out.println("Author Biography: " + bio);
    }

    public static void main(String[] args) {

        // Create an Author object
        Author author = new Author(
                "Wings of Fire",
                1999,
                "A.P.J. Abdul Kalam",
                "Former President of India and renowned scientist."
        );

        // Display book and author information
        author.displayInfo();
    }
}

