package Intermediate;

import java.util.Scanner;
import java.util.Arrays;
import java.util.Random;

public class MoviesSystem {

    // A ticket object groups the customer, movie, seat, and formatted price.
    public static class Ticket {
        String customerName;
        String seatNumber;
        String movieTitle;
        String ticketPrice;

        // The constructor copies each supplied value into the matching ticket field.
        public Ticket(String customerName, String seatNumber, String movieTitle, String ticketPrice) {
            this.customerName = customerName;
            this.ticketPrice = ticketPrice;
            this.movieTitle = movieTitle;
            this.seatNumber = seatNumber;
        }

        // toString() defines the multi-line text printed for a ticket object.
        @Override

        public String toString() {
            return "Name:" + customerName +
                    "\n Movie:" + movieTitle +
                    "\n Seat:" + seatNumber +
                    "\n Ticket Price:" + ticketPrice;
        }

    }

    public static void main(String[] args) {

        Random random = new Random();

        // These arrays contain the fixed choices used for prices and seat parts.
        String[] prices = { "$15.50", "$25.00", "$32.45" };
        String[] seatLetters = { "A", "B", "C", "D", "F" };
        String[] seatNumbers = { "1", "2", "3", "4", "5" };

        Scanner scanner = new Scanner(System.in);
        // Only titles that exactly match an entry in this array are accepted.
        String[] movies = { "Jujutsu Kaisen 0", "Avengers DomsDay", "Avengers infinite War", "Panic",
                "The Maze Runner" };

        System.out.println("x----------------------------x");
        System.out.println("|    Welcome to javaCine     |");
        System.out.println("| First, enter your name:    |");
        System.out.println("x----------------------------x");

        String customerName = scanner.nextLine();

        System.out.println("x----------------------------x");
        System.out.println("| Now enter the movie title |");
        System.out.println("x----------------------------x");

        String movieTitle = scanner.nextLine();

        // asList() exposes the movie array as a list so contains() can check the title.
        while (Arrays.asList(movies).contains(movieTitle)) {

            System.out.println("x----------------------------x");
            System.out.println("|   Okay, let's see          |");
            System.out.println("| Ticket price and seat        |");
            System.out.println("|  ........................  |");
            System.out.println("x----------------------------x");

            // nextInt(bound) returns an index from 0 up to (but not including) the array length.
            int priceIndex = random.nextInt(prices.length);
            String ticketPrice = prices[priceIndex];

            String seatLetter = seatLetters[random.nextInt(seatLetters.length)];
            String seatNumber = seatNumbers[random.nextInt(seatNumbers.length)];

            // Concatenate the selected letter and number to create the seat label.
            String seatLabel = seatLetter + seatNumber;

            Ticket ticket = new Ticket(customerName, seatLabel, movieTitle, ticketPrice);

            System.out.println(ticket);
            break;
        }
        ;
        scanner.close();
    }

}
