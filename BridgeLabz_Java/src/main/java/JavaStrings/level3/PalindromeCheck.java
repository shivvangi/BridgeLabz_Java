package JavaStrings.level3;

/*
 * Author: Shivangi Singh
 * Date: December 20, 2026
 * Program: PalindromeCheck
 *
 * Explanation:
 * This program accepts a text and checks whether it is a palindrome using three different approaches.
 * The first method compares characters from the beginning and end of the string using two indexes that move toward the center; it returns false immediately when a pair does not match.
 * The second method performs the same comparison recursively, using the condition start greater than or equal to end as its base case.
 * The third approach creates the original character array with toCharArray(), uses a separate method to reverse the string with charAt(), and compares the original and reversed arrays element by element.
 * The main() method calls all three palindrome-checking methods and displays the result of each approach.
 * The program treats the input exactly as entered, so spaces and letter case are included in the comparison, and finally closes the Scanner object.
 */

import java.util.Scanner;

public class PalindromeCheck {

    // Logic 1: Compare characters from the beginning and end using a loop
    public static boolean isPalindromeIterative(String text) {
        int start = 0;
        int end = text.length() - 1;

        // Move inward while comparing matching positions
        while (start < end) {
            if (text.charAt(start) != text.charAt(end)) return false;
            start++;
            end--;
        }
        return true;
    }

    // Logic 2: Compare characters recursively
    public static boolean isPalindromeRecursive(String text, int start, int end) {

        // Reaching or crossing the middle means all pairs matched
        if (start >= end) return true;

        // Return false when the current pair does not match
        if (text.charAt(start) != text.charAt(end)) return false;

        // Compare the next pair by moving both indexes inward
        return isPalindromeRecursive(text, start + 1, end - 1);
    }

    // Reverse a string using charAt() and return the reversed character array
    public static char[] reverseString(String text) {
        char[] reverse = new char[text.length()];

        // Copy characters from the end of the string to the beginning of the array
        for (int i = 0; i < text.length(); i++) {
            reverse[i] = text.charAt(text.length() - 1 - i);
        }
        return reverse;
    }

    // Logic 3: Compare the original character array with the reversed array
    public static boolean isPalindromeUsingArrays(String text) {
        char[] original = text.toCharArray();
        char[] reverse = reverseString(text);

        // Compare both arrays element by element
        for (int i = 0; i < original.length; i++) {
            if (original[i] != reverse[i]) return false;
        }
        return true;
    }

    public static void main(String[] args) {

        // Create a Scanner object to accept a complete line
        Scanner sc = new Scanner(System.in);

        // Accept the text from the user
        System.out.print("Enter a text: ");
        String text = sc.nextLine();

        // Perform palindrome checking using all three approaches
        boolean iterative = isPalindromeIterative(text);
        boolean recursive = isPalindromeRecursive(text, 0, text.length() - 1);
        boolean arrays = isPalindromeUsingArrays(text);

        // Display the result from each approach
        System.out.println("Palindrome using iteration: " + iterative);
        System.out.println("Palindrome using recursion: " + recursive);
        System.out.println("Palindrome using character arrays: " + arrays);

        // Close the Scanner object
        sc.close();
    }
}
