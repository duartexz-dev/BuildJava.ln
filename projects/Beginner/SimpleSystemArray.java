package Beginner;

import java.util.Scanner;

public class SimpleSystemArray {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Store exactly three names entered in the console.
        String[] names = new String[3];

        for (int nameIndex = 0; nameIndex < names.length; nameIndex++) {
            System.out.println("Enter a name:");
            names[nameIndex] = scanner.nextLine();
        }
        ;
        System.out.println("Loading...");
        System.out.println("Names:");
        // Traverse the array from index zero to the last stored name.
        for (int nameIndex = 0; nameIndex < names.length; nameIndex++) {

            System.out.printf("%s \n", names[nameIndex]);
        }
        ;

        scanner.close();

    }
}
