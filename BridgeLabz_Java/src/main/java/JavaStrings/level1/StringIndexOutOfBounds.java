package JavaStrings.level1;

/*
 * Author: Shivangi Singh
 * Date: December 20, 2026
 * Program: StringIndexOutOfBoundsDemo
 *
 * Explanation:
 * This program accepts a string from the user and demonstrates StringIndexOutOfBoundsException.
 * The generateException() method accesses the character at an index equal to the string length, even though valid indexes range from zero to length minus one.
 * This invalid charAt() call causes Java to throw StringIndexOutOfBoundsException.
 * The main() method calls the generating method inside a try-catch block to display the exception without stopping the remaining demonstration.
 * The handleException() method performs the same invalid access inside a try block and catches the specific exception, followed by a general RuntimeException catch block.
 * Finally, the program closes the Scanner object.
 */

import java.util.Scanner;

public class StringIndexOutOfBounds {

    // Generate StringIndexOutOfBoundsException using an invalid index
    public static void generateException(String text) {

        // Access an index equal to the string length, which is outside the valid range
        System.out.println(text.charAt(text.length()));
    }

    // Demonstrate handling StringIndexOutOfBoundsException
    public static void handleException(String text) {

        // Place the invalid access inside a try block
        try {
            // Attempt to access a character beyond the last valid index
            System.out.println(text.charAt(text.length()));
        } catch (StringIndexOutOfBoundsException e) {
            // Handle the specific string index exception
            System.out.println("StringIndexOutOfBoundsException handled: " + e.getMessage());
        } catch (RuntimeException e) {
            // Handle any other runtime exception
            System.out.println("Runtime exception handled: " + e.getMessage());
        }
    }

    public static void main(String[] args) {

        // Create a Scanner object to take input from the user
        Scanner sc = new Scanner(System.in);

        // Accept a string from the user
        System.out.print("Enter a string: ");
        String text = sc.nextLine();

        // Demonstrate the method that generates the exception
        System.out.println("Generating StringIndexOutOfBoundsException:");
        try {
            generateException(text);
        } catch (StringIndexOutOfBoundsException e) {
            System.out.println("Exception generated and caught in main: " + e);
        }

        // Demonstrate the method that handles the exception internally
        System.out.println("\nHandling StringIndexOutOfBoundsException:");
        handleException(text);

        // Close the Scanner object
        sc.close();
    }
}