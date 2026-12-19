
import java.util.Scanner;

public class MarketEstoque {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] estoque = new int[5];
        estoque[0] = 10;
        estoque[1] = 0;
        estoque[2] = 5;
        estoque[3] = 0;
        estoque[4] = 10;

        int QuantidadeDe0 = 0;

        // Count zero-valued stock entries with an enhanced for loop.
        for (int number : estoque) {
            if (number == 0) {
                QuantidadeDe0++;
            }
        }

        System.out.println("Quantos estoques zerados: " + QuantidadeDe0);

        System.out.println("Qual Quantidade tu deseja procurar?");
        int numberDesejed = scanner.nextInt();

        // Use indexes so each match can report its position in the array.
        for (int counter = 0; counter < estoque.length; counter++) {
            if (numberDesejed == estoque[counter]) {
                System.out.printf(
                        "Encontrada no índice %s.\n", counter);

            }

        }
        scanner.close();
    }
}