package JavaProgrammingElements.level1;
/*
9. Write a program to accept a student's course fee and the university discount percentage, then calculate the discount amount and final fee payable.


Hint =>
1. Create a Scanner object and read the course fee and discount percentage.
2. Calculate the discount amount as fee * discountPercent / 100.
3. Subtract the discount amount from the original fee to calculate the final payable fee.
4. Display the discount amount and final fee, then close the Scanner resource.


* Author: Shivangi Singh
* Date: 16-12-2026
*/

import java.util.Scanner;

// Class containing the solution for the documented practice problem.
public class StudentFeeDiscount {
    // Entry point: starts execution of this program.
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read the course fee and discount percentage
        System.out.print("Enter the student fee: ");
        double fee = input.nextDouble();

        System.out.print("Enter the discount percentage: ");
        double discountPercent = input.nextDouble();

        // Calculate the discount amount
        double discount = (fee * discountPercent) / 100;

        // Calculate the final fee after applying the discount
        double discountedFee = fee - discount;

        // Display the discount and final payable fee
        System.out.println("The discount amount is INR " + discount
                + " and final discounted fee is INR " + discountedFee);

        // Release the input resource after all values have been processed.
        input.close();
    }
}