package Intermediate;

import java.util.Scanner;
import java.util.ArrayList;

public class PizzaCenter {

    public static class Pizza {

        Boolean sauce;
        Boolean stuffedCrust;
        Boolean mozzarella;
        Boolean calabrese;
        Boolean chicken;
        String customerName;

        public Pizza(Boolean sauce, Boolean stuffedCrust, Boolean mozzarella, Boolean chicken, String customerName,
                Boolean calabrese) {
            this.sauce = sauce;
            this.stuffedCrust = stuffedCrust;
            this.mozzarella = mozzarella;
            this.calabrese = calabrese;
            this.chicken = chicken;
            this.customerName = customerName;
        }

        @Override
        public String toString() {
            return "Name:" + customerName +
                    "\n Chicken:" + chicken +
                    "\n Calabrese:" + calabrese +
                    "\n Mozzarella:" + mozzarella +
                    "\n Stuffed crust:" + stuffedCrust;

        }

        public static void main(String[] args) {

            Scanner scanner = new Scanner(System.in);

            // This generic list stores Pizza objects; this run adds one order.
            ArrayList<Pizza> orders = new ArrayList<>();

            System.out.println("x-------------------------x");
            System.out.println("| Welcome to Pizza Center |");
            System.out.println("| Enter true for yes or   |");
            System.out.println("| false for no.           |");
            System.out.println("x-------------------------x");

            System.out.println("Would you like calabrese?");
            Boolean calabreseOnPizza = scanner.nextBoolean();
            System.out.println("Would you like chicken?");
            Boolean chickenOnPizza = scanner.nextBoolean();
            System.out.println("Would you like mozzarella?");
            Boolean mozzarellaOnPizza = scanner.nextBoolean();
            System.out.println("Would you like stuffed crust?");
            Boolean stuffedCrustOnPizza = scanner.nextBoolean();
            System.out.println("Would you like sauce?");
            Boolean sauceOnPizza = scanner.nextBoolean();
            System.out.println("What is your name?");
            // This assigns the leftover line break to customerName, so it is empty.
            String customerName = scanner.nextLine();
            // This consumes the customer's entered name without storing it.
            scanner.nextLine();
            Pizza pizza = new Pizza(
                    sauceOnPizza,
                    stuffedCrustOnPizza,
                    mozzarellaOnPizza,
                    chickenOnPizza,
                    customerName,
                    calabreseOnPizza);

            orders.add(pizza);

            System.out.println(orders);
            scanner.close();

        }
    }

}
