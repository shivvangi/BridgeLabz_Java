
package JavaClassObjects.level2;

/*
 * Author: Shivangi Singh
 * Date: December 17, 2026
 * Program: CartItem
 *
 * Explanation:
 * This program creates a CartItem class with itemName, price,
 * and quantity as its attributes. It uses a constructor to
 * initialize the shopping cart item details entered by the user.
 * An addItem() method increases the quantity of items in the cart.
 * A removeItem() method decreases the quantity of items available
 * in the cart after checking whether sufficient items exist.
 * A calculateTotalCost() method calculates the total cost by
 * multiplying the item price by the current quantity.
 * A displayDetails() method displays the item name, price,
 * quantity, and total cost.
 * The main() method displays a shopping cart menu using a
 * do-while loop and switch statement to perform different
 * cart operations. Finally, it closes the Scanner object.
 */

import java.util.Scanner;

public class CartItem {

    // Declare private attributes to store shopping cart item details
    private String itemName;
    private double price;
    private int quantity;

    // Create a constructor to initialize cart item attributes
    public CartItem(String itemName, double price, int quantity) {
        this.itemName = itemName;
        this.price = price;
        this.quantity = quantity;
    }

    // Define a method to add items to the shopping cart
    public void addItem(int quantity) {

        // Check whether the quantity to be added is valid
        if (quantity > 0) {

            // Increase the existing quantity
            this.quantity += quantity;

            System.out.println(quantity + " item(s) added to the cart.");
        } else {
            System.out.println("Invalid quantity.");
        }
    }

    // Define a method to remove items from the shopping cart
    public void removeItem(int quantity) {

        // Check whether the quantity to be removed is valid
        if (quantity <= 0) {
            System.out.println("Invalid quantity.");
        } else if (quantity > this.quantity) {

            // Prevent removing more items than available
            System.out.println("Cannot remove more items than available.");
        } else {

            // Decrease the existing quantity
            this.quantity -= quantity;

            System.out.println(quantity + " item(s) removed from the cart.");
        }
    }

    // Define a method to calculate the total cost of cart items
    public double calculateTotalCost() {
        return price * quantity;
    }

    // Define a method to display shopping cart details
    public void displayDetails() {
        System.out.println("Shopping Cart Details:");
        System.out.println("Item Name: " + itemName);
        System.out.println("Price per Item: " + price);
        System.out.println("Quantity: " + quantity);
        System.out.println("Total Cost: " + calculateTotalCost());
    }

    public static void main(String[] args) {

        // Create a Scanner object to take input from the user
        Scanner sc = new Scanner(System.in);

        // Ask the user to enter item name
        System.out.println("Enter item name: ");
        String itemName = sc.nextLine();

        // Ask the user to enter item price
        System.out.println("Enter item price: ");
        double price = sc.nextDouble();

        // Ask the user to enter initial quantity
        System.out.println("Enter initial quantity: ");
        int quantity = sc.nextInt();

        // Check whether the entered price and quantity are valid
        if (price < 0 || quantity < 0) {
            System.out.println("Invalid price or quantity.");
            sc.close();
            return;
        }

        // Create a CartItem object using the entered details
        CartItem cart = new CartItem(itemName, price, quantity);

        // Declare a variable to store the user's menu choice
        int choice;

        // Display the shopping cart menu until the user chooses to exit
        do {
            System.out.println("\n===== SHOPPING CART MENU =====");
            System.out.println("1. Add Item");
            System.out.println("2. Remove Item");
            System.out.println("3. Display Total Cost");
            System.out.println("4. Exit");

            // Ask the user to enter their choice
            System.out.println("Enter your choice: ");
            choice = sc.nextInt();

            // Perform the operation based on the user's choice
            switch (choice) {

                case 1:
                    // Take quantity and call addItem() method
                    System.out.println("Enter quantity to add: ");
                    int addQuantity = sc.nextInt();
                    cart.addItem(addQuantity);
                    break;

                case 2:
                    // Take quantity and call removeItem() method
                    System.out.println("Enter quantity to remove: ");
                    int removeQuantity = sc.nextInt();
                    cart.removeItem(removeQuantity);
                    break;

                case 3:
                    // Display cart details and total cost
                    cart.displayDetails();
                    break;

                case 4:
                    // Exit the shopping cart program
                    System.out.println("Thank you for shopping!");
                    break;

                default:
                    // Handle invalid menu choices
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 4);

        // Close the Scanner object
        sc.close();
    }
}
