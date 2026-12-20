package JavaStrings.level2;

/*
 * Author: Shivangi Singh
 * Date: December 20, 2026
 * Program: ShortestLongestWords
 *
 * Explanation:
 * This program accepts a complete sentence and identifies the shortest and longest words in it.
 * The findLength() method calculates the length of a string without using length(), by reading characters with charAt() until an exception is reached.
 * The splitWords() method counts the words and extracts them into a String array using character-by-character processing.
 * The createWordLengthArray() method stores every word and its length in a two-dimensional String array, converting each numeric length with String.valueOf().
 * The findShortestLongest() method compares the lengths after converting them back to integers and returns the indexes of the shortest and longest words.
 * The main() method displays the two words and their lengths, handles an empty sentence, and closes the Scanner object.
 */

import java.util.Scanner;

public class ShortestLongestWords {

    // Find the length of a string without using length()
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
        int n = findLength(text);
        int count = 0;
        boolean inside = false;

        // Count the number of words
        for (int i = 0; i < n; i++) {
            if (text.charAt(i) != ' ' && !inside) {
                count++;
                inside = true;
            } else if (text.charAt(i) == ' ') inside = false;
        }

        // Create the array and extract each word
        String[] words = new String[count];
        int k = 0, start = -1;
        for (int i = 0; i <= n; i++) {
            if (i < n && text.charAt(i) != ' ') {
                if (start == -1) start = i;
            } else if (start != -1) {
                StringBuilder word = new StringBuilder();
                for (int j = start; j < i; j++) word.append(text.charAt(j));
                words[k++] = word.toString();
                start = -1;
            }
        }
        return words;
    }

    // Store every word and its length in a two-dimensional array
    public static String[][] createWordLengthArray(String[] words) {
        String[][] result = new String[words.length][2];
        for (int i = 0; i < words.length; i++) {
            result[i][0] = words[i];
            result[i][1] = String.valueOf(findLength(words[i]));
        }
        return result;
    }

    // Return the indexes of the shortest and longest words
    public static int[] findShortestLongest(String[][] wordData) {
        int shortest = 0;
        int longest = 0;

        // Compare the stored lengths of all words
        for (int i = 1; i < wordData.length; i++) {
            int currentLength = Integer.parseInt(wordData[i][1]);
            int shortestLength = Integer.parseInt(wordData[shortest][1]);
            int longestLength = Integer.parseInt(wordData[longest][1]);

            if (currentLength < shortestLength) shortest = i;
            if (currentLength > longestLength) longest = i;
        }
        return new int[]{shortest, longest};
    }

    public static void main(String[] args) {

        // Create a Scanner object to take a complete sentence
        Scanner sc = new Scanner(System.in);

        // Accept the sentence from the user
        System.out.print("Enter a sentence: ");
        String text = sc.nextLine().trim();

        // Split the sentence into words and store their lengths
        String[] words = splitWords(text);
        String[][] wordData = createWordLengthArray(words);

        // Check whether the sentence contains at least one word
        if (words.length == 0) {
            System.out.println("No words were entered.");
        } else {
            // Find the indexes of the shortest and longest words
            int[] indexes = findShortestLongest(wordData);

            // Display the shortest and longest words with their lengths
            System.out.println("Shortest word: " + wordData[indexes[0]][0]);
            System.out.println("Shortest length: " + wordData[indexes[0]][1]);
            System.out.println("Longest word: " + wordData[indexes[1]][0]);
            System.out.println("Longest length: " + wordData[indexes[1]][1]);
        }

        // Close the Scanner object
        sc.close();
    }
}
