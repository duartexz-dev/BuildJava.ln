package Intermediate;

import java.util.ArrayList;
import java.util.Scanner;

public class MarketSystem {
    public static void main(String[] args) {
        ArrayList<String> products = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        boolean shouldContinue = false;
        do {
            System.out.println("Choose an option:");
            System.out.println(" 1 - Add a product");
            System.out.println(" 2 - Remove a product");
            System.out.println(" 3 - Show the number of products");
            System.out.println(" 4 - Replace a product");
            int menuOption = scanner.nextInt();
            switch (menuOption) {
                case 1:
                    System.out.println("Enter the name of the product you want to add:");
                    // Consume the line break left by nextInt() before reading the product name.
                    scanner.nextLine();
                    String productName = scanner.nextLine();

                    products.add(productName);
                    for (int productIndex = 0; productIndex < products.size(); productIndex++) {
                        System.out.printf("%s = %s\n", productIndex + 1, products.get(productIndex));
                    }
                    System.out.println("Would you like to choose another option? Enter true or false:");
                    shouldContinue = scanner.nextBoolean();
                    break;
                case 2:
                    if (products.size() == 0) {
                        System.out.println("Number of products: " + products.size());
                        System.out.println("You can´t remove more products.");
                        System.out.println("Would you like to choose another option? Enter true or false:");
                        scanner.nextLine();
                        shouldContinue = scanner.nextBoolean();
                    } else {
                        System.out.println("Enter the index of the product you want to remove:");
                        for (int productIndex = 0; productIndex < products.size(); productIndex++) {
                            System.out.printf("%s - %s\n", productIndex, products.get(productIndex));
                        }
                        int productIndexToRemove = scanner.nextInt();
                        products.remove(productIndexToRemove);
                        System.out.println("Current product list:");
                        for (int productIndex = 0; productIndex < products.size(); productIndex++) {
                            System.out.printf("%s = %s\n", productIndex + 1, products.get(productIndex));
                        }
                        System.out.println("Would you like to choose another option? Enter true or false:");
                        shouldContinue = scanner.nextBoolean();
                    }
                    break;
                case 3:
                    System.out.println("Number of products: " + products.size());
                    System.out.println("Would you like to choose another option? Enter true or false:");
                    shouldContinue = scanner.nextBoolean();
                    break;

                case 4:
                    System.out.println("Current product list:");
                    for (int productIndex = 0; productIndex < products.size(); productIndex++) {
                        System.out.printf("%s = %s\n", productIndex, products.get(productIndex));
                    }
                    System.out.println("Enter the index of the product you want to replace:");
                    int productIndexToReplace = scanner.nextInt();
                    System.out.println("Enter the replacement product name:");
                    // Consume the line break left by nextInt() before reading the replacement name.
                    scanner.nextLine();
                    String replacementProductName = scanner.nextLine();

                    products.set(productIndexToReplace, replacementProductName);
                    for (int productIndex = 0; productIndex < products.size(); productIndex++) {
                        System.out.printf("%s = %s\n", productIndex, products.get(productIndex));
                    }
                    System.out.println("Would you like to choose another option? Enter true or false:");
                    shouldContinue = scanner.nextBoolean();
                    break;
            }
        } while (shouldContinue == true);

        scanner.close();

    }
};