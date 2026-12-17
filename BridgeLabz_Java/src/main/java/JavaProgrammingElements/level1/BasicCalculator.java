package JavaProgrammingElements.level1;

import java.util.Scanner;

public class BasicCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read two floating-point numbers from the user
        System.out.print("Enter the first number: ");
        double number1 = input.nextDouble();

        System.out.print("Enter the second number: ");
        double number2 = input.nextDouble();

        // Perform the four basic arithmetic operations
        double addition = number1 + number2;
        double subtraction = number1 - number2;
        double multiplication = number1 * number2;

        // Check for zero to avoid division by zero
        double division = number1 / number2;

        // Display all operation results
        System.out.println("The addition, subtraction, multiplication and division values of "
                + number1 + " and " + number2 + " are "
                + addition + ", " + subtraction + ", "
                + multiplication + " and " + division);

        input.close();
    }
}