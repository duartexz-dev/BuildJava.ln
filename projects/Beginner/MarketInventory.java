
import java.util.Scanner;

public class MarketInventory {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] stock = new int[5];
        stock[0] = 10;
        stock[1] = 0;
        stock[2] = 5;
        stock[3] = 0;
        stock[4] = 10;

        int zeroStockCount = 0;

        // Count zero-valued stock entries with an enhanced for loop.
        for (int quantity : stock) {
            if (quantity == 0) {
                zeroStockCount++;
            }
        }

        System.out.println("Zero-stock entries: " + zeroStockCount);

        System.out.println("Which quantity would you like to search for?");
        int requestedQuantity = scanner.nextInt();

        // Use indexes so each match can report its position in the array.
        for (int counter = 0; counter < stock.length; counter++) {
            if (requestedQuantity == stock[counter]) {
                System.out.printf(
                        "Found at index %s.\n", counter);

            }

        }
        scanner.close();
    }
}