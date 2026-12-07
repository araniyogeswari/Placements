
import java.util.Scanner;

public class CinemaBooking {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter movie type (2D/3D): ");
        String movie = sc.next();

        System.out.print("Enter seat category (Silver/Gold/Platinum): ");
        String seat = sc.next();

        System.out.print("Enter number of tickets: ");
        int tickets = sc.nextInt();

        double movieCharge = 0;
        double seatPrice = 0;

        if (tickets <= 0) {
            System.out.println("Invalid number of tickets");
            sc.close();
            return;
        }

        switch (movie.toLowerCase()) {

            case "2d":
                movieCharge = 0;
                break;

            case "3d":
                movieCharge = 50;
                break;

            default:
                System.out.println("Invalid movie type");
                sc.close();
                return;
        }

        switch (seat.toLowerCase()) {

            case "silver":
                seatPrice = 150;
                break;

            case "gold":
                seatPrice = 250;
                break;

            case "platinum":
                seatPrice = 350;
                break;

            default:
                System.out.println("Invalid seat category");
                sc.close();
                return;
        }

        double ticketPrice = seatPrice + movieCharge;

        double total = ticketPrice * tickets;

        double discount = 0;

        if (tickets >= 5) {
            discount = total * 10 / 100;
        }

        double finalAmount = total - discount;

        System.out.println("Ticket Price: ₹" + ticketPrice);
        System.out.println("Total Amount: ₹" + total);
        System.out.println("Discount: ₹" + discount);
        System.out.println("Final Amount: ₹" + finalAmount);

        sc.close();
    }
}
