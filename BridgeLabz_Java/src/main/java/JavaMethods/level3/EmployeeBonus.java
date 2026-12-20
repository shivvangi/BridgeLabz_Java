package JavaMethods.level3;

/*
 * Author: Shivangi Singh
 * Date: December 20, 2026
 * Program: EmployeeBonusMethods
 *
 * Explanation:
 * This program generates salary and years-of-service details for 10 employees using Math.random() and stores them in a two-dimensional array.
 * A method calculates each employee's bonus percentage according to the service rule in the practice sheet and determines the new salary.
 * The calculated bonus and new salary values are stored in another two-dimensional array returned by the method.
 * A reporting method calculates the total old salary, total new salary, and total bonus and displays the employee details and totals in tabular form.
 * The main() method coordinates these methods and displays the final salary summary.

 */

public class EmployeeBonus {
    // Generate salary and years of service for 10 employees
    public static double[][] generateEmployeeData() {
        double[][] data = new double[10][2];
        for (int i = 0; i < data.length; i++) {
            data[i][0] = (int) (Math.random() * 90000) + 10000;
            data[i][1] = (int) (Math.random() * 21);
        }
        return data;
    }

    // Calculate new salary and bonus for every employee
    public static double[][] calculateBonus(double[][] employeeData) {
        double[][] result = new double[employeeData.length][2];
        for (int i = 0; i < employeeData.length; i++) {
            double rate = employeeData[i][1] > 5 ? 0.05 : 0.02;
            result[i][1] = employeeData[i][0] * rate;
            result[i][0] = employeeData[i][0] + result[i][1];
        }
        return result;
    }

    // Calculate totals and display employee salary details
    public static void displaySalarySummary(double[][] oldData, double[][] newData) {
        double oldTotal = 0, newTotal = 0, bonusTotal = 0;
        System.out.println("Employee\tOld Salary\tYears\tBonus\t\tNew Salary");
        for (int i = 0; i < oldData.length; i++) {
            oldTotal += oldData[i][0];
            bonusTotal += newData[i][1];
            newTotal += newData[i][0];
            System.out.printf("%d\t\t%.2f\t\t%.0f\t%.2f\t\t%.2f%n",
                    i + 1, oldData[i][0], oldData[i][1], newData[i][1], newData[i][0]);
        }
        System.out.printf("Totals\t\t%.2f\t\t\t%.2f\t\t%.2f%n", oldTotal, bonusTotal, newTotal);
    }

    public static void main(String[] args) {
        // Generate employee data and calculate bonuses
        double[][] employeeData = generateEmployeeData();
        double[][] newData = calculateBonus(employeeData);

        // Display employee details and totals
        displaySalarySummary(employeeData, newData);
    }
}