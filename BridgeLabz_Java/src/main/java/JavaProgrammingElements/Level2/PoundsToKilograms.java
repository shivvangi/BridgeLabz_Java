package JavaProgrammingElements.level2;

import java.util.Scanner;

public class PoundsToKilograms {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take weight in pounds
        System.out.print("Enter weight in pounds: ");
        double weight = sc.nextDouble();

        // Convert pounds to kilograms using the PDF's stated factor
        double weightInKg = weight * 2.2;

        // Display weight in both units
        System.out.println("The weight of the person in pound is " +
                weight + " and in kg is " + weightInKg);

        sc.close();
    }
}