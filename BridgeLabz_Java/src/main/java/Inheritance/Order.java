
package Inheritance;

/*
 * Author: Shivangi Singh
 * Program: Order
 *
 * Explanation:
 * This program demonstrates multilevel inheritance.
 * Order is the base class containing orderId and orderDate.
 * ShippedOrder extends Order and adds trackingNumber.
 * DeliveredOrder extends ShippedOrder and adds deliveryDate.
 * The getOrderStatus() method is overridden at different
 * levels to represent the current order status.
 * The main() method creates objects at each inheritance level
 * and demonstrates inherited attributes and methods.
 */

class Order {

    // Declare common order attributes
    protected int orderId;
    protected String orderDate;

    // Create a constructor to initialize order details
    public Order(int orderId, String orderDate) {
        this.orderId = orderId;
        this.orderDate = orderDate;
    }

    // Return order status
    public String getOrderStatus() {
        return "Order Placed";
    }

    // Display order information
    public void displayOrder() {
        System.out.println("Order ID: " + orderId);
        System.out.println("Order Date: " + orderDate);
        System.out.println("Order Status: " + getOrderStatus());
    }
}

class ShippedOrder extends Order {

    // Declare shipping-specific attribute
    protected String trackingNumber;

    // Create a constructor to initialize shipped order
    public ShippedOrder(int orderId, String orderDate, String trackingNumber) {
        super(orderId, orderDate);
        this.trackingNumber = trackingNumber;
    }

    // Override order status
    @Override
    public String getOrderStatus() {
        return "Shipped";
    }

    // Display shipping information
    @Override
    public void displayOrder() {
        super.displayOrder();
        System.out.println("Tracking Number: " + trackingNumber);
    }
}

public class DeliveredOrder extends ShippedOrder {

    // Declare delivery-specific attribute
    private String deliveryDate;

    // Create a constructor to initialize delivered order
    public DeliveredOrder(int orderId, String orderDate,
                          String trackingNumber, String deliveryDate) {
        super(orderId, orderDate, trackingNumber);
        this.deliveryDate = deliveryDate;
    }

    // Override order status
    @Override
    public String getOrderStatus() {
        return "Delivered";
    }

    // Display complete delivery information
    @Override
    public void displayOrder() {

        // Display inherited order and shipping details
        super.displayOrder();

        // Display delivery date
        System.out.println("Delivery Date: " + deliveryDate);
    }
}

class OrderManagement {

    public static void main(String[] args) {

        // Create an Order object
        Order order = new Order(101, "28-12-2026");

        // Create a ShippedOrder object
        ShippedOrder shippedOrder = new ShippedOrder(
                102, "27-12-2026", "TRK12345"
        );

        // Create a DeliveredOrder object
        DeliveredOrder deliveredOrder = new DeliveredOrder(
                103, "25-12-2026", "TRK67890", "27-12-2026"
        );

        // Display order details
        System.out.println("Order Details:");
        order.displayOrder();

        System.out.println("\nShipped Order Details:");
        shippedOrder.displayOrder();

        System.out.println("\nDelivered Order Details:");
        deliveredOrder.displayOrder();
    }
}

