package JavaProgrammingElements.level1;

import java.util.Scanner;

public class TotalPurchasePrice {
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

        input.close();
    }
}