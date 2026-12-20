package JavaMethods.level3;

/*
 * Author: Shivangi Singh
 * Date: December 20, 2026
 * Program: UniqueOTPGenerator
 *
 * Explanation:
 * This program generates six-digit OTP values using Math.random() and stores the generated values in an array.
 * It repeats the generation process 10 times so that the program can examine the complete set of OTP values.
 * A separate method checks the array to ensure that no generated OTP is repeated.
 * The main() method displays the generated OTP values and reports whether all values are unique.

 */

public class UniqueOTPGenerator {
    // Generate a six-digit OTP
    public static int generateOTP() {
        return (int) (Math.random() * 900000) + 100000;
    }

    // Check whether all OTP values in the array are unique
    public static boolean areUnique(int[] otps, int count) {
        for (int i = 0; i < count; i++) {
            for (int j = i + 1; j < count; j++) {
                if (otps[i] == otps[j]) return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        int[] otps = new int[10];

        // Generate 10 unique OTP values
        for (int i = 0; i < otps.length; i++) {
            int otp;
            boolean unique;
            do {
                otp = generateOTP();
                unique = true;
                for (int j = 0; j < i; j++) {
                    if (otps[j] == otp) unique = false;
                }
            } while (!unique);
            otps[i] = otp;
        }

        // Display OTP values and verify uniqueness
        for (int i = 0; i < otps.length; i++) System.out.println("OTP " + (i + 1) + ": " + otps[i]);
        System.out.println("All OTPs are unique: " + areUnique(otps, otps.length));
    }
}