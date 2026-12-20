package JavaStrings.level3;

/*
 * Author: Shivangi Singh
 * Date: December 20, 2026
 * Program: FirstNonRepeatingCharacter
 *
 * Explanation:
 * This program accepts a string and finds the first character that appears exactly once.
 * The findFirstNonRepeating() method creates an integer frequency array of size 256, using each ASCII character value as an index.
 * Its first loop visits every character using charAt() and increments the corresponding frequency position.
 * A second loop scans the original text from left to right and checks the frequency of each character.
 * The first character whose frequency is exactly one is returned immediately, ensuring that the result is the first non-repeating character in the original order.
 * If no character appears exactly once, the method returns the null character as a marker.
 * The main() method displays the character or an appropriate message and closes the Scanner object.
 */

import java.util.Scanner;

public class FirstNonRepeatingCharacter {

    // Find the first character that occurs exactly once
    public static char findFirstNonRepeating(String text) {

        // Create a frequency array for all 256 ASCII character values
        int[] frequency = new int[256];

        // Count how many times each character appears
        for (int i = 0; i < text.length(); i++) {
            frequency[text.charAt(i)]++;
        }

        // Scan from left to right to find the first character with frequency one
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (frequency[ch] == 1) return ch;
        }

        // Return a null character when no non-repeating character exists
        return '\0';
    }

    public static void main(String[] args) {

        // Create a Scanner object to accept a complete line
        Scanner sc = new Scanner(System.in);

        // Accept the input text
        System.out.print("Enter a text: ");
        String text = sc.nextLine();

        // Find the first non-repeating character
        char result = findFirstNonRepeating(text);

        // Display the result or a message when no such character exists
        if (result == '\0') {
            System.out.println("No non-repeating character found.");
        } else {
            System.out.println("First non-repeating character: " + result);
        }

        // Close the Scanner object
        sc.close();
    }
}