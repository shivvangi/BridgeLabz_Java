package JavaControlFlows.level1;

import java.util.Scanner;

public class FactoralUsingFor {
    public static void main(String[] args) {
        // Create Scanner object to accept user input
        Scanner sc = new Scanner(System.in);

        // Ask the user to enter a number
        System.out.println("Enter the number: ");
        int n = sc.nextInt();

        // Initialize product to 1 for factorial calculation
        int prod = 1;

        // Continue multiplying till i is equal to the number
        for (int i = 1; i <= n; i++) {
            // Multiply the current number with the product
            prod *= i;
        }
        // Display the calculated factorial
        System.out.println("Factoral: " + prod);
        // Close the Scanner stream
        sc.close();
    }
}