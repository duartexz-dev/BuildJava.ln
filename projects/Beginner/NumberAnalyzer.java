import java.util.Scanner;

public class NumberAnalyzer {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Store ten inputs so the later pass can find their extremes.
        int[] numbers = new int[10];
        double soma = 0;
        // Read one integer for each array position and accumulate the total.
        for (int counter = 0; counter < numbers.length; counter++) {
            System.out.println("Write a aleatory number : ");
            numbers[counter] = scanner.nextInt();
            soma += numbers[counter];

        }

        double numeralAverage = soma / numbers.length;

        int smallestNumber = numbers[0];
        int biggestNumber = numbers[0];

        // Traverse the completed array to find its smallest and largest values.
        for (int number : numbers) {
            if (smallestNumber > number) {
                smallestNumber = number;
            }

            if (biggestNumber < number) {
                biggestNumber = number;
            }
        }

        System.out.println("Plus: " + soma);
        System.out.println("Numeral Averege: " + numeralAverage);
        System.out.println("Biggest number: " + biggestNumber);
        System.out.println("Smallest number: " + smallestNumber);

        scanner.close();
    }
}
