
package EncapPolyIntAbs;

/*
 * Author: Shivangi Singh
 * Program: OnlineFoodDeliverySystem
 *
 * Explanation:
 * This program demonstrates abstraction, encapsulation,
 * interfaces, and polymorphism in an online food delivery system.
 * FoodItem is an abstract class containing itemName, price,
 * and quantity as private attributes.
 * It declares an abstract calculateTotalPrice() method and
 * provides a concrete getItemDetails() method.
 * VegItem and NonVegItem extend FoodItem and calculate
 * their total prices using different additional charges.
 * Discountable is an interface that defines applyDiscount()
 * and getDiscountDetails().
 * Both subclasses implement the Discountable interface.
 * The main() method processes different food items using
 * an array of FoodItem references.
 */

interface Discountable {

    // Declare discount-related methods
    double applyDiscount();
    String getDiscountDetails();
}

abstract class FoodItem implements Discountable {

    // Declare private food item attributes
    private String itemName;
    private double price;
    private int quantity;

    // Create a constructor to initialize food item details
    public FoodItem(String itemName, double price, int quantity) {
        this.itemName = itemName;
        setPrice(price);
        setQuantity(quantity);
    }

    // Getter for item name
    public String getItemName() {
        return itemName;
    }

    // Getter for price
    public double getPrice() {
        return price;
    }

    // Setter with price validation
    public void setPrice(double price) {
        if (price >= 0) {
            this.price = price;
        }
    }

    // Getter for quantity
    public int getQuantity() {
        return quantity;
    }

    // Setter with quantity validation
    public void setQuantity(int quantity) {
        if (quantity > 0) {
            this.quantity = quantity;
        }
    }

    // Declare abstract method to calculate total price
    public abstract double calculateTotalPrice();

    // Display food item details
    public void getItemDetails() {
        System.out.println("\nFood Item: " + itemName);
        System.out.println("Price: " + price);
        System.out.println("Quantity: " + quantity);
        System.out.println("Total Before Discount: " + calculateTotalPrice());
        System.out.println("Discount: " + applyDiscount());
        System.out.println("Discount Details: " + getDiscountDetails());
        System.out.println("Final Price: "
                + (calculateTotalPrice() - applyDiscount()));
    }
}

class VegItem extends FoodItem {

    // Create a constructor for vegetarian items
    public VegItem(String name, double price, int quantity) {
        super(name, price, quantity);
    }

    // Calculate total price for vegetarian food
    @Override
    public double calculateTotalPrice() {
        return getPrice() * getQuantity();
    }

    // Calculate vegetarian food discount (10%)
    @Override
    public double applyDiscount() {
        return calculateTotalPrice() * 0.10;
    }

    // Return vegetarian discount details
    @Override
    public String getDiscountDetails() {
        return "10% discount on vegetarian food";
    }
}

class NonVegItem extends FoodItem {

    // Declare additional charge for non-vegetarian food
    private double additionalCharge = 30;

    // Create a constructor for non-vegetarian items
    public NonVegItem(String name, double price, int quantity) {
        super(name, price, quantity);
    }

    // Calculate total price including additional charge per item
    @Override
    public double calculateTotalPrice() {
        return (getPrice() + additionalCharge) * getQuantity();
    }

    // Calculate non-vegetarian food discount (5%)
    @Override
    public double applyDiscount() {
        return calculateTotalPrice() * 0.05;
    }

    // Return non-vegetarian discount details
    @Override
    public String getDiscountDetails() {
        return "5% discount on non-vegetarian food";
    }
}

public class OnlineFoodDeliverySystem {

    public static void main(String[] args) {

        // Create an array of FoodItem references
        FoodItem[] order = new FoodItem[2];

        // Create vegetarian and non-vegetarian food objects
        order[0] = new VegItem("Paneer Pizza", 250, 2);
        order[1] = new NonVegItem("Chicken Burger", 200, 2);

        // Process all food items using polymorphism
        for (FoodItem item : order) {
            item.getItemDetails();
        }
    }
}
