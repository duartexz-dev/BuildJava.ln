import java.util.Random;
import java.util.Scanner;

public class SecretyPassword {

    public static void GeneratePassword() {
        Random random = new Random();
        Scanner scanner = new Scanner(System.in);
        int[] numbers = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 };

        System.out.println("Ae man , qual o tamanho da senha que tu qué man:");
        int SizePassword = scanner.nextInt();
        String password;

        do {
            int selectNewNumber = random.nextInt(numbers.length);
            password = "" += selectNewNumber;

        } while (password.length() <= SizePassword);

        System.out.println("" + password);

        scanner.close();
    };

    public static void main(String[] args) {

        GeneratePassword();

    }
}
