package JavaProgrammingElements.level2;

import java.util.Scanner;

public class ChocolateDistribution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take number of chocolates and children
        System.out.print("Enter number of chocolates: ");
        int numberOfChocolates = sc.nextInt();

        System.out.print("Enter number of children: ");
        int numberOfChildren = sc.nextInt();

        // Check whether distribution is possible
        if (numberOfChildren > 0) {
            // Calculate chocolates received by each child
            int chocolatesPerChild = numberOfChocolates / numberOfChildren;

            // Calculate remaining chocolates
            int remainingChocolates = numberOfChocolates % numberOfChildren;

            // Display the distribution
            System.out.println("The number of chocolates each child gets is " +
                    chocolatesPerChild +
                    " and the number of remaining chocolates are " +
                    remainingChocolates);
        } else {
            System.out.println("Number of children must be greater than zero.");
        }

        sc.close();
    }
}