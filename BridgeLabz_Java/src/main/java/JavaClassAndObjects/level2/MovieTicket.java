
package JavaClassObjects.level2;

/*
 * Author: Shivangi Singh
 * Date: December 17, 2026
 * Program: MovieTicket
 *
 * Explanation:
 * This program creates a MovieTicket class with movieName,
 * seatNumber, and price as its attributes.
 * It uses a constructor to initialize the movie name and
 * sets the initial seat number and price as not booked.
 * A bookTicket() method assigns a seat number and updates
 * the ticket price when a ticket is successfully booked.
 * A displayDetails() method displays the movie name, seat
 * number, and ticket price.
 * The main() method takes movie and booking details as input,
 * creates a MovieTicket object, books the ticket, and displays
 * the ticket details. Finally, it closes the Scanner object.
 */

import java.util.Scanner;

public class MovieTicket {

    // Declare private attributes to store movie ticket details
    private String movieName;
    private String seatNumber;
    private double price;

    // Create a constructor to initialize movie ticket attributes
    public MovieTicket(String movieName) {
        this.movieName = movieName;
        this.seatNumber = "Not Booked";
        this.price = 0.0;
    }

    // Define a method to book a movie ticket
    public void bookTicket(String seatNumber, double price) {

        // Check whether the seat number and ticket price are valid
        if (seatNumber == null || seatNumber.trim().isEmpty() || price <= 0) {
            System.out.println("Invalid seat number or ticket price.");
        } else if (!this.seatNumber.equals("Not Booked")) {

            // Prevent booking the same ticket again
            System.out.println("Ticket is already booked.");
        } else {

            // Assign the seat number and update the ticket price
            this.seatNumber = seatNumber;
            this.price = price;

            System.out.println("Ticket booked successfully.");
        }
    }

    // Define a method to display movie ticket details
    public void displayDetails() {
        System.out.println("Movie Ticket Details:");
        System.out.println("Movie Name: " + movieName);
        System.out.println("Seat Number: " + seatNumber);
        System.out.println("Ticket Price: " + price);
    }

    public static void main(String[] args) {

        // Create a Scanner object to take input from the user
        Scanner sc = new Scanner(System.in);

        // Ask the user to enter movie name
        System.out.println("Enter movie name: ");
        String movieName = sc.nextLine();

        // Create a MovieTicket object using the movie name
        MovieTicket ticket = new MovieTicket(movieName);

        // Ask the user to enter seat number
        System.out.println("Enter seat number: ");
        String seatNumber = sc.nextLine();

        // Ask the user to enter ticket price
        System.out.println("Enter ticket price: ");
        double price = sc.nextDouble();

        // Call the method to book the movie ticket
        ticket.bookTicket(seatNumber, price);

        // Call the method to display movie ticket details
        ticket.displayDetails();

        // Close the Scanner object
        sc.close();
    }
}
