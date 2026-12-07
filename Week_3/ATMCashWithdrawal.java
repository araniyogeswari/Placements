
import java.util.Scanner;

public class ATMCashWithdrawal {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double balance = 10000;
        double minimumBalance = 1000;

        System.out.print("Enter withdrawal amount: ");
        double amount = sc.nextDouble();

        if (amount <= 0) {

            System.out.println("Invalid withdrawal amount");

        } else if (amount > balance) {

            System.out.println("Insufficient balance");

        } else if (balance - amount < minimumBalance) {

            System.out.println("Minimum balance should be maintained");

        } else {

            balance = balance - amount;

            System.out.println("Withdrawal successful");
            System.out.println("Remaining balance: " + balance);
        }

        sc.close();
    }
}
