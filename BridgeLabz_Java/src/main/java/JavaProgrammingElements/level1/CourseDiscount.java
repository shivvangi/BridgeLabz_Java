package JavaProgrammingElements.level1;
/*
6. Write a program to calculate the discount amount and final course fee when the university fee is INR 125000 and the discount is 10%.


Hint =>
1. Store the course fee as 125000 and the discount percentage as 10.
2. Calculate the discount amount by multiplying the fee by the discount percentage and dividing by 100.
3. Subtract the discount amount from the original fee to get the final fee.
4. Display the discount amount and final discounted fee.


* Author: Shivangi Singh
* Date: 16-12-2026
*/

// Class containing the solution for the documented practice problem.
public class CourseDiscount {
    // Entry point: starts execution of this program.
    public static void main(String[] args) {

        // Store the original course fee and discount percentage
        double fee = 125000;
        double discountPercent = 10;

        // Calculate the discount amount
        double discount = (fee * discountPercent) / 100;

        // Calculate the final fee after applying the discount
        double discountedFee = fee - discount;

        // Display the discount and final payable fee
        System.out.println("The discount amount is INR " + discount
                + " and final discounted fee is INR " + discountedFee);
    }
}