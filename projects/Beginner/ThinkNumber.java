import java.util.Random;
import java.util.Scanner;
import java.util.random.*;

public class ThinkNumber {
    // This nested class groups the selected-number setup for a game difficulty.
    public static class SelectNumber {
        int numberSelected;
        int[] numbers;

        public SelectNumber(String Dificult) {
            Random random = new Random();
            // Each branch declares a different range for the selected difficulty.
            if (Dificult.equals("Hard")) {
                numbers = new int[] { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20 };
            } else if (Dificult.equals("Medium")) {
                numbers = new int[] { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15 };
            } else {
                numbers = new int[] { 1, 2, 3, 4, 5 };
            }
            ;

            numberSelected = numbers[random.nextInt(numbers.length)];

        }

    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println(
                "Hello! Welcome to ThinkNumber. Try to guess the number chosen by the computer.\n");
        System.out.println("Select a difficulty (Hard = 1, Medium = 2, Easy = 3):");
        int Choose = scanner.nextInt();

        String dificult;

        if (Choose == 1) {
            dificult = "Hard";
        } else if (Choose == 2) {
            dificult = "Medium";
        } else {
            dificult = "Easy";
        }

        SelectNumber number = new SelectNumber(dificult);
        int numberGuess = number.numberSelected;

        System.out.println("Now , you have 3 questions for win.");
        System.out.println("-------OPTIONS----------\n");
        System.out.println("|  1 - Maior ou menor  |\n");
        System.out.println("| (Maior ou menor que. |\n");
        System.out.println("|  2 - Quente ou Frio  |\n");
        System.out.println("|(Perto ou distante de)|\n");
        System.out.println("|   3 - X ,+ ,- ou /   |\n");
        System.out.println("|(Escolha entre multi -|\n");
        System.out.println("|- plicar , somar dimi-|\n");
        System.out.println("|- nuir ou dividir este|\n");
        System.out.println("|numero.)              |\n");
        System.out.println("------------------------\n");

        scanner.close();
    }
}
