package JavaStrings.level2;

/*
 * Author: Shivangi Singh
 * Date: December 20, 2026
 * Program: StringLengthWithoutLength
 *
 * Explanation:
 * This program accepts a word from the user using the Scanner next() method.
 * The findLength() method calculates the number of characters without calling the built-in length() method.
 * It initializes a counter to zero and uses an infinite while loop to attempt to access the character at the current counter index using charAt().
 * Whenever the character exists, the counter is increased by one; when the index moves beyond the last character, charAt() throws StringIndexOutOfBoundsException.
 * The catch block handles that exception and stops the loop, after which the method returns the counter as the string length.
 * The main() method compares the returned value with the built-in length() result, displays both values, and closes the Scanner object.
 */

import java.util.Scanner;

public class StringLengthWithoutLength {

    // Find the length by accessing characters until charAt() throws an exception
    public static int findLength(String text) {

        // Initialize the character count
        int count = 0;

        // Continue until the first invalid character index is reached
        while (true) {
            try {
                // Access the current character to check whether the index exists
                text.charAt(count);

                // Increase the count when the character exists
                count++;
            } catch (StringIndexOutOfBoundsException e) {
                // Stop when charAt() reaches an index outside the string
                break;
            }
        }

        // Return the number of valid characters
        return count;
    }

    public static void main(String[] args) {

        // Create a Scanner object to take input from the user
        Scanner sc = new Scanner(System.in);

        // Accept a single word using next()
        System.out.print("Enter a word: ");
        String text = sc.next();

        // Find the length using the user-defined method
        int manualLength = findLength(text);

        // Find the length using the built-in method for comparison
        int builtInLength = text.length();

        // Display both length values
        System.out.println("Length without length(): " + manualLength);
        System.out.println("Length using length(): " + builtInLength);

        // Close the Scanner object
        sc.close();
    }
}