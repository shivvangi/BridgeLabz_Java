package JavaMethods.level3;

/*
 * Author: Shivangi Singh
 * Date: December 20, 2026
 * Program: FootballTeamHeights
 *
 * Explanation:
 * This program creates an integer array to store the randomly generated heights of 11 football players.
 * Each height is generated in the range from 150 cm to 250 cm and stored in the heights array.
 * Separate methods calculate the sum of all heights, the mean height, the shortest height, and the tallest height.
 * The main() method calls these methods and displays the team's mean, shortest, and tallest heights.

 */

public class FootballTeamHeights {
    // Find the sum of all player heights
    public static int findSum(int[] heights) {
        int sum = 0;
        for (int i = 0; i < heights.length; i++) sum += heights[i];
        return sum;
    }

    // Find the mean height
    public static double findMean(int[] heights) {
        return (double) findSum(heights) / heights.length;
    }

    // Find the shortest height
    public static int findShortest(int[] heights) {
        int shortest = heights[0];
        for (int i = 1; i < heights.length; i++) shortest = Math.min(shortest, heights[i]);
        return shortest;
    }

    // Find the tallest height
    public static int findTallest(int[] heights) {
        int tallest = heights[0];
        for (int i = 1; i < heights.length; i++) tallest = Math.max(tallest, heights[i]);
        return tallest;
    }

    public static void main(String[] args) {
        // Generate random heights for 11 players
        int[] heights = new int[11];
        for (int i = 0; i < heights.length; i++) {
            heights[i] = (int) (Math.random() * 101) + 150;
        }

        // Display heights and team statistics
        System.out.print("Player heights: ");
        for (int i = 0; i < heights.length; i++) System.out.print(heights[i] + " ");
        System.out.println("\nSum: " + findSum(heights));
        System.out.println("Mean: " + findMean(heights));
        System.out.println("Shortest: " + findShortest(heights));
        System.out.println("Tallest: " + findTallest(heights));
    }
}