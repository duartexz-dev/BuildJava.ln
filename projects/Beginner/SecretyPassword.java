import java.util.Random;
import java.util.Scanner;

public class SecretyPassword {

    public static class GeneratePassword {
        int requestedLength;
        String password = "";

        public GeneratePassword(int requestedLength) {
            Scanner scanner = new Scanner(System.in);
            Random random = new Random();

            int[] numbers = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 };

            do {
                password += numbers[random.nextInt(numbers.length)];
            } while (password.length() < requestedLength);

            scanner.close();

        }

        @Override

        public String toString() {
            return "Password:" + password;
        };

    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("How many characters should your password have?");
        int requestedLength = scanner.nextInt();

        GeneratePassword password = new GeneratePassword(requestedLength);
        System.out.println(password);

        scanner.close();
    }
}
