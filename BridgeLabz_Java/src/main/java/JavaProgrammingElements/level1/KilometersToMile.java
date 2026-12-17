package JavaProgrammingElements.level1;

public class KilometersToMile {
    public static void main(String[] args) {

        // Store the distance in kilometers and conversion factor
        double kilometers = 10.8;
        double milesPerKilometer = 1.6;

        // Convert kilometers into miles
        double miles = kilometers * milesPerKilometer;

        // Display the converted distance
        System.out.println("The distance " + kilometers
                + " km in miles is " + miles);
    }
}