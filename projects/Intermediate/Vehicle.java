package Intermediate;

import java.util.Scanner;

public class Vehicle {
    // A simple data model that groups vehicle information in one object.
    public static class VehicleDetails {
        String name;
        int horsepower;
        String brand;
        String color;
        int year;

        public VehicleDetails(String name, String brand, String color, int horsepower, int year) {
            this.name = name;
            this.brand = brand;
            this.year = year;
            this.horsepower = horsepower;
            this.color = color;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Step 1: ask for the vehicle year.
        // nextInt() reads only the number, but it leaves the newline in the buffer.
        // We consume that newline before asking for a text input with nextLine().
        System.out.println("x--------------------------------------x");
        System.out.println("| Welcome to the vehicle builder!      |");
        System.out.println("| First, enter the year of your         |");
        System.out.println("| vehicle:                              |");
        System.out.println("x--------------------------------------x");

        int vehicleYear = scanner.nextInt();
        scanner.nextLine();

        // Step 2: ask for the vehicle name.
        System.out.println("x--------------------------------------x");
        System.out.println("| Next, enter the name of your          |");
        System.out.println("| vehicle:                              |");
        System.out.println("x--------------------------------------x");
        String vehicleName = scanner.nextLine();

        // Step 3: ask for horsepower.
        System.out.println("x--------------------------------------x");
        System.out.println("| Enter your vehicle's horsepower:     |");
        System.out.println("x--------------------------------------x");
        int horsepower = scanner.nextInt();
        scanner.nextLine();

        // Step 4: ask for the brand.
        System.out.println("x--------------------------------------x");
        System.out.println("| Enter your vehicle's brand:          |");
        System.out.println("x--------------------------------------x");
        String vehicleBrand = scanner.nextLine();

        // Step 5: ask for the color.
        System.out.println("x--------------------------------------x");
        System.out.println("| Finally, enter your vehicle's color: |");
        System.out.println("x--------------------------------------x");
        String vehicleColor = scanner.nextLine();

        // The object groups all the data collected in one place.
        VehicleDetails vehicleDetails = new VehicleDetails(vehicleName, vehicleBrand, vehicleColor, horsepower,
                vehicleYear);

        // Use the correct format specifiers for each value type.
        // %s is for strings, %d is for integer values, and %n creates a new line.
        System.out.printf(
                "Vehicle: %s%nYear: %d%nHorsepower: %d%nBrand: %s%nVehicle color: %s%n",
                vehicleName,
                vehicleYear,
                horsepower,
                vehicleBrand,
                vehicleColor);

        // The object reference is printed only as a useful debug output.
        // The formatted summary above is the more readable and didactic result.
        System.out.println(vehicleDetails);
        scanner.close();
    }
}