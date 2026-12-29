package Beginner;

import java.util.Random;
import java.util.Scanner;

public class PasswordGenerator {

    public static class GeneratedPassword {
        int requestedLength;
        String password = "";

        public GeneratedPassword(int passwordLength) {
            Scanner scanner = new Scanner(System.in);
            Random random = new Random();

            int[] numbers = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 };

            do {
                // nextInt(bound) selects a valid array index from 0 to bound - 1.
                password += numbers[random.nextInt(numbers.length)];
            } while (password.length() < passwordLength);

            scanner.close();

        }

        @Override

        public String toString() {
            return "Password:" + password;
        };

    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("How many characters should the password contain?");
        int passwordLength = scanner.nextInt();

        GeneratedPassword generatedPassword = new GeneratedPassword(passwordLength);
        System.out.println(generatedPassword);

        scanner.close();
    }
}
