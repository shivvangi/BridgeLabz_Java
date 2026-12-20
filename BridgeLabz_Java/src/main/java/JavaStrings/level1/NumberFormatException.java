package JavaStrings.level1;

/*
 * Author: Shivangi Singh
 * Date: December 20, 2026
 * Program: NumberFormatExceptionDemo
 *
 * Explanation:
 * This program accepts text from the user and demonstrates NumberFormatException using Integer.parseInt().
 * The generateException() method attempts to convert the supplied text into an integer and displays the result if the conversion succeeds.
 * If the text contains characters that do not form a valid integer, parseInt() throws NumberFormatException.
 * The main() method catches this exception when calling the generating method so that the program can continue.
 * The handleException() method performs the conversion inside a try block and catches NumberFormatException specifically, followed by a general RuntimeException handler.
 * Finally, the program closes the Scanner object.
 */

import java.util.Scanner;

public class NumberFormatException {

    // Generate NumberFormatException by parsing non-numeric text
    public static void generateException(String text) {

        // Convert the text into an integer; non-numeric text causes an exception
        int number = Integer.parseInt(text);

        // Display the parsed number if conversion succeeds
        System.out.println("Converted number: " + number);
    }

    // Demonstrate handling NumberFormatException
    public static void handleException(String text) {

        // Place the conversion inside a try block
        try {
            // Attempt to convert the supplied text into an integer
            int number = Integer.parseInt(text);
            System.out.println("Converted number: " + number);
        } catch (NumberFormatException e) {
            // Handle text that does not represent a valid integer
            System.out.println("NumberFormatException handled: Enter numeric text.");
        } catch (RuntimeException e) {
            // Handle any other runtime exception
            System.out.println("Runtime exception handled: " + e.getMessage());
        }
    }

    public static void main(String[] args) {

        // Create a Scanner object to take input from the user
        Scanner sc = new Scanner(System.in);

        // Accept text that will be converted into an integer
        System.out.print("Enter text to convert into an integer: ");
        String text = sc.nextLine();

        // Demonstrate the method that generates the exception
        System.out.println("Generating NumberFormatException:");
        try {
            generateException(text);
        } catch (NumberFormatException e) {
            System.out.println("Exception generated and caught in main: " + e);
        }

        // Demonstrate the method that handles the exception internally
        System.out.println("\nHandling NumberFormatException:");
        handleException(text);

        // Close the Scanner object
        sc.close();
    }
}