package JavaProgrammingElements.level1;

import java.util.Scanner;

public class AverageMark {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read marks obtained in five subjects
        System.out.print("Enter marks for five subjects: ");

        double mark1 = input.nextDouble();
        double mark2 = input.nextDouble();
        double mark3 = input.nextDouble();
        double mark4 = input.nextDouble();
        double mark5 = input.nextDouble();

        // Add all marks to calculate the total
        double total = mark1 + mark2 + mark3 + mark4 + mark5;

        // Divide total marks by the number of subjects
        double average = total / 5;

        System.out.println("Total marks: " + total);
        System.out.println("Average marks: " + average);

        input.close();
    }
}