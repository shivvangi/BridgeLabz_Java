package JavaStrings.level1;

/*
 * Author: Shivangi Singh
 * Date: December 20, 2026
 * Program: StringToCharacters
 *
 * Explanation:
 * This program takes a string as input from the user and converts it into a character array using two different approaches.
 * The getCharacters() method creates a character array of the same size as the string and uses charAt() inside a for loop to copy each character.
 * The main() method also uses the built-in toCharArray() method to create a second character array.
 * The compareArrays() method first checks whether both arrays have the same size and then compares each character at the corresponding index.
 * Finally, the program displays the contents of both arrays, displays whether they are equal, and closes the Scanner object.
 */

import java.util.Scanner;

public class StringToCharacters {

    // Convert a string into a character array without using toCharArray()
    public static char[] getCharacters(String text) {

        // Create an array with one position for every character
        char[] characters = new char[text.length()];

        // Copy each character into the corresponding array position
        for (int i = 0; i < text.length(); i++) {
            characters[i] = text.charAt(i);
        }

        // Return the character array
        return characters;
    }

    // Compare two character arrays element by element
    public static boolean compareArrays(char[] first, char[] second) {

        // Arrays with different sizes cannot contain the same sequence
        if (first.length != second.length) return false;

        // Compare the characters at each index
        for (int i = 0; i < first.length; i++) {
            if (first[i] != second[i]) return false;
        }
        return true;
    }

    public static void main(String[] args) {

        // Create a Scanner object to take input from the user
        Scanner sc = new Scanner(System.in);

        // Accept the text from the user
        System.out.print("Enter a string: ");
        String text = sc.next();

        // Convert the text using the user-defined method
        char[] userArray = getCharacters(text);

        // Convert the text using the built-in toCharArray() method
        char[] builtInArray = text.toCharArray();

        // Compare the two character arrays
        boolean same = compareArrays(userArray, builtInArray);

        // Display both arrays
        System.out.print("Characters using user-defined method: ");
        for (char ch : userArray) System.out.print(ch + " ");

        System.out.print("\nCharacters using toCharArray(): ");
        for (char ch : builtInArray) System.out.print(ch + " ");

        // Display the comparison result
        System.out.println("\nBoth arrays are equal: " + same);

        // Close the Scanner object
        sc.close();
    }
}