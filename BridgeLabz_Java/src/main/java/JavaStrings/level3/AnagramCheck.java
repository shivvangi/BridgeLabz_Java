package JavaStrings.level3;

/*
 * Author: Shivangi Singh
 * Date: December 20, 2026
 * Program: AnagramCheck
 *
 * Explanation:
 * This program accepts two texts from the user and checks whether they are anagrams.
 * The areAnagrams() method first compares the lengths of the two texts; if the lengths differ, the method immediately returns false.
 * It then creates two integer frequency arrays of size 256, using ASCII values as indexes.
 * One loop counts the occurrences of every character in the first text, and another loop counts the occurrences in the second text.
 * A final loop compares the two frequency arrays; if any character has a different frequency, the texts are not anagrams.
 * If all frequencies match, the method returns true.
 * The main() method displays whether the two entered texts are anagrams and closes the Scanner object.
 * This implementation is case-sensitive and treats spaces and punctuation as characters.
 */

import java.util.Scanner;

public class AnagramCheck {

    // Check whether two texts contain the same characters with the same frequencies
    public static boolean areAnagrams(String first, String second) {

        // Different lengths cannot be anagrams
        if (first.length() != second.length()) return false;

        // Create frequency arrays for the 256 ASCII characters
        int[] firstFrequency = new int[256];
        int[] secondFrequency = new int[256];

        // Count each character in the first text
        for (int i = 0; i < first.length(); i++) {
            firstFrequency[first.charAt(i)]++;
        }

        // Count each character in the second text
        for (int i = 0; i < second.length(); i++) {
            secondFrequency[second.charAt(i)]++;
        }

        // Compare the frequency of every ASCII character
        for (int i = 0; i < 256; i++) {
            if (firstFrequency[i] != secondFrequency[i]) return false;
        }
        return true;
    }

    public static void main(String[] args) {

        // Create a Scanner object to accept both texts
        Scanner sc = new Scanner(System.in);

        // Accept the first text
        System.out.print("Enter the first text: ");
        String first = sc.nextLine();

        // Accept the second text
        System.out.print("Enter the second text: ");
        String second = sc.nextLine();

        // Check whether the two texts are anagrams
        boolean result = areAnagrams(first, second);

        // Display the result
        if (result) System.out.println("The texts are anagrams.");
        else System.out.println("The texts are not anagrams.");

        // Close the Scanner object
        sc.close();
    }
}