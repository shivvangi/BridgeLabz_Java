package JavaMethods.level2;

/*
 * Author: Shivangi Singh
 * Date: December 20, 2026
 * Program: FriendsMethods
 *
 * Explanation:
 * This program takes the ages and heights of Amar, Akbar, and Anthony as input from the user.
 * It stores the three ages in one array and the three heights in another array so that the values can be processed separately.
 * A method compares the age values to identify the youngest friend, while another method compares heights to identify the tallest friend.
 * The main() method displays the names corresponding to the youngest age and greatest height, then closes the Scanner object.

 */

import java.util.Scanner;

public class FriendsMethods {
    // Find and return the index of the youngest friend
    public static int findYoungest(int[] ages) {
        int index = 0;
        for (int i = 1; i < ages.length; i++) {
            if (ages[i] < ages[index]) index = i;
        }
        return index;
    }

    // Find and return the index of the tallest friend
    public static int findTallest(double[] heights) {
        int index = 0;
        for (int i = 1; i < heights.length; i++) {
            if (heights[i] > heights[index]) index = i;
        }
        return index;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] names = {"Amar", "Akbar", "Anthony"};
        int[] ages = new int[names.length];
        double[] heights = new double[names.length];

        // Take age and height input for all friends
        for (int i = 0; i < names.length; i++) {
            System.out.print("Enter age of " + names[i] + ": ");
            ages[i] = sc.nextInt();
            System.out.print("Enter height of " + names[i] + " in cm: ");
            heights[i] = sc.nextDouble();
        }

        // Find and display the youngest and tallest friends
        int youngest = findYoungest(ages);
        int tallest = findTallest(heights);
        System.out.println("Youngest: " + names[youngest] + ", age " + ages[youngest]);
        System.out.println("Tallest: " + names[tallest] + ", height " + heights[tallest] + " cm");
        sc.close();
    }
}
