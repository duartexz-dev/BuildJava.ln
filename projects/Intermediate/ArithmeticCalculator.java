package Intermediate;

import java.util.Scanner;

public class ArithmeticCalculator {
    static void printResult(String operator, int number1, int number2) {
        String selectedOperator = operator;
        // Select the arithmetic operation that matches the entered symbol.
        switch (selectedOperator) {
            case "x":
                System.out.printf("%s %s %s = %s", number1, operator, number2, number1 * number2);
                break;
            case "-":
                System.out.printf("%s %s %s = %s", number1, operator, number2, number1 - number2);
                break;

            case "+":
                System.out.printf("%s %s %s = %s", number1, operator, number2, number1 + number2);
                break;

            case "/":
                System.out.printf("%s %s %s = %s", number1, operator, number2, number1 / number2);
                break;

            default:
                break;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter an operator:");

        String operator = scanner.nextLine();

        System.out.println("Enter the first number:");
        int number1 = scanner.nextInt();

        System.out.println("Enter the second number:");
        int number2 = scanner.nextInt();

        printResult(operator, number1, number2);

        scanner.close();

    }
}
