import java.util.Scanner;

public class ATM{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int correctPIN = 1234;
        int attempts = 3;
        boolean access = false;

        while (attempts > 0) {

            System.out.print("Enter ATM PIN: ");
            int pin = sc.nextInt();

            if (pin == correctPIN) {

                System.out.println("Access Granted");
                access = true;
                break;

            }
            else {

                attempts--;

                if (attempts > 0) {
                    System.out.println("Incorrect PIN");
                    System.out.println("Remaining Attempts: " + attempts);
                }
            }
        }

        if (!access) {
            System.out.println("Account Temporarily Locked");
        }
    }
}