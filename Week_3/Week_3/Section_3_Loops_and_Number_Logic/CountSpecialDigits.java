import java.util.Scanner;

public class CountSpecialDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a non-negative integer: ");
        long n = sc.nextLong();

        if (n < 0) {
            System.out.println("Invalid input.");
        } else {
            int primeCount = 0, evenCount = 0, oddCount = 0;
            do {
                int digit = (int) (n % 10);

                if (digit == 2 || digit == 3 || digit == 5 || digit == 7) {
                    primeCount++;
                }

                if (digit % 2 == 0) evenCount++;
                else oddCount++;

                n /= 10;
            } while (n > 0);

            System.out.println("Prime digit count: " + primeCount);
            System.out.println("Even digit count: " + evenCount);
            System.out.println("Odd digit count: " + oddCount);
        }
        sc.close();
    }
}
