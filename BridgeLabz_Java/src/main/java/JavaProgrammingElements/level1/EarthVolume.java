package JavaProgrammingElements.level1;

public class EarthVolume {
    public static void main(String[] args) {

        // Store Earth's radius in kilometers
        double radiusInKm = 6378;
        double pi = Math.PI;

        // Calculate Earth's volume using the sphere volume formula
        double volumeInKm = (4.0 / 3.0) * pi
                * radiusInKm * radiusInKm * radiusInKm;

        // Convert radius from kilometers to miles
        double radiusInMiles = radiusInKm / 1.6;

        // Calculate Earth's volume in cubic miles
        double volumeInMiles = (4.0 / 3.0) * pi
                * radiusInMiles * radiusInMiles * radiusInMiles;

        // Display both volume calculations
        System.out.println("The volume of earth in cubic kilometers is "
                + volumeInKm + " and cubic miles is " + volumeInMiles);
    }
}