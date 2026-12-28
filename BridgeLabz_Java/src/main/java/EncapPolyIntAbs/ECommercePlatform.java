
package EncapPolyIntAbs;

/*
 * Author: Shivangi Singh
 * Program: ECommercePlatform
 *
 * Explanation:
 * This program demonstrates abstraction, encapsulation,
 * interfaces, and polymorphism in an e-commerce platform.
 * Product is an abstract class containing productId, name,
 * and price as private attributes.
 * Electronics, Clothing, and Groceries extend Product and
 * implement calculateDiscount() differently.
 * Taxable is an interface that defines calculateTax()
 * and getTaxDetails().
 * Each product category implements its own tax calculation.
 * The calculateFinalPrice() method calculates the final price
 * after adding tax and subtracting the discount.
 * The main() method demonstrates polymorphism using
 * an array of Product references.
 */

interface Taxable {

    // Declare methods to calculate and display tax details
    double calculateTax();
    String getTaxDetails();
}

abstract class Product {

    // Declare private product attributes
    private int productId;
    private String name;
    private double price;

    // Create a constructor to initialize product details
    public Product(int productId, String name, double price) {
        this.productId = productId;
        this.name = name;
        setPrice(price);
    }

    // Getter for product ID
    public int getProductId() {
        return productId;
    }

    // Getter for product name
    public String getName() {
        return name;
    }

    // Setter for product name
    public void setName(String name) {
        if (name != null && !name.trim().isEmpty()) {
            this.name = name;
        }
    }

    // Getter for product price
    public double getPrice() {
        return price;
    }

    // Setter with price validation
    public void setPrice(double price) {
        if (price >= 0) {
            this.price = price;
        }
    }

    // Declare abstract method to calculate discount
    public abstract double calculateDiscount();

    // Calculate final price after tax and discount
    public double calculateFinalPrice() {
        return getPrice() + ((Taxable) this).calculateTax()
                - calculateDiscount();
    }

    // Display product information
    public void displayDetails() {
        System.out.println("\nProduct ID: " + productId);
        System.out.println("Product Name: " + name);
        System.out.println("Original Price: " + price);
        System.out.println("Discount: " + calculateDiscount());
        System.out.println(((Taxable) this).getTaxDetails());
        System.out.println("Final Price: " + calculateFinalPrice());
    }
}

class Electronics extends Product implements Taxable {

    // Create a constructor for electronic products
    public Electronics(int productId, String name, double price) {
        super(productId, name, price);
    }

    // Calculate discount for electronics (10%)
    @Override
    public double calculateDiscount() {
        return getPrice() * 0.10;
    }

    // Calculate tax for electronics (18%)
    @Override
    public double calculateTax() {
        return getPrice() * 0.18;
    }

    // Return electronics tax details
    @Override
    public String getTaxDetails() {
        return "Electronics Tax: 18%";
    }
}

class Clothing extends Product implements Taxable {

    // Create a constructor for clothing products
    public Clothing(int productId, String name, double price) {
        super(productId, name, price);
    }

    // Calculate discount for clothing (20%)
    @Override
    public double calculateDiscount() {
        return getPrice() * 0.20;
    }

    // Calculate tax for clothing (5%)
    @Override
    public double calculateTax() {
        return getPrice() * 0.05;
    }

    // Return clothing tax details
    @Override
    public String getTaxDetails() {
        return "Clothing Tax: 5%";
    }
}

class Groceries extends Product implements Taxable {

    // Create a constructor for grocery products
    public Groceries(int productId, String name, double price) {
        super(productId, name, price);
    }

    // Calculate discount for groceries (5%)
    @Override
    public double calculateDiscount() {
        return getPrice() * 0.05;
    }

    // Calculate tax for groceries (0% for this example)
    @Override
    public double calculateTax() {
        return 0;
    }

    // Return grocery tax details
    @Override
    public String getTaxDetails() {
        return "Groceries Tax: 0% (sample assumption)";
    }
}

public class ECommercePlatform {

    public static void main(String[] args) {

        // Create an array of Product references
        Product[] products = new Product[3];

        // Create different product objects
        products[0] = new Electronics(101, "Laptop", 50000);
        products[1] = new Clothing(102, "Jacket", 3000);
        products[2] = new Groceries(103, "Rice", 1000);

        // Display final prices using polymorphism
        for (Product product : products) {
            product.displayDetails();
        }
    }
}

