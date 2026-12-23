
package JavaClassObjects.level2;

/*
 * Author: Shivangi Singh
 * Date: December 17, 2026
 * Program: PalindromeChecker
 *
 * Explanation:
 * This program creates a PalindromeChecker class with text as
 * its attribute. It uses a constructor to initialize the text
 * entered by the user.
 * An isPalindrome() method checks whether the given text reads
 * the same forward and backward by comparing characters from
 * both ends of the string.
 * A displayResult() method displays whether the entered text
 * is a palindrome or not.
 * The main() method takes a string as input, creates a
 * PalindromeChecker object, and calls the displayResult()
 * method. Finally, it closes the Scanner object.
 */

import java.util.Scanner;

public class PalindromeChecker {

    // Declare a private attribute to store the entered text
    private String text;

    // Create a constructor to initialize the text
    public PalindromeChecker(String text) {
        this.text = text;
    }

    // Define a method to check whether the text is a palindrome
    public boolean isPalindrome() {

        // Convert the text to lowercase and remove spaces
        String cleanedText = text.replaceAll("\\s+", "").toLowerCase();

        // Initialize pointers at the beginning and end of the string
        int start = 0;
        int end = cleanedText.length() - 1;

        // Compare characters from both ends of the string
        while (start < end) {

            // Return false if the characters do not match
            if (cleanedText.charAt(start) != cleanedText.charAt(end)) {
                return false;
            }

            // Move the pointers towards the center
            start++;
            end--;
        }

        // Return true if all characters match
        return true;
    }

    // Define a method to display the palindrome result
    public void displayResult() {

        System.out.println("Entered Text: " + text);

        // Check and display whether the text is a palindrome
        if (isPalindrome()) {
            System.out.println("The given text is a Palindrome.");
        } else {
            System.out.println("The given text is not a Palindrome.");
        }
    }

    public static void main(String[] args) {

        // Create a Scanner object to take input from the user
        Scanner sc = new Scanner(System.in);

        // Ask the user to enter a string
        System.out.println("Enter a string: ");
        String text = sc.nextLine();

        // Create a PalindromeChecker object using the entered text
        PalindromeChecker checker = new PalindromeChecker(text);

        // Call the method to display the palindrome result
        checker.displayResult();

        // Close the Scanner object
        sc.close();
    }
}
