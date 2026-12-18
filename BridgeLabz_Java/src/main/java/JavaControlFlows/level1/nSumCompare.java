package JavaControlFlows.level1;

import java.util.Scanner;

public class nSumCompare {
    public static void main(String[] args) {
        // Create Scanner object to accept user input
        Scanner sc = new Scanner(System.in);

        // Ask the user to enter a number
        System.out.println("Enter the number: ");
        int n = sc.nextInt();

        // Calculate the sum using the mathematical formula
        int sum1 = (n * (n + 1)) / 2;

        // Initialize sum2 to calculate the sum using a loop
        int sum2 = 0;

        // Add numbers from n down to 0 using a for loop
        for (int i = 1; i <= n; i++) {
            sum2 += i;
        }
        // Compare the results obtained using both methods
        if (sum1 == sum2) {
            System.out.println("Both the results are same: " + sum1);
        } else {
            System.out.println("Both the results are different. ");
        }
        // Close the Scanner stream
        sc.close();
    }
}
