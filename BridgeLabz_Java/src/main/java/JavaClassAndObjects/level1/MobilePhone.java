
package JavaClassObjects.level1;

/*
 * Author: Shivangi Singh
 * Date: December 16, 2026
 * Program: MobilePhone
 *
 * Explanation:
 * This program creates a MobilePhone class with brand, model, and
 * price as its attributes. It uses a constructor to initialize
 * the mobile phone details entered by the user.
 * A displayDetails() method is defined to display the brand,
 * model, and price of the mobile phone.
 * The main() method takes the phone details as input, creates a
 * MobilePhone object, and calls the displayDetails() method to
 * display the information. Finally, it closes the Scanner object.
 */

import java.util.Scanner;

public class MobilePhone {

    // Declare private attributes to store mobile phone details
    private String brand;
    private String model;
    private double price;

    // Create a constructor to initialize mobile phone attributes
    public MobilePhone(String brand, String model, double price) {
        this.brand = brand;
        this.model = model;
        this.price = price;
    }

    // Define a method to display mobile phone details
    public void displayDetails() {
        System.out.println("Mobile Phone Details:");
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Price: " + price);
    }

    public static void main(String[] args) {

        // Create a Scanner object to take input from the user
        Scanner sc = new Scanner(System.in);

        // Ask the user to enter the phone brand
        System.out.println("Enter phone brand: ");
        String brand = sc.nextLine();

        // Ask the user to enter the phone model
        System.out.println("Enter phone model: ");
        String model = sc.nextLine();

        // Ask the user to enter the phone price
        System.out.println("Enter phone price: ");
        double price = sc.nextDouble();

        // Create a MobilePhone object using the entered details
        MobilePhone phone = new MobilePhone(brand, model, price);

        // Call the method to display mobile phone details
        phone.displayDetails();

        // Close the Scanner object
        sc.close();
    }
}
