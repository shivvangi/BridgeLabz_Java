package JavaProgrammingElements.level1;

public class CourseDiscount {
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