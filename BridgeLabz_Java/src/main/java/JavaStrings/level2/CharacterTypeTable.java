package JavaStrings.level2;

/*
 * Author: Shivangi Singh
 * Date: December 20, 2026
 * Program: CharacterTypeTable
 *
 * Explanation:
 * This program accepts a complete line of text and identifies the type of every character in it.
 * The getCharacterType() method converts uppercase English letters into lowercase using ASCII values and then checks whether the character is a vowel, consonant, or not a letter.
 * The classifyCharacters() method creates a two-dimensional String array with one row for every character and two columns for the character and its classification.
 * It uses charAt() to read each character and String.valueOf() to store that character as a String.
 * The displayTable() method prints the two-dimensional array in aligned columns so that every character and its type can be read easily.
 * The main() method calls these methods in order and closes the Scanner object.
 */

import java.util.Scanner;

public class CharacterTypeTable {

    // Return the type of a character
    public static String getCharacterType(char ch) {

        // Convert uppercase English letters into lowercase
        if (ch >= 'A' && ch <= 'Z') ch = (char) (ch + 32);

        // Return Not a Letter for spaces, digits, and symbols
        if (ch < 'a' || ch > 'z') return "Not a Letter";

        // Identify the five vowels
        if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
            return "Vowel";
        }
        return "Consonant";
    }

    // Store each character and its classification in a two-dimensional array
    public static String[][] classifyCharacters(String text) {
        String[][] result = new String[text.length()][2];

        // Store the character and its type in separate columns
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            result[i][0] = String.valueOf(ch);
            result[i][1] = getCharacterType(ch);
        }
        return result;
    }

    // Display the character classification array in a table
    public static void displayTable(String[][] data) {
        System.out.printf("%-15s %s%n", "Character", "Type");
        for (String[] row : data) {
            System.out.printf("%-15s %s%n", row[0], row[1]);
        }
    }

    public static void main(String[] args) {

        // Create a Scanner object to take a complete line as input
        Scanner sc = new Scanner(System.in);

        // Accept the text from the user
        System.out.print("Enter a text: ");
        String text = sc.nextLine();

        // Classify every character in the text
        String[][] result = classifyCharacters(text);

        // Display the character and its type in tabular format
        displayTable(result);

        // Close the Scanner object
        sc.close();
    }
}