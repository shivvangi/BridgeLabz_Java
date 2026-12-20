package JavaStrings.level2;

/*
 * Author: Shivangi Singh
 * Date: December 20, 2026
 * Program: TrimSpacesManual
 *
 * Explanation:
 * This program accepts a complete line of text that may contain spaces at the beginning or end.
 * The findTrimIndexes() method uses one loop condition to move the starting index past leading spaces and another to move the ending index backward past trailing spaces.
 * It returns the first valid character index and the exclusive ending index in an integer array.
 * The createSubstring() method uses charAt() to copy only the characters between these indexes into a StringBuilder and returns the manually trimmed string.
 * The main() method also calls the built-in trim() method and uses compareStrings() to compare the two results character by character.
 * Finally, it displays both results in quotation marks, displays whether they match, and closes the Scanner object.
 */

import java.util.Scanner;

public class TrimSpacesManual {

    // Find the first and last indexes that are not spaces
    public static int[] findTrimIndexes(String text) {
        int start = 0;
        int end = text.length() - 1;

        // Move start forward while leading spaces are present
        while (start <= end && text.charAt(start) == ' ') start++;

        // Move end backward while trailing spaces are present
        while (end >= start && text.charAt(end) == ' ') end--;

        // Return the start index and exclusive end index
        return new int[]{start, end + 1};
    }

    // Create a substring manually using charAt()
    public static String createSubstring(String text, int start, int end) {
        StringBuilder result = new StringBuilder();

        // Copy characters from start up to, but not including, end
        for (int i = start; i < end; i++) result.append(text.charAt(i));

        return result.toString();
    }

    // Compare strings character by character
    public static boolean compareStrings(String first, String second) {
        if (first.length() != second.length()) return false;
        for (int i = 0; i < first.length(); i++) {
            if (first.charAt(i) != second.charAt(i)) return false;
        }
        return true;
    }

    public static void main(String[] args) {

        // Create a Scanner object to accept a complete line
        Scanner sc = new Scanner(System.in);

        // Accept text that may contain leading and trailing spaces
        System.out.print("Enter text with possible leading and trailing spaces: ");
        String text = sc.nextLine();

        // Find the indexes that exclude leading and trailing spaces
        int[] indexes = findTrimIndexes(text);

        // Create the trimmed text using the user-defined method
        String manualResult = createSubstring(text, indexes[0], indexes[1]);

        // Trim the same text using the built-in trim() method
        String builtInResult = text.trim();

        // Compare the two trimmed results
        boolean same = compareStrings(manualResult, builtInResult);

        // Display the results inside quotation marks to show removed spaces
        System.out.println("Manual trim: \"" + manualResult + "\"");
        System.out.println("Built-in trim(): \"" + builtInResult + "\"");
        System.out.println("Both results are equal: " + same);

        // Close the Scanner object
        sc.close();
    }
}
