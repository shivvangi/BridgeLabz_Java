package JavaStrings.level1;

/*
 * Author: Shivangi Singh
 * Date: December 20, 2026
 * Program: IllegalArgumentExceptionDemo
 *
 * Explanation:
 * This program accepts a string from the user and demonstrates an exception caused by an invalid substring range.
 * The generateException() method calls substring() with a starting index greater than the ending index, which produces a runtime exception.
 * For Java String.substring(), this particular invalid range is reported as StringIndexOutOfBoundsException, which is a subclass of IndexOutOfBoundsException, rather than IllegalArgumentException.
 * The main() method catches the generated runtime exception so that the program can continue to the handling demonstration.
 * The handleException() method repeats the operation inside a try-catch block and includes the requested IllegalArgumentException and general RuntimeException handlers.
 * The program checks that the entered string is long enough for the selected indexes and closes the Scanner object.
 */

import java.util.Scanner;

public class IllegalArgumentException {

    // Generate an exception by passing an invalid range to substring()
    public static void generateException(String text) {

        // A start index greater than the end index is an invalid argument
        System.out.println(text.substring(5, 2));
    }

    // Demonstrate handling an invalid substring range
    public static void handleException(String text) {

        // Place the invalid substring operation inside a try block
        try {
            // This call throws StringIndexOutOfBoundsException for an invalid range
            System.out.println(text.substring(5, 2));
        } catch (IllegalArgumentException e) {
            // Handle IllegalArgumentException if it is thrown
            System.out.println("IllegalArgumentException handled: " + e.getMessage());
        } catch (RuntimeException e) {
            // Handle the actual runtime exception produced by String.substring()
            System.out.println("Runtime exception handled: " + e.getMessage());
        }
    }

    public static void main(String[] args) {

        // Create a Scanner object to take input from the user
        Scanner sc = new Scanner(System.in);

        // Accept a string long enough for the demonstration indexes
        System.out.print("Enter a string containing at least 6 characters: ");
        String text = sc.nextLine();

        // Ensure that the chosen invalid indexes can be attempted safely
        if (text.length() < 6) {
            System.out.println("Please enter at least 6 characters.");
        } else {
            // Demonstrate the method that generates the exception
            System.out.println("Generating an exception:");
            try {
                generateException(text);
            } catch (RuntimeException e) {
                System.out.println("Exception generated and caught in main: " + e);
            }

            // Demonstrate the method that handles the exception internally
            System.out.println("\nHandling the exception:");
            handleException(text);
        }

        // Close the Scanner object
        sc.close();
    }
}
