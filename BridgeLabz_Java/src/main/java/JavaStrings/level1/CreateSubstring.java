package JavaStrings.level1;

/*
 * Author: Shivangi Singh
 * Date: December 20, 2026
 * Program: CreateSubstring
 *
 * Explanation:
 * This program accepts a string and the starting and ending indexes required to create a substring.
 * It first validates the indexes to ensure that they are within the string boundaries and that the start index is not greater than the end index.
 * The createSubstring() method uses a loop and charAt() to collect characters from the starting index up to, but not including, the ending index.
 * A separate compareStrings() method compares the manually created substring with another string character by character.
 * The main() method also creates the substring using the built-in substring() method and displays both results and their comparison.
 * Finally, the program closes the Scanner object.
 */

import java.util.Scanner;

public class CreateSubstring {

    // Create a substring by reading characters between the given indexes
    public static String createSubstring(String text, int start, int end) {

        // Create a StringBuilder to collect the required characters
        StringBuilder result = new StringBuilder();

        // Append characters from start index up to, but not including, end index
        for (int i = start; i < end; i++) {
            result.append(text.charAt(i));
        }

        // Return the manually created substring
        return result.toString();
    }

    // Compare two strings character by character
    public static boolean compareStrings(String first, String second) {

        // Check whether both strings have the same length
        if (first.length() != second.length()) return false;

        // Compare every character at the corresponding index
        for (int i = 0; i < first.length(); i++) {
            if (first.charAt(i) != second.charAt(i)) return false;
        }
        return true;
    }

    public static void main(String[] args) {

        // Create a Scanner object to take input from the user
        Scanner sc = new Scanner(System.in);

        // Accept the original text and substring indexes
        System.out.print("Enter a string: ");
        String text = sc.next();

        System.out.print("Enter the starting index: ");
        int start = sc.nextInt();

        System.out.print("Enter the ending index: ");
        int end = sc.nextInt();

        // Validate the indexes before accessing the string
        if (start < 0 || end > text.length() || start > end) {
            System.out.println("Invalid substring indexes.");
        } else {

            // Create the substring using the user-defined method
            String manualResult = createSubstring(text, start, end);

            // Create the substring using the built-in substring() method
            String builtInResult = text.substring(start, end);

            // Compare the two substring results
            boolean same = compareStrings(manualResult, builtInResult);

            // Display both results and the comparison
            System.out.println("Substring using charAt(): " + manualResult);
            System.out.println("Substring using substring(): " + builtInResult);
            System.out.println("Both results are equal: " + same);
        }

        // Close the Scanner object
        sc.close();
    }
}