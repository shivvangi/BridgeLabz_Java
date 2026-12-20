package JavaStrings.level3;

/*
 * Author: Shivangi Singh
 * Date: December 20, 2026
 * Program: CharacterFrequencyASCII
 *
 * Explanation:
 * This program accepts a string and calculates the frequency of every distinct ASCII character in it.
 * The findFrequencies() method creates an integer array of size 256, where each character's ASCII value is used as an index.
 * A first loop visits every character using charAt() and increments the corresponding frequency counter.
 * The method then counts how many array positions contain a non-zero frequency so that it can create a two-dimensional String array of the exact required size.
 * A final loop stores each character and its frequency in the result array, converting both values to String form.
 * The main() method displays the returned character-frequency pairs in a table and closes the Scanner object.
 */

import java.util.Scanner;

public class CharacterFrequency {

    // Find character frequencies and return characters with their counts
    public static String[][] findFrequencies(String text) {

        // Create an array to count all 256 ASCII character values
        int[] frequency = new int[256];

        // Count each character using its ASCII value as the index
        for (int i = 0; i < text.length(); i++) {
            frequency[text.charAt(i)]++;
        }

        // Count how many distinct characters are present
        int distinctCount = 0;
        for (int i = 0; i < frequency.length; i++) {
            if (frequency[i] > 0) distinctCount++;
        }

        // Create a two-dimensional array for character and frequency
        String[][] result = new String[distinctCount][2];
        int row = 0;

        // Store each present character and its frequency
        for (int i = 0; i < frequency.length; i++) {
            if (frequency[i] > 0) {
                result[row][0] = String.valueOf((char) i);
                result[row][1] = String.valueOf(frequency[i]);
                row++;
            }
        }
        return result;
    }

    public static void main(String[] args) {

        // Create a Scanner object to accept a complete line
        Scanner sc = new Scanner(System.in);

        // Accept the text from the user
        System.out.print("Enter a text: ");
        String text = sc.nextLine();

        // Calculate the frequency of each character
        String[][] result = findFrequencies(text);

        // Display the characters and their frequencies
        System.out.printf("%-15s %s%n", "Character", "Frequency");
        for (String[] row : result) {
            System.out.printf("%-15s %s%n", row[0], row[1]);
        }

        // Close the Scanner object
        sc.close();
    }
}