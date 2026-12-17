package JavaProgrammingElements.level2;

import java.util.Scanner;

public class QuotientAndRemainder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take two numbers as input
        System.out.print("Enter first number: ");
        int number1 = sc.nextInt();

        System.out.print("Enter second number: ");
        int number2 = sc.nextInt();

        // Check whether division is possible
        if (number2 != 0) {
            int quotient = number1 / number2;
            int remainder = number1 % number2;

            System.out.println("The Quotient is " + quotient +
                    " and Remainder is " + remainder +
                    " of two numbers " + number1 + " and " + number2);
        } else {
            System.out.println("Division by zero is not possible.");
        }

        sc.close();
    }
}