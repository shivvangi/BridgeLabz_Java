package JavaProgrammingElements.level1;

public class ProfitAndLoss {
    public static void main(String[] args) {

        // Store the cost price and selling price
        double costPrice = 129;
        double sellingPrice = 191;

        // Calculate profit by subtracting cost price from selling price
        double profit = sellingPrice - costPrice;

        // Calculate profit percentage based on the cost price
        double profitPercentage = (profit / costPrice) * 100;

        // Display profit details using a single print statement
        System.out.println("The Cost Price is INR " + costPrice
                + " and Selling Price is INR " + sellingPrice
                + "\nThe Profit is INR " + profit
                + " and the Profit Percentage is " + profitPercentage);
    }
}