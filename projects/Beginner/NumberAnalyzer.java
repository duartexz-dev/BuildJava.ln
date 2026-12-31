
package Beginner;

import java.util.Scanner;

public class NumberAnalyzer {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Store ten inputs so the later pass can find their extremes.
        int[] numbers = new int[10];
        double sum = 0;
        // Read one integer for each array position and accumulate the total.
        for (int counter = 0; counter < numbers.length; counter++) {
            System.out.println("Enter an integer:");
            numbers[counter] = scanner.nextInt();
            sum += numbers[counter];

        }

        double average = sum / numbers.length;

        int smallestNumber = numbers[0];
        int largestNumber = numbers[0];

        // Traverse the completed array to find its smallest and largest values.
        for (int number : numbers) {
            if (smallestNumber > number) {
                smallestNumber = number;
            }

            if (largestNumber < number) {
                largestNumber = number;
            }
        }

        System.out.println("Sum: " + sum);
        System.out.println("Average: " + average);
        System.out.println("Largest number: " + largestNumber);
        System.out.println("Smallest number: " + smallestNumber);

        scanner.close();
    }
}
