package JavaProgrammingElements.level1;

import java.util.Scanner;

public class AreaOfTriangle {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Take the base and height of the triangle
        System.out.print("Enter the base of the triangle: ");
        double base = input.nextDouble();

        System.out.print("Enter the height of the triangle: ");
        double height = input.nextDouble();

        // Calculate area using (base * height) / 2
        double area = (base * height) / 2;

        System.out.println("Area of the triangle: " + area);

        input.close();
    }
}