
package JavaThisStaticFinal;

/*
 * Author: Shivangi Singh
 * Program: Product
 *
 * Explanation:
 * This program creates a Product class with productName, price,
 * and quantity as its attributes.
 * It uses a static variable discount shared among all products
 * and a static method updateDiscount() to modify the discount.
 * The this keyword is used in the constructor to initialize
 * product details.
 * The productID is declared as final so that it cannot be
 * modified after initialization.
 * The instanceof operator checks whether an object belongs
 * to the Product class before processing its details.
 * The calculateTotalPrice() method calculates the final price
 * after applying the shared discount.
 * The main() method creates a Product object and demonstrates
 * static, this, final, and instanceof features.
 */

import java.util.Scanner;

public class Product {

    // Declare a static variable shared by all products
    private static double discount = 10.0;

    // Declare instance variables to store product details
    private String productName;
    private double price;
    private int quantity;

    // Declare a final variable to store unique product ID
    private final int productID;

    // Create a constructor to initialize product details
    public Product(String productName, double price, int quantity, int productID) {

        // Use this keyword to initialize instance variables
        this.productName = productName;
        this.price = price;
        this.quantity = quantity;
        this.productID = productID;
    }

    // Define a static method to update discount percentage
    public static void updateDiscount(double newDiscount) {

        // Check whether the discount percentage is valid
        if (newDiscount >= 0 && newDiscount <= 100) {
            discount = newDiscount;
            System.out.println("Discount updated successfully.");
        } else {
            System.out.println("Invalid discount percentage.");
        }
    }

    // Define a method to calculate total price after discount
    public double calculateTotalPrice() {

        // Calculate total price before discount
        double total = price * quantity;

        // Subtract the discount amount from total price
        return total - (total * discount / 100);
    }

    // Define a method to display product details
    public void displayDetails() {
        System.out.println("Product ID: " + productID);
        System.out.println("Product Name: " + productName);
        System.out.println("Price: " + price);
        System.out.println("Quantity: " + quantity);
        System.out.println("Discount: " + discount + "%");
        System.out.println("Total Price: " + calculateTotalPrice());
    }

    // Define a static method to validate product object
    public static void checkProduct(Object obj) {

        // Check whether the object belongs to Product class
        if (obj instanceof Product) {

            // Typecast the object into Product
            Product product = (Product) obj;

            // Display product details
            product.displayDetails();
        } else {
            System.out.println("Object is not a Product.");
        }
    }

    public static void main(String[] args) {

        // Create a Scanner object to take input from the user
        Scanner sc = new Scanner(System.in);

        // Take product name as input
        System.out.println("Enter product name: ");
        String productName = sc.nextLine();

        // Take product price as input
        System.out.println("Enter product price: ");
        double price = sc.nextDouble();

        // Take product quantity as input
        System.out.println("Enter product quantity: ");
        int quantity = sc.nextInt();

        // Take product ID as input
        System.out.println("Enter product ID: ");
        int productID = sc.nextInt();

        // Create a Product object
        Product product = new Product(productName, price, quantity, productID);

        // Display product details before updating discount
        System.out.println("\nProduct Details:");
        checkProduct(product);

        // Take new discount percentage as input
        System.out.println("\nEnter new discount percentage: ");
        double newDiscount = sc.nextDouble();

        // Update the shared discount
        Product.updateDiscount(newDiscount);

        // Display updated product details
        System.out.println("\nUpdated Product Details:");
        checkProduct(product);

        // Close the Scanner object
        sc.close();
    }
}

