
import java.util.Scanner;

public class DeliveryCharge {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter order amount: ");
        double amount = sc.nextDouble();

        System.out.print("Enter delivery distance in km: ");
        double distance = sc.nextDouble();

        System.out.print("Are you a premium member? (yes/no): ");
        String member = sc.next();

        double charge = 0;

        if (amount < 0 || distance < 0) {
            System.out.println("Invalid input");

        } else if (amount >= 1000) {

            charge = 0;

        } else {

            if (distance <= 5) {
                charge = 30;
            } else if (distance <= 10) {
                charge = 50;
            } else {
                charge = 80;
            }

            if (member.equalsIgnoreCase("yes")) {
                charge = charge * 50 / 100;
            } else if (!member.equalsIgnoreCase("no")) {
                System.out.println("Invalid membership status");
                sc.close();
                return;
            }
        }

        System.out.println("Delivery Charge: ₹" + charge);
        System.out.println("Total Amount: ₹" + (amount + charge));

        sc.close();
    }
}
