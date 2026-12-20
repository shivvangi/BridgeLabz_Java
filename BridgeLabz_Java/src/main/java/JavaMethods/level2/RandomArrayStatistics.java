package JavaMethods.level2;

/*
 * Author: Shivangi Singh
 * Date: December 20, 2026
 * Program: RandomArrayStatistics
 *
 * Explanation:
 * This program generates an array containing five random four-digit integer values using the Math.random() method.
 * A method receives the required array size and fills each position with a randomly generated value in the four-digit range.
 * Another method traverses the array to calculate the average and uses Math.min() and Math.max() to identify the minimum and maximum values.
 * The main() method displays the generated numbers along with their average, minimum, and maximum values.

 */

public class RandomArrayStatistics {
    // Generate an array of four-digit random numbers
    public static int[] generate4DigitRandomArray(int size) {
        int[] numbers = new int[size];
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = (int) (Math.random() * 9000) + 1000;
        }
        return numbers;
    }

    // Find and return the average, minimum, and maximum
    public static double[] findAverageMinMax(int[] numbers) {
        double sum = 0;
        int min = numbers[0];
        int max = numbers[0];

        for (int i = 0; i < numbers.length; i++) {
            sum += numbers[i];
            min = Math.min(min, numbers[i]);
            max = Math.max(max, numbers[i]);
        }
        return new double[]{sum / numbers.length, min, max};
    }

    public static void main(String[] args) {
        // Generate five four-digit random numbers
        int[] numbers = generate4DigitRandomArray(5);

        // Display the generated numbers
        System.out.print("Random numbers: ");
        for (int i = 0; i < numbers.length; i++) System.out.print(numbers[i] + " ");

        // Calculate and display average, minimum, and maximum
        double[] result = findAverageMinMax(numbers);
        System.out.println("\nAverage: " + result[0]);
        System.out.println("Minimum: " + (int) result[1]);
        System.out.println("Maximum: " + (int) result[2]);
    }
}