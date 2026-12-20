package JavaStrings.level1;

/*
 * Author: Shivangi Singh
 * Date: December 20, 2026
 * Program: CompareStrings
 *
 * Explanation:
 * This program takes two strings as input from the user using the Scanner next() method.
 * It passes both strings to the compareStrings() method, which first checks whether their lengths are equal.
 * If the lengths are equal, a for loop compares the characters at corresponding indexes using charAt().
 * The method returns false as soon as a mismatch is found and returns true when all characters match.
 * The main() method also compares the strings using the built-in equals() method and displays both results.
 * Finally, it checks whether the two approaches produce the same result and closes the Scanner object.
 */

import java.util.Scanner;

public class CompareStrings {

    // Compare two strings character by character using charAt()
    public static boolean compareStrings(String first, String second) {

        // Strings with different lengths cannot be equal
        if (first.length() != second.length()) return false;

        // Compare characters at the same index
        for (int i = 0; i < first.length(); i++) {
            if (first.charAt(i) != second.charAt(i)) return false;
        }

        // Return true when every character matches
        return true;
    }

    public static void main(String[] args) {

        // Create a Scanner object to take input from the user
        Scanner sc = new Scanner(System.in);

        // Accept the two strings
        System.out.print("Enter the first string: ");
        String first = sc.next();

        System.out.print("Enter the second string: ");
        String second = sc.next();

        // Compare the strings using the user-defined method
        boolean userResult = compareStrings(first, second);

        // Compare the strings using the built-in equals() method
        boolean builtInResult = first.equals(second);

        // Display both comparison results
        System.out.println("Result using charAt(): " + userResult);
        System.out.println("Result using equals(): " + builtInResult);
        System.out.println("Both methods give the same result: " + (userResult == builtInResult));

        // Close the Scanner object
        sc.close();
    }
}