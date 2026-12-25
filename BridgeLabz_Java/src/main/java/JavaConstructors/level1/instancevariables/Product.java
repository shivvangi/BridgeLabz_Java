
package JavaConstructors.level1.instancevariables;

/*
 * Author: Shivangi Singh
 * Date: December 19, 2026
 * Program: Product
 *
 * Explanation:
 * This program creates a Product class with productName and price
 * as instance variables and totalProducts as a class variable.
 * Instance variables store individual product details, whereas
 * the static class variable totalProducts is shared among all
 * Product objects.
 * The constructor initializes product details and increments
 * totalProducts whenever a new Product object is created.
 * An instance method displayProductDetails() displays the details
 * of an individual product.
 * A static method displayTotalProducts() displays the total
 * number of products created.
 * The main() method creates multiple Product objects and calls
 * both instance and class methods to display the information.
 * Finally, it closes the Scanner object.
 */

import java.util.Scanner;

public class Product {

    // Declare instance variables to store individual product details
    private String productName;
    private double price;

    // Declare a static class variable shared by all Product objects
    private static int totalProducts = 0;

    // Create a constructor to initialize product details
    public Product(String productName, double price) {
        this.productName = productName;
        this.price = price;

        // Increment totalProducts whenever a new object is created
        totalProducts++;
    }

    // Define an instance method to display individual product details
    public void displayProductDetails() {
        System.out.println("Product Name: " + productName);
        System.out.println("Product Price: " + price);
    }

    // Define a static method to display total number of products
    public static void displayTotalProducts() {
        System.out.println("Total Products Created: " + totalProducts);
    }

    public static void main(String[] args) {

        // Create a Scanner object to take input from the user
        Scanner sc = new Scanner(System.in);

        // Ask the user to enter the first product name
        System.out.println("Enter first product name: ");
        String productName1 = sc.nextLine();

        // Ask the user to enter the first product price
        System.out.println("Enter first product price: ");
        double price1 = sc.nextDouble();
        sc.nextLine();

        // Create the first Product object
        Product product1 = new Product(productName1, price1);

        // Ask the user to enter the second product name
        System.out.println("Enter second product name: ");
        String productName2 = sc.nextLine();

        // Ask the user to enter the second product price
        System.out.println("Enter second product price: ");
        double price2 = sc.nextDouble();

        // Create the second Product object
        Product product2 = new Product(productName2, price2);

        // Display the details of the first product
        System.out.println("\nFirst Product Details:");
        product1.displayProductDetails();

        // Display the details of the second product
        System.out.println("\nSecond Product Details:");
        product2.displayProductDetails();

        // Call the static method using the class name
        System.out.println("\nProduct Inventory:");
        Product.displayTotalProducts();

        // Close the Scanner object
        sc.close();
    }
}

