
package ObjectOrientedDesignPrinciples.JavaObjectModeling;

/*
 * Author: Shivangi Singh
 * Program: ECommercePlatform
 *
 * Explanation:
 * This program demonstrates object relationships in an
 * e-commerce platform involving Customer, Order, and Product.
 * The Customer class stores customer details and maintains
 * a list of orders placed by the customer.
 * The Product class stores product details such as name and price.
 * The Order class maintains a list of Product objects and
 * calculates the total order amount.
 * The placeOrder() method in Customer creates an order and
 * associates it with the customer.
 * The addProduct() method adds products to an order.
 * The displayOrder() method displays order details and
 * the products included in the order.
 * The main() method creates customers and products, places
 * orders, and demonstrates communication between objects.
 */

import java.util.ArrayList;

class Product {

    // Declare product details
    private String productName;
    private double price;

    // Create a constructor to initialize product
    public Product(String productName, double price) {
        this.productName = productName;
        this.price = price;
    }

    // Return product price
    public double getPrice() {
        return price;
    }

    // Display product details
    public void displayProduct() {
        System.out.println("Product: " + productName);
        System.out.println("Price: " + price);
    }
}

class Order {

    // Declare unique order ID
    private int orderID;

    // Store products included in the order
    private ArrayList<Product> products;

    // Create a constructor to initialize order
    public Order(int orderID) {
        this.orderID = orderID;
        products = new ArrayList<>();
    }

    // Add an existing product to the order
    public void addProduct(Product product) {
        products.add(product);
        System.out.println("Product added to Order " + orderID);
    }

    // Calculate total order amount
    public double calculateTotal() {

        // Initialize total amount
        double total = 0;

        // Add the price of every product
        for (Product product : products) {
            total += product.getPrice();
        }

        return total;
    }

    // Display order details
    public void displayOrder() {
        System.out.println("\nOrder ID: " + orderID);
        System.out.println("Products:");

        // Display all products in the order
        for (Product product : products) {
            product.displayProduct();
            System.out.println();
        }

        // Display total order amount
        System.out.println("Total Order Amount: " + calculateTotal());
    }
}

class Customer {

    // Declare customer name
    private String name;

    // Store orders placed by the customer
    private ArrayList<Order> orders;

    // Create a constructor to initialize customer
    public Customer(String name) {
        this.name = name;
        orders = new ArrayList<>();
    }

    // Place a new order for the customer
    public Order placeOrder(int orderID) {

        // Create a new Order object
        Order order = new Order(orderID);

        // Associate the order with the customer
        orders.add(order);

        System.out.println(name + " placed Order " + orderID);

        return order;
    }

    // Display all orders placed by the customer
    public void displayOrders() {
        System.out.println("\nOrders placed by " + name + ":");

        // Display every order
        for (Order order : orders) {
            order.displayOrder();
        }
    }
}

public class ECommercePlatform {

    public static void main(String[] args) {

        // Create Product objects
        Product product1 = new Product("Laptop", 55000);
        Product product2 = new Product("Mouse", 800);
        Product product3 = new Product("Keyboard", 1500);

        // Create Customer objects
        Customer customer1 = new Customer("Shivangi");
        Customer customer2 = new Customer("Rahul");

        // Customer places the first order
        Order order1 = customer1.placeOrder(101);

        // Add multiple products to the first order
        order1.addProduct(product1);
        order1.addProduct(product2);

        // Customer places the second order
        Order order2 = customer2.placeOrder(102);

        // Add products to the second order
        order2.addProduct(product2);
        order2.addProduct(product3);

        // Display orders placed by customers
        customer1.displayOrders();
        customer2.displayOrders();
    }
}

