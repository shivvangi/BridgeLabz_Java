
package JavaConstructors.level1;

/*
 * Author: Shivangi Singh
 * Date: December 19, 2026
 * Program: HotelBooking
 *
 * Explanation:
 * This program creates a HotelBooking class with guestName,
 * roomType, and nights as its attributes.
 * It implements a default constructor, a parameterized constructor,
 * and a copy constructor to initialize hotel booking details.
 * The default constructor initializes the booking with default
 * values. The parameterized constructor accepts details from
 * the user, whereas the copy constructor copies the details
 * of an existing booking.
 * A displayDetails() method displays the booking information.
 * The main() method creates booking objects using all three
 * constructors and displays their details. Finally, it closes
 * the Scanner object.
 */

import java.util.Scanner;

public class HotelBooking {

    // Declare private attributes to store hotel booking details
    private String guestName;
    private String roomType;
    private int nights;

    // Default constructor to initialize default booking details
    public HotelBooking() {
        guestName = "Unknown";
        roomType = "Standard";
        nights = 0;
    }

    // Parameterized constructor to initialize user-provided details
    public HotelBooking(String guestName, String roomType, int nights) {
        this.guestName = guestName;
        this.roomType = roomType;
        this.nights = nights;
    }

    // Copy constructor to copy details from another booking
    public HotelBooking(HotelBooking booking) {
        this.guestName = booking.guestName;
        this.roomType = booking.roomType;
        this.nights = booking.nights;
    }

    // Define a method to display hotel booking details
    public void displayDetails() {
        System.out.println("Guest Name: " + guestName);
        System.out.println("Room Type: " + roomType);
        System.out.println("Number of Nights: " + nights);
    }

    public static void main(String[] args) {

        // Create a Scanner object to take input from the user
        Scanner sc = new Scanner(System.in);

        // Create a HotelBooking object using the default constructor
        HotelBooking booking1 = new HotelBooking();

        System.out.println("Default Booking Details:");
        booking1.displayDetails();

        // Take guest name as input
        System.out.println("\nEnter guest name: ");
        String guestName = sc.nextLine();

        // Take room type as input
        System.out.println("Enter room type: ");
        String roomType = sc.nextLine();

        // Take number of nights as input
        System.out.println("Enter number of nights: ");
        int nights = sc.nextInt();

        // Create a HotelBooking object using parameterized constructor
        HotelBooking booking2 = new HotelBooking(guestName, roomType, nights);

        // Create another booking using the copy constructor
        HotelBooking booking3 = new HotelBooking(booking2);

        // Display parameterized booking details
        System.out.println("\nParameterized Booking Details:");
        booking2.displayDetails();

        // Display copied booking details
        System.out.println("\nCopied Booking Details:");
        booking3.displayDetails();

        // Close the Scanner object
        sc.close();
    }
}

