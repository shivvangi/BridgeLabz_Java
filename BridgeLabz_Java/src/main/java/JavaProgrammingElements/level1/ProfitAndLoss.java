package JavaProgrammingElements.level1;
/*
4. Write a program to calculate the profit and profit percentage when the cost price is INR 129 and the selling price is INR 191.


Hint =>
1. Store the cost price and selling price.
2. Subtract the cost price from the selling price to calculate profit.
3. Divide the profit by the cost price and multiply by 100 to calculate the profit percentage.
4. Display the cost price, selling price, profit, and profit percentage in one print statement.


* Author: Shivangi Singh
* Date: 16-12-2026
*/

// Class containing the solution for the documented practice problem.
public class ProfitAndLoss {
    // Entry point: starts execution of this program.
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