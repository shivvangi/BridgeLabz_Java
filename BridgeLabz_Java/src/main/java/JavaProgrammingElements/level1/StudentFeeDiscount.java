package JavaProgrammingElements.level1;

import java.util.Scanner;

public class StudentFeeDiscount {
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

        input.close();
    }
}