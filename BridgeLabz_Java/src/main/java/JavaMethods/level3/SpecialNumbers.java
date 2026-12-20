package JavaMethods.level3;

/*
 * Author: Shivangi Singh
 * Date: December 20, 2026
 * Program: NumberCheckerSpecialNumbers
 *
 * Explanation:
 * This program accepts an integer and calls static methods to test several number properties.
 * The methods check whether the number is prime, neon, spy, automorphic, or buzz by applying the definitions given in the practice sheet.
 * The checks use digit extraction, square calculations, divisibility, digit sums, and digit products as required by each property.
 * Each method returns a boolean result, and the main() method displays whether the number satisfies each property.

 */

import java.util.Scanner;

public class SpecialNumbers {
    // Check whether a number is prime
    public static boolean isPrime(int number) {
        if (number <= 1) return false;
        for (int i = 2; i <= Math.sqrt(number); i++) if (number % i == 0) return false;
        return true;
    }

    // Find the sum of digits of a number
    public static int digitSum(int number) {
        int sum = 0;
        while (number > 0) { sum += number % 10; number /= 10; }
        return sum;
    }

    // Check whether a number is neon
    public static boolean isNeon(int number) {
        return digitSum(number * number) == number;
    }

    // Check whether a number is spy
    public static boolean isSpy(int number) {
        int sum = 0, product = 1, temp = number;
        if (temp == 0) return true;
        while (temp > 0) {
            int digit = temp % 10;
            sum += digit;
            product *= digit;
            temp /= 10;
        }
        return sum == product;
    }

    // Check whether a number is automorphic
    public static boolean isAutomorphic(int number) {
        long square = (long) number * number;
        int temp = number;
        long divisor = 1;
        do { divisor *= 10; temp /= 10; } while (temp > 0);
        return square % divisor == number;
    }

    // Check whether a number is buzz
    public static boolean isBuzz(int number) {
        return number % 7 == 0 || number % 10 == 7;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a non-negative number: ");
        int number = sc.nextInt();
        if (number < 0) { System.err.println("Invalid number."); sc.close(); return; }

        // Display all number property checks
        System.out.println("Prime: " + isPrime(number));
        System.out.println("Neon: " + isNeon(number));
        System.out.println("Spy: " + isSpy(number));
        System.out.println("Automorphic: " + isAutomorphic(number));
        System.out.println("Buzz: " + isBuzz(number));
        sc.close();
    }
}
