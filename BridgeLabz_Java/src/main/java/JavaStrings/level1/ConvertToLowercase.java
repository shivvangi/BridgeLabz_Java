package JavaStrings.level1;

/*
 * Author: Shivangi Singh
 * Date: December 20, 2026
 * Program: ConvertToLowercase
 *
 * Explanation:
 * This program accepts a complete line of text from the user, including spaces, and converts it into lowercase.
 * The convertToLowercase() method visits every character using a for loop and reads it with charAt().
 * If a character is an uppercase English letter between 'A' and 'Z', the method adds 32 to its ASCII value to obtain the corresponding lowercase letter.
 * Characters that are not uppercase English letters, such as spaces, digits, punctuation, and existing lowercase letters, are kept unchanged.
 * The main() method also converts the original text using the built-in toLowerCase() method and calls compareStrings() to compare both results character by character.
 * Finally, it displays the converted strings, displays whether they match, and closes the Scanner object.
 */

import java.util.Scanner;

public class ConvertToLowercase {

    // Convert uppercase English letters into lowercase using ASCII values
    public static String convertToLowercase(String text) {

        // Use StringBuilder to construct the converted text
        StringBuilder result = new StringBuilder();

        // Visit every character in the input string
        for (int i = 0; i < text.length(); i++) {

            // Read the current character
            char ch = text.charAt(i);

            // Convert uppercase letters by adding the ASCII difference of 32
            if (ch >= 'A' && ch <= 'Z') {
                ch = (char) (ch + 32);
            }

            // Add the converted or unchanged character to the result
            result.append(ch);
        }

        // Return the complete lowercase string
        return result.toString();
    }

    // Compare two strings using charAt()
    public static boolean compareStrings(String first, String second) {

        // Check whether the lengths are equal
        if (first.length() != second.length()) return false;

        // Compare characters at corresponding indexes
        for (int i = 0; i < first.length(); i++) {
            if (first.charAt(i) != second.charAt(i)) return false;
        }
        return true;
    }

    public static void main(String[] args) {

        // Create a Scanner object to take input from the user
        Scanner sc = new Scanner(System.in);

        // Accept the complete text, including spaces
        System.out.print("Enter a text: ");
        String text = sc.nextLine();

        // Convert the text using the user-defined method
        String manualResult = convertToLowercase(text);

        // Convert the text using the built-in toLowerCase() method
        String builtInResult = text.toLowerCase();

        // Compare both lowercase results using the user-defined method
        boolean same = compareStrings(manualResult, builtInResult);

        // Display both results and the comparison
        System.out.println("Lowercase using charAt(): " + manualResult);
        System.out.println("Lowercase using toLowerCase(): " + builtInResult);
        System.out.println("Both results are equal: " + same);

        // Close the Scanner object
        sc.close();
    }
}
