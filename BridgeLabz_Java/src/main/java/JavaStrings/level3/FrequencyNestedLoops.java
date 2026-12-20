package JavaStrings.level3;

/*
 * Author: Shivangi Singh
 * Date: December 20, 2026
 * Program: CharacterFrequencyNestedLoops
 *
 * Explanation:
 * This program accepts a string and calculates character frequencies using nested loops.
 * The findFrequencies() method first converts the input text into a character array using toCharArray() and creates a parallel integer array to store frequencies.
 * The outer loop selects a character and initializes its frequency to one, while the inner loop checks the remaining positions for duplicates.
 * Whenever a duplicate is found, the frequency is increased and the duplicate position is marked with the character '0' so that it is not counted again.
 * The method counts the unmarked characters, creates a one-dimensional String array of the required size, and stores each character together with its frequency.
 * The main() method displays the returned frequency entries and closes the Scanner object.
 * Note: this marking approach treats the character '0' as the duplicate marker, so an actual digit zero in the input can be confused with a marked position.
 */

import java.util.Scanner;

public class FrequencyNestedLoops {

    // Find character frequencies using nested loops and toCharArray()
    public static String[] findFrequencies(String text) {

        // Convert the text into a character array
        char[] characters = text.toCharArray();

        // Create an array to store the frequency of each character
        int[] frequency = new int[characters.length];

        // Compare each character with the characters that follow it
        for (int i = 0; i < characters.length; i++) {

            // Skip characters already counted in an earlier iteration
            if (characters[i] == '0') continue;

            // Initialize the current character's frequency to one
            frequency[i] = 1;

            // Check the remaining characters for duplicates
            for (int j = i + 1; j < characters.length; j++) {
                if (characters[i] == characters[j]) {
                    frequency[i]++;
                    characters[j] = '0';
                }
            }
        }

        // Count the distinct characters that were not marked as duplicates
        int distinctCount = 0;
        for (int i = 0; i < characters.length; i++) {
            if (characters[i] != '0') distinctCount++;
        }

        // Create a result array for character-frequency pairs
        String[] result = new String[distinctCount];
        int index = 0;

        // Store each character and its frequency in one result string
        for (int i = 0; i < characters.length; i++) {
            if (characters[i] != '0') {
                result[index++] = characters[i] + " : " + frequency[i];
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

        // Find the character frequencies using nested loops
        String[] result = findFrequencies(text);

        // Display the frequency of each distinct character
        System.out.println("Character frequencies:");
        for (String item : result) System.out.println(item);

        // Close the Scanner object
        sc.close();
    }
}