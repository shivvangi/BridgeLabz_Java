package JavaStrings.level3;

/*
 * Author: Shivangi Singh
 * Date: December 20, 2026
 * Program: CharacterFrequencyUnique
 *
 * Explanation:
 * This program accepts a string and displays the frequency of each distinct character using a unique-character approach.
 * The uniqueCharacters() method uses nested loops to compare every character with the characters that appeared before it.
 * It stores a character only the first time it appears and then copies the unique values into a new array of the exact required size.
 * The findFrequencies() method creates an integer array of size 256 and uses ASCII values as indexes to count the frequency of every character.
 * It calls uniqueCharacters() to obtain the distinct characters and creates a two-dimensional String array containing each unique character and its frequency.
 * The main() method displays the resulting table and closes the Scanner object.
 */

import java.util.Scanner;

public class FrequencyUnique {

    // Find unique characters using nested loops
    public static char[] uniqueCharacters(String text) {
        char[] temporary = new char[text.length()];
        int count = 0;

        // Check each character against all earlier characters
        for (int i = 0; i < text.length(); i++) {
            char current = text.charAt(i);
            boolean found = false;
            for (int j = 0; j < i; j++) {
                if (text.charAt(j) == current) {
                    found = true;
                    break;
                }
            }
            if (!found) temporary[count++] = current;
        }

        // Copy the unique characters into an exact-size array
        char[] unique = new char[count];
        for (int i = 0; i < count; i++) unique[i] = temporary[i];
        return unique;
    }

    // Find character frequencies and store only unique characters
    public static String[][] findFrequencies(String text) {

        // Create an array to count all ASCII character values
        int[] frequency = new int[256];

        // Count every character in the text
        for (int i = 0; i < text.length(); i++) {
            frequency[text.charAt(i)]++;
        }

        // Get the unique characters using the user-defined method
        char[] unique = uniqueCharacters(text);
        String[][] result = new String[unique.length][2];

        // Store each unique character and its frequency
        for (int i = 0; i < unique.length; i++) {
            result[i][0] = String.valueOf(unique[i]);
            result[i][1] = String.valueOf(frequency[unique[i]]);
        }
        return result;
    }

    public static void main(String[] args) {

        // Create a Scanner object to accept a complete line
        Scanner sc = new Scanner(System.in);

        // Accept the text from the user
        System.out.print("Enter a text: ");
        String text = sc.nextLine();

        // Calculate the frequency of each unique character
        String[][] result = findFrequencies(text);

        // Display the character-frequency table
        System.out.printf("%-15s %s%n", "Character", "Frequency");
        for (String[] row : result) {
            System.out.printf("%-15s %s%n", row[0], row[1]);
        }

        // Close the Scanner object
        sc.close();
    }
}