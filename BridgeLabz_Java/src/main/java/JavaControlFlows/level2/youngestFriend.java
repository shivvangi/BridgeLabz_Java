
package JavaControlFlows.level2;

/*
 * Author: Shivangi Singh
 * Date: December 18, 2026
 * Program: youngestFriend
 *
 * Explanation:
 * This program accepts the ages and heights of Amar, Akbar,
 * and Anthony. It compares their ages to identify the youngest
 * friend and their heights to identify the tallest friend.
 */

import java.util.Scanner;

public class youngestFriend {
    public static void main(String[] args) {

        // Create Scanner object to accept user input
        Scanner sc = new Scanner(System.in);

        // Read Amar's age and height
        System.out.println("Enter the age of Amar: ");
        int age1 = sc.nextInt();
        System.out.println("Enter the height of Amar: ");
        int h1 = sc.nextInt();

        // Read Akbar's age and height
        System.out.println("Enter the age of Akbar: ");
        int age2 = sc.nextInt();
        System.out.println("Enter the height of Akbar: ");
        int h2 = sc.nextInt();

        // Read Anthony's age and height
        System.out.println("Enter the age of Anthony: ");
        int age3 = sc.nextInt();
        System.out.println("Enter the height of Anthony: ");
        int h3 = sc.nextInt();

        // Compare ages to identify the youngest friend
        if (age1 < age2 && age1 < age3) {
            System.out.println("Youngest friend is Amar");
        } else if (age2 < age1 && age2 < age3) {
            System.out.println("Youngest friend is Akbar");
        } else if (age3 < age2 && age3 < age1) {
            System.out.println("Youngest friend is Anthony");
        }

        // Compare heights to identify the tallest friend
        if (h1 > h2 && h1 > h3) {
            System.out.println("The tallest friend is Amar");
        } else if (h2 > h1 && h2 > h3) {
            System.out.println("The tallest friend is Akbar");
        } else if (h3 > h2 && h3 > h1) {
            System.out.println("The tallest friend is Anthony");
        }
        // Close the Scanner stream
        sc.close();
    }
}
