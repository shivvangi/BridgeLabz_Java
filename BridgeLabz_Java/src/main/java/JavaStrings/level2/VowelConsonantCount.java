package JavaStrings.level2;

/*
 * Author: Shivangi Singh
 * Date: December 20, 2026
 * Program: VowelConsonantCount
 *
 * Explanation:
 * This program accepts a complete line of text from the user and counts the vowels and consonants present in it.
 * The getCharacterType() method first converts an uppercase English letter into lowercase using the ASCII difference of 32.
 * It then checks whether the character is an English alphabet letter; if it is not, the method returns Not a Letter.
 * For alphabetic characters, the method checks whether the character is a, e, i, o, or u and returns Vowel; all other letters are classified as Consonant.
 * The countVowelsConsonants() method uses charAt() to visit every character, calls the classification method, and increments the appropriate counter.
 * It returns the vowel and consonant counts in an integer array, which the main() method displays before closing the Scanner object.
 */

import java.util.Scanner;

public class VowelConsonantCount {

    // Identify whether a character is a vowel, consonant, or not a letter
    public static String getCharacterType(char ch) {

        // Convert an uppercase English letter into lowercase using ASCII values
        if (ch >= 'A' && ch <= 'Z') ch = (char) (ch + 32);

        // Check whether the character is an English alphabet letter
        if (ch < 'a' || ch > 'z') return "Not a Letter";

        // Check whether the letter is one of the five vowels
        if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
            return "Vowel";
        }

        // All remaining English letters are consonants
        return "Consonant";
    }

    // Count vowels and consonants in a string using charAt()
    public static int[] countVowelsConsonants(String text) {
        int vowels = 0;
        int consonants = 0;

        // Visit each character and classify it
        for (int i = 0; i < text.length(); i++) {
            String type = getCharacterType(text.charAt(i));
            if (type.equals("Vowel")) vowels++;
            else if (type.equals("Consonant")) consonants++;
        }
        return new int[]{vowels, consonants};
    }

    public static void main(String[] args) {

        // Create a Scanner object to accept a complete line
        Scanner sc = new Scanner(System.in);

        // Take the text as input
        System.out.print("Enter a text: ");
        String text = sc.nextLine();

        // Find the number of vowels and consonants
        int[] counts = countVowelsConsonants(text);

        // Display the calculated counts
        System.out.println("Number of vowels: " + counts[0]);
        System.out.println("Number of consonants: " + counts[1]);

        // Close the Scanner object
        sc.close();
    }
}

