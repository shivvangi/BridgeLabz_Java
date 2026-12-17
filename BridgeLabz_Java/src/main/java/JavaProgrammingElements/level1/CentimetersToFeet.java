package JavaProgrammingElements.level1;

import java.util.Scanner;

public class CentimetersToFeet {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read height in centimeters
        System.out.print("Enter your height in centimeters: ");
        double heightInCm = input.nextDouble();

        // Convert centimeters into total inches
        double totalInches = heightInCm / 2.54;

        // Calculate complete feet and remaining inches
        int feet = (int) (totalInches / 12);
        double inches = totalInches % 12;

        // Display the converted height
        System.out.println("Your height in cm is " + heightInCm
                + " while in feet is " + feet
                + " and remaining inches is " + inches);

        input.close();
    }
}