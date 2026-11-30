import java.util.Random;
import java.util.Scanner;

public class SecretyPassword {

    public static class GeneratePassword {
        int QtdNumbers;
        String password = "";

        public GeneratePassword(int QtdNumbers) {
            Scanner scanner = new Scanner(System.in);
            Random random = new Random();

            int[] numbers = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 };

            do {
                password += numbers[random.nextInt(numbers.length)];
            } while (password.length() < QtdNumbers);

            scanner.close();

        }

        @Override

        public String toString() {
            return "Password:" + password;
        };

    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Quantos caracteris a sua senha irá ter?");
        int qtd = scanner.nextInt();

        GeneratePassword password = new GeneratePassword(qtd);
        System.out.println(password);

        scanner.close();
    }
}
