package JavaProgrammingElements.level2;

import java.util.Scanner;

public class TravelComputation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take traveller's name and city details
        System.out.print("Enter traveller's name: ");
        String name = sc.nextLine();

        System.out.print("Enter starting city: ");
        String fromCity = sc.nextLine();

        System.out.print("Enter intermediate city: ");
        String viaCity = sc.nextLine();

        System.out.print("Enter destination city: ");
        String toCity = sc.nextLine();

        // Take distances in miles
        System.out.print("Enter distance from starting city to intermediate city: ");
        double fromToVia = sc.nextDouble();

        System.out.print("Enter distance from intermediate city to destination: ");
        double viaToFinalCity = sc.nextDouble();

        // Take travel time for the first journey
        System.out.print("Enter first journey hours: ");
        int hours1 = sc.nextInt();

        System.out.print("Enter first journey minutes: ");
        int minutes1 = sc.nextInt();

        // Take travel time for the second journey
        System.out.print("Enter second journey hours: ");
        int hours2 = sc.nextInt();

        System.out.print("Enter second journey minutes: ");
        int minutes2 = sc.nextInt();

        // Calculate total distance
        double totalDistance = fromToVia + viaToFinalCity;

        // Convert both journey times into minutes
        int timeFromToVia = hours1 * 60 + minutes1;
        int timeViaToFinalCity = hours2 * 60 + minutes2;

        // Calculate total travel time
        int totalTime = timeFromToVia + timeViaToFinalCity;

        // Display complete travel details
        System.out.println("The Total Distance travelled by " + name +
                " from " + fromCity + " to " + toCity +
                " via " + viaCity + " is " + totalDistance +
                " miles and the Total Time taken is " +
                totalTime + " minutes");

        sc.close();
    }
}