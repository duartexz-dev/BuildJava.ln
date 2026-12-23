package Intermediate;

import java.util.ArrayList;
import java.util.Scanner;

public class BookLibrary {
    public static void main(String[] args) {
        ArrayList<String> books = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        Boolean shouldAddAnother = false; // Controls whether the book-entry loop repeats.
        // A do-while loop runs the body before checking whether to repeat.
        do {

            System.out.println("Hello! Enter a book title below.");
            System.out.print("Book title: ");
            String bookTitle = scanner.nextLine();
            books.add(bookTitle);
            System.out.printf("Current library: %s\n", books);

            System.out.println("Would you like to add another? (Type true for yes or false for no.)\n");
            shouldAddAnother = scanner.nextBoolean();
            scanner.nextLine();
        } while (shouldAddAnother == true);

        if (shouldAddAnother == false) {
            System.out.printf("Current library: %s\n", books);
        }
        scanner.close();
    }
}