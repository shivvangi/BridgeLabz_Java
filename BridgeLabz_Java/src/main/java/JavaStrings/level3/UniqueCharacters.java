package JavaStrings.level3;

/*
 * Author: Shivangi Singh
 * Date: December 20, 2026
 * Program: UniqueCharacters
 *
 * Explanation:
 * This program accepts a complete line of text and finds the unique characters in the order in which they first appear.
 * The findLength() method determines the number of characters without using the built-in length() method by accessing characters with charAt() until an exception occurs.
 * The findUniqueCharacters() method creates a temporary array large enough to hold every character in the text.
 * It uses a nested loop: the outer loop selects each character, while the inner loop checks whether the same character appeared at an earlier index.
 * A character is added to the temporary array only when it has not appeared before.
 * The method then creates a new array of the exact required size, copies the unique characters into it, and returns it.
 * The main() method displays the returned characters and closes the Scanner object.
 */

import java.util.Scanner;

public class UniqueCharacters {

    // Find the string length without using the length() method
    public static int findLength(String text) {
        int count = 0;
        while (true) {
            try {
                text.charAt(count);
                count++;
            } catch (StringIndexOutOfBoundsException e) {
                break;
            }
        }
        return count;
    }

    // Find unique characters by comparing each character with earlier characters
    public static char[] findUniqueCharacters(String text) {
        int n = findLength(text);
        char[] temporary = new char[n];
        int uniqueCount = 0;

        // Check each character against all characters before it
        for (int i = 0; i < n; i++) {
            char current = text.charAt(i);
            boolean alreadyPresent = false;

            for (int j = 0; j < i; j++) {
                if (text.charAt(j) == current) {
                    alreadyPresent = true;
                    break;
                }
            }

            // Store the character only when it has not appeared earlier
            if (!alreadyPresent) temporary[uniqueCount++] = current;
        }

        // Create an exact-size array containing only the unique characters
        char[] unique = new char[uniqueCount];
        for (int i = 0; i < uniqueCount; i++) unique[i] = temporary[i];

        return unique;
    }

    public static void main(String[] args) {

        // Create a Scanner object to accept a complete line
        Scanner sc = new Scanner(System.in);

        // Accept the text from the user
        System.out.print("Enter a text: ");
        String text = sc.nextLine();

        // Find the unique characters
        char[] unique = findUniqueCharacters(text);

        // Display the unique characters in their first-occurrence order
        System.out.print("Unique characters: ");
        for (char ch : unique) System.out.print(ch + " ");

        // Close the Scanner object
        sc.close();
    }
}