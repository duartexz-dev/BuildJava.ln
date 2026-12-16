import java.util.Scanner;

public class SimpleSystemArray {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Store exactly three names entered in the console.
        String[] names = new String[3];

        for (int Counter = 0; Counter < names.length; Counter++) {
            System.out.println("Write a name");
            names[Counter] = scanner.nextLine();
        }
        ;
        System.out.println("Loading...");
        System.out.println("Names:");
        // Traverse the array from index zero to the last stored name.
        for (int Counter2 = 0; Counter2 < names.length; Counter2++) {

            System.out.printf("%s \n", names[Counter2]);
        }
        ;

        scanner.close();

    }
}
