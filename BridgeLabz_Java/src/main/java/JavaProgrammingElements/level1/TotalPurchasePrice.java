package JavaProgrammingElements.level1;
/*
15. Write a program to accept the unit price of an item and the quantity purchased, then calculate the total purchase price.


Hint =>
1. Read the item's unit price and purchase quantity from the user.
2. Multiply the unit price by the quantity to calculate the total purchase price.
3. Display the total price along with the unit price and quantity, then close the Scanner resource.


* Author: Shivangi Singh
* Date: 16-12-2026
*/

import java.util.Scanner;

// Class containing the solution for the documented practice problem.
public class TotalPurchasePrice {
    // Entry point: starts execution of this program.
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read the unit price and quantity of the item
        System.out.print("Enter the unit price: ");
        double unitPrice = input.nextDouble();

        System.out.print("Enter the quantity: ");
        int quantity = input.nextInt();

        // Calculate the total purchase price
        double totalPurchasePrice = unitPrice * quantity;

        // Display the total purchase price
        System.out.println("The total purchase price is INR "
                + totalPurchasePrice + " if the quantity is " + quantity
                + " and unit price is INR " + unitPrice);

        // Release the input resource after all values have been processed.
        input.close();
    }
}