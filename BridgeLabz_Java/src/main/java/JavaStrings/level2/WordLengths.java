package JavaStrings.level2;

/*
 * Author: Shivangi Singh
 * Date: December 20, 2026
 * Program: WordLengths
 *
 * Explanation:
 * This program accepts a complete sentence from the user and splits it into words without using the built-in split() method.
 * The findLength() method calculates a string's length by repeatedly accessing characters with charAt() until StringIndexOutOfBoundsException occurs.
 * The splitWords() method counts the words, creates an array of the required size, and extracts each word by identifying spaces with charAt().
 * The createWordLengthArray() method creates a two-dimensional String array with two columns: the word and its length converted into a String using String.valueOf().
 * The main() method calls these methods in sequence and displays the word and length columns in a table.
 * During display, it converts the stored length from String back to int using Integer.parseInt(), and finally closes the Scanner object.
 */

import java.util.Scanner;

public class WordLengths {

    // Find string length without using length()
    public static int findLength(String text) {
        int count = 0;
        while (true) {
            try {
                text.charAt(count);
                count++;
            } catch (StringIndexOutOfBoundsException e) {
                break;
            }
        }
        return count;
    }

    // Split a sentence into words using charAt()
    public static String[] splitWords(String text) {
        int textLength = findLength(text);
        int wordCount = 0;
        boolean insideWord = false;

        // Count the words in the sentence
        for (int i = 0; i < textLength; i++) {
            if (text.charAt(i) != ' ' && !insideWord) {
                wordCount++;
                insideWord = true;
            } else if (text.charAt(i) == ' ') {
                insideWord = false;
            }
        }

        // Create an array to store the words
        String[] words = new String[wordCount];
        int index = 0;
        int start = -1;

        // Extract and store every word
        for (int i = 0; i <= textLength; i++) {
            if (i < textLength && text.charAt(i) != ' ') {
                if (start == -1) start = i;
            } else if (start != -1) {
                StringBuilder word = new StringBuilder();
                for (int j = start; j < i; j++) word.append(text.charAt(j));
                words[index++] = word.toString();
                start = -1;
            }
        }
        return words;
    }

    // Create a two-dimensional array containing each word and its length
    public static String[][] createWordLengthArray(String[] words) {
        String[][] result = new String[words.length][2];

        // Store the word in column 0 and its length in column 1
        for (int i = 0; i < words.length; i++) {
            result[i][0] = words[i];
            result[i][1] = String.valueOf(findLength(words[i]));
        }
        return result;
    }

    public static void main(String[] args) {

        // Create a Scanner object to accept a complete sentence
        Scanner sc = new Scanner(System.in);

        // Take the sentence as input
        System.out.print("Enter a sentence: ");
        String text = sc.nextLine().trim();

        // Split the sentence into words
        String[] words = splitWords(text);

        // Create the two-dimensional word and length array
        String[][] wordLengths = createWordLengthArray(words);

        // Display the result in a tabular format
        System.out.printf("%-20s %s%n", "Word", "Length");
        for (String[] row : wordLengths) {
            int length = Integer.parseInt(row[1]);
            System.out.printf("%-20s %d%n", row[0], length);
        }

        // Close the Scanner object
        sc.close();
    }
}
