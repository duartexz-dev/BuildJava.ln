package Intermediate;

import java.util.Scanner;
import java.util.ArrayList;

public class PizzaCenter {

    public static class Pizza {

        Boolean sauce;
        Boolean crust;
        Boolean mozzarella;
        Boolean hasBrazilianSausage;
        Boolean chicken;
        String customerName;

        public Pizza(Boolean sauce, Boolean crust, Boolean mozzarella, Boolean chicken, String customerName,
                Boolean hasBrazilianSausage) {
            this.sauce = sauce;
            this.crust = crust;
            this.mozzarella = mozzarella;
            this.hasBrazilianSausage = hasBrazilianSausage;
            this.chicken = chicken;
            this.customerName = customerName;
        }

        @Override
        public String toString() {
            return "Customer: " + customerName +
                    "\n Chicken:" + chicken +
                    "\n Calabresa:" + hasBrazilianSausage +
                    "\n Mozzarella:" + mozzarella +
                    "\n Crust:" + crust;

        }

        public static void main(String[] args) {

            Scanner scanner = new Scanner(System.in);

            // This generic list stores Pizza objects; this run adds one order.
            ArrayList<Pizza> orders = new ArrayList<>();

            System.out.println("x-------------------------x");
            System.out.println("| Welcome to Pizza Center |");
            System.out.println("| Enter true to include  |");
            System.out.println("| Enter false to skip    |");
            System.out.println("| each option below.     |");
            System.out.println("x-------------------------x");

            System.out.println("Would you like Brazilian sausage (calabresa)?");
            Boolean hasBrazilianSausage = scanner.nextBoolean();
            System.out.println("Would you like chicken?");
            Boolean chicken = scanner.nextBoolean();
            System.out.println("Would you like mozzarella?");
            Boolean mozzarella = scanner.nextBoolean();
            System.out.println("Would you like a stuffed crust?");
            Boolean crust = scanner.nextBoolean();
            System.out.println("Would you like sauce?");
            Boolean sauce = scanner.nextBoolean();
            System.out.println("What's your name?");
            String customerName = scanner.nextLine();
            scanner.nextLine();
            Pizza pizzaOrder = new Pizza(
                    sauce,
                    crust,
                    mozzarella,
                    chicken,
                    customerName,
                    hasBrazilianSausage);

            orders.add(pizzaOrder);

            System.out.println(orders);
            scanner.close();

        }
    }

}
