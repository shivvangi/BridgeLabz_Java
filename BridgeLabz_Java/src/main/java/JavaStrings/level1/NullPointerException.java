package JavaStrings.level1;

/*
 * Author: Shivangi Singh
 * Date: December 20, 2026
 * Program: NullPointerExceptionDemo
 *
 * Explanation:
 * This program demonstrates how a NullPointerException occurs and how it can be handled using a try-catch block.
 * The generateException() method declares a String variable and assigns null to it, meaning that it does not refer to any String object.
 * When the method calls length() on this null reference, Java throws a NullPointerException.
 * The main() method calls this method inside a try-catch block so that the demonstration does not terminate the entire program.
 * The handleException() method repeats the null reference example but places the risky statement inside its own try-catch block.
 * It catches NullPointerException specifically and also includes a general RuntimeException catch block.
 * Finally, the program displays messages explaining both the generated and handled exception cases.
 */

public class NullPointerException {

    // Generate a NullPointerException by accessing a method on a null reference
    public static void generateException() {

        // Declare a String reference without creating a String object
        String text = null;

        // Calling a method on null causes NullPointerException
        System.out.println(text.length());
    }

    // Demonstrate how to handle NullPointerException
    public static void handleException() {

        // Initialize the String reference to null
        String text = null;

        // Use try-catch to prevent the program from terminating unexpectedly
        try {
            // This statement causes NullPointerException
            System.out.println(text.length());
        } catch (NullPointerException e) {
            // Display a helpful message when the exception occurs
            System.out.println("NullPointerException handled: String reference is null.");
        } catch (RuntimeException e) {
            // Handle any other runtime exception
            System.out.println("Runtime exception handled: " + e.getMessage());
        }
    }

    public static void main(String[] args) {

        // Demonstrate the method that generates the exception
        System.out.println("Generating NullPointerException:");
        try {
            generateException();
        } catch (NullPointerException e) {
            System.out.println("Exception generated and caught in main: " + e);
        }

        // Demonstrate the method that handles the exception internally
        System.out.println("\nHandling NullPointerException inside the method:");
        handleException();
    }
}

