package JavaMethods.level3;

/*
 * Author: Shivangi Singh
 * Date: December 20, 2026
 * Program: NumberCheckerDigitSums
 *
 * Explanation:
 * This program accepts an integer and uses static methods to count its digits and store them in an array.
 * It traverses the digit array to calculate the sum of the digits and uses Math.pow() to calculate the sum of their squares.
 * A separate method checks whether the number is a Harshad number by testing divisibility by the sum of its digits.
 * Another method builds a two-dimensional array in which the first column stores each digit and the second column stores its frequency.
 * The main() method displays the calculated values and digit frequencies.

 */

import java.util.Scanner;
import java.util.Arrays;

public class NumberCheckerDigitSums {
    // Count the digits in a number
    public static int countDigits(int number) {
        if (number == 0) return 1;
        int count = 0;
        while (number > 0) { count++; number /= 10; }
        return count;
    }

    // Store the digits in an array
    public static int[] getDigits(int number) {
        int[] digits = new int[countDigits(number)];
        for (int i = digits.length - 1; i >= 0; i--) {
            digits[i] = number % 10;
            number /= 10;
        }
        return digits;
    }

    // Find the sum of digits
    public static int sumDigits(int[] digits) {
        int sum = 0;
        for (int digit : digits) sum += digit;
        return sum;
    }

    // Find the sum of squares of digits
    public static double sumSquareDigits(int[] digits) {
        double sum = 0;
        for (int digit : digits) sum += Math.pow(digit, 2);
        return sum;
    }

    // Check whether a number is a Harshad number
    public static boolean isHarshad(int number, int[] digits) {
        int sum = sumDigits(digits);
        return sum != 0 && number % sum == 0;
    }

    // Return a 2D array containing each digit and its frequency
    public static int[][] digitFrequency(int[] digits) {
        int[][] frequency = new int[10][2];
        for (int i = 0; i < 10; i++) frequency[i][0] = i;
        for (int digit : digits) frequency[digit][1]++;
        return frequency;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a non-negative number: ");
        int number = sc.nextInt();
        if (number < 0) { System.err.println("Invalid number."); sc.close(); return; }

        // Calculate and display digit operations
        int[] digits = getDigits(number);
        int[][] frequency = digitFrequency(digits);
        System.out.println("Digits: " + Arrays.toString(digits));
        System.out.println("Sum: " + sumDigits(digits));
        System.out.println("Sum of squares: " + sumSquareDigits(digits));
        System.out.println("Harshad number: " + isHarshad(number, digits));
        System.out.println("Digit\tFrequency");
        for (int i = 0; i < frequency.length; i++) {
            if (frequency[i][1] > 0) System.out.println(frequency[i][0] + "\t" + frequency[i][1]);
        }
        sc.close();
    }
}


==========================================================================================
level3/NumberCheckerFactors.java
==========================================================================================

        package JavaMethods.level3;

/*
 * Author: Shivangi Singh
 * Date: December 20, 2026
 * Program: NumberCheckerFactors
 *
 * Explanation:
 * This program accepts an integer and uses static methods to find and store all of its factors in an array.
 * The factor method uses one loop to count the factors and another loop to populate the correctly sized array.
 * Other methods use this array to calculate the greatest factor, sum, product, and product of the cubes of the factors.
 * The program also checks whether the number is perfect, abundant, deficient, or strong by applying the definitions in the practice sheet.
 * The main() method displays the factors and the results of all number-property checks.

 */

import java.util.Scanner;

public class NumberCheckerFactors {
    // Find all factors of a number
    public static int[] findFactors(int number) {
        int count = 0;
        for (int i = 1; i <= number; i++) if (number % i == 0) count++;
        int[] factors = new int[count];
        int index = 0;
        for (int i = 1; i <= number; i++) if (number % i == 0) factors[index++] = i;
        return factors;
    }

    // Find the greatest factor
    public static int greatestFactor(int[] factors) {
        return factors[factors.length - 1];
    }

    // Find the sum of all factors
    public static int sumFactors(int[] factors) {
        int sum = 0;
        for (int factor : factors) sum += factor;
        return sum;
    }

    // Find the product of all factors
    public static long productFactors(int[] factors) {
        long product = 1;
        for (int factor : factors) product *= factor;
        return product;
    }

    // Find the sum of cubes of all factors
    public static double sumCubeFactors(int[] factors) {
        double sum = 0;
        for (int factor : factors) sum += Math.pow(factor, 3);
        return sum;
    }

    // Find the sum of proper divisors
    public static int properDivisorSum(int[] factors) {
        int sum = 0;
        for (int i = 0; i < factors.length - 1; i++) sum += factors[i];
        return sum;
    }

    // Check perfect, abundant, and deficient number properties
    public static boolean isPerfect(int number, int[] factors) { return properDivisorSum(factors) == number; }
    public static boolean isAbundant(int number, int[] factors) { return properDivisorSum(factors) > number; }
    public static boolean isDeficient(int number, int[] factors) { return properDivisorSum(factors) < number; }

    // Find factorial of a digit
    public static int factorial(int digit) {
        int result = 1;
        for (int i = 2; i <= digit; i++) result *= i;
        return result;
    }

    // Check whether a number is a strong number
    public static boolean isStrong(int number) {
        int temp = number, sum = 0;
        do { sum += factorial(temp % 10); temp /= 10; } while (temp > 0);
        return sum == number;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a positive number: ");
        int number = sc.nextInt();
        if (number <= 0) { System.err.println("Invalid number."); sc.close(); return; }

        // Find factors and display all calculated properties
        int[] factors = findFactors(number);
        System.out.print("Factors: ");
        for (int factor : factors) System.out.print(factor + " ");
        System.out.println("\nGreatest factor: " + greatestFactor(factors));
        System.out.println("Sum: " + sumFactors(factors));
        System.out.println("Product: " + productFactors(factors));
        System.out.println("Sum of cubes: " + sumCubeFactors(factors));
        System.out.println("Perfect: " + isPerfect(number, factors));
        System.out.println("Abundant: " + isAbundant(number, factors));
        System.out.println("Deficient: " + isDeficient(number, factors));
        System.out.println("Strong: " + isStrong(number));
        sc.close();
    }
}