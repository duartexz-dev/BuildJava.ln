package Beginner;

import java.util.Random;
import java.util.Scanner;

public class RockPaperScissors {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        boolean shouldPlayAgain;

        int computerWins = 0;
        int playerWins = 0;

        System.out.println("Hello! Do you think you can beat the computer? Let's play Rock, Paper, Scissors!");
        do {
            System.out.println("Choose a number: 0 = Rock, 1 = Paper, or 2 = Scissors.");
            int playerChoice = scanner.nextInt();

            // An array stores multiple values of the same type. Each value has an index
            // starting at 0, so these positions match the numbers the user can enter.
            String[] moves = new String[3];
            moves[0] = "Rock";
            moves[1] = "Paper";
            moves[2] = "Scissors";

            // nextInt(bound) returns a random integer from 0 (inclusive) to bound
            // (exclusive). Using the array length gives a valid index: 0, 1, or 2.
            int computerChoice = random.nextInt(moves.length);

            System.out.println("The computer chose: " + moves[computerChoice]);

            // Matching choices are a tie; otherwise, check the three winning combinations.
            if (playerChoice == computerChoice) {
                System.out.println("It's a tie!");
                System.out.printf("Computer: %s Player: %s\n", computerWins, playerWins);

            } else if ((playerChoice == 0 && computerChoice == 2)
                    || (playerChoice == 1 && computerChoice == 0)
                    || (playerChoice == 2 && computerChoice == 1)) {
                System.out.println("You win!");
                playerWins++;
                System.out.printf("Computer: %s Player: %s", computerWins, playerWins);

            } else {
                System.out.println("The computer wins!");
                computerWins++;
                System.out.printf("Computer: %s Player: %s \n", computerWins, playerWins);
            }

            System.out.println("Would you like to play again? Enter true or false:");
            shouldPlayAgain = scanner.nextBoolean();
        } while (shouldPlayAgain == true);

        if (shouldPlayAgain == false) {
            System.out.println("Thanks for playing. Goodbye!");
        }
        scanner.close();
    }
}
