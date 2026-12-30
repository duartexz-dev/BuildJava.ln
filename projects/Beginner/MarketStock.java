package Beginner;

import java.util.Scanner;

public class MarketStock {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] stockQuantities = new int[5];
        stockQuantities[0] = 10;
        stockQuantities[1] = 0;
        stockQuantities[2] = 5;
        stockQuantities[3] = 0;
        stockQuantities[4] = 10;

        int zeroStockCount = 0;

        // Count zero-valued stock entries with an enhanced for loop.
        for (int quantity : stockQuantities) {
            if (quantity == 0) {
                zeroStockCount++;
            }
        }

        System.out.println("Number of zero-stock entries: " + zeroStockCount);

        System.out.println("Which quantity would you like to find?");
        int requestedQuantity = scanner.nextInt();

        // Use indexes so each match can report its position in the array.
        for (int index = 0; index < stockQuantities.length; index++) {
            if (requestedQuantity == stockQuantities[index]) {
                System.out.printf(
                        "Found at index %s.\n", index);

            }

        }
        scanner.close();
    }
}