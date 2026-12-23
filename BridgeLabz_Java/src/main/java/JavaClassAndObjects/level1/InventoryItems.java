
package JavaClassObjects.level1;

/*
 * Author: Shivangi Singh
 * Date: December 16, 2026
 * Program: Item
 *
 * Explanation:
 * This program creates an Item class with itemCode, itemName, and
 * price as its attributes. It uses a constructor to initialize
 * the item details entered by the user.
 * A calculateTotalCost() method calculates the total cost by
 * multiplying the item price by the given quantity.
 * A displayDetails() method displays the item code, item name,
 * and price. The main() method takes item details and quantity
 * as input, creates an Item object, and displays the item details
 * along with the total cost. Finally, it closes the Scanner object.
 */

import java.util.Scanner;

public class InventoryItem {

    // Declare private attributes to store item details
    private int itemCode;
    private String itemName;
    private double price;

    // Create a constructor to initialize item attributes
    public Item(int itemCode, String itemName, double price) {
        this.itemCode = itemCode;
        this.itemName = itemName;
        this.price = price;
    }

    // Define a method to calculate total cost for the given quantity
    public double calculateTotalCost(int quantity) {
        return price * quantity;
    }

    // Define a method to display item details
    public void displayDetails() {
        System.out.println("Item Details:");
        System.out.println("Item Code: " + itemCode);
        System.out.println("Item Name: " + itemName);
        System.out.println("Price: " + price);
    }

    public static void main(String[] args) {

        // Create a Scanner object to take input from the user
        Scanner sc = new Scanner(System.in);

        // Ask the user to enter item code
        System.out.println("Enter item code: ");
        int itemCode = sc.nextInt();
        sc.nextLine();

        // Ask the user to enter item name
        System.out.println("Enter item name: ");
        String itemName = sc.nextLine();

        // Ask the user to enter item price
        System.out.println("Enter item price: ");
        double price = sc.nextDouble();

        // Ask the user to enter quantity
        System.out.println("Enter quantity: ");
        int quantity = sc.nextInt();

        // Create an Item object using the entered details
        Item item = new Item(itemCode, itemName, price);

        // Call the method to display item details
        item.displayDetails();

        // Calculate and display the total cost
        System.out.println("Quantity: " + quantity);
        System.out.println("Total Cost: " + item.calculateTotalCost(quantity));

        // Close the Scanner object
        sc.close();
    }
}
