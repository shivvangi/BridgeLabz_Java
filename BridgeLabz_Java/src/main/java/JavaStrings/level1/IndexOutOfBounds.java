package JavaStrings.level1;

/*
 * Author: Shivangi Singh
 * Date: December 20, 2026
 * Program: ArrayIndexOutOfBoundsDemo
 *
 * Explanation:
 * This program accepts the names of three people and stores them in a String array.
 * The generateException() method tries to access the array at an index equal to its length, although the last valid index is length minus one.
 * This invalid access causes ArrayIndexOutOfBoundsException.
 * The main() method calls the generating method inside a try-catch block and displays the exception.
 * The handleException() method repeats the invalid access inside its own try block and catches ArrayIndexOutOfBoundsException specifically, followed by a general RuntimeException handler.
 * Finally, the program closes the Scanner object.
 */

import java.util.Scanner;

public class IndexOutOfBounds {

    // Generate ArrayIndexOutOfBoundsException using an invalid array index
    public static void generateException(String[] names) {

        // Access an index equal to the array length, which is not valid
        System.out.println(names[names.length]);
    }

    // Demonstrate handling ArrayIndexOutOfBoundsException
    public static void handleException(String[] names) {

        // Place the invalid array access inside a try block
        try {
            System.out.println(names[names.length]);
        } catch (ArrayIndexOutOfBoundsException e) {
            // Handle the specific array index exception
            System.out.println("ArrayIndexOutOfBoundsException handled: " + e.getMessage());
        } catch (RuntimeException e) {
            // Handle any other runtime exception
            System.out.println("Runtime exception handled: " + e.getMessage());
        }
    }

    public static void main(String[] args) {

        // Create a Scanner object to take input from the user
        Scanner sc = new Scanner(System.in);

        // Create an array to store the names of three people
        String[] names = new String[3];

        // Accept the names from the user
        for (int i = 0; i < names.length; i++) {
            System.out.print("Enter name " + (i + 1) + ": ");
            names[i] = sc.nextLine();
        }

        // Demonstrate the method that generates the exception
        System.out.println("Generating ArrayIndexOutOfBoundsException:");
        try {
            generateException(names);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Exception generated and caught in main: " + e);
        }

        // Demonstrate the method that handles the exception internally
        System.out.println("\nHandling ArrayIndexOutOfBoundsException:");
        handleException(names);

        // Close the Scanner object
        sc.close();
    }
}