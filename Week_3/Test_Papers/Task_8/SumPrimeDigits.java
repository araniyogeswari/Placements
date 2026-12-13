import java.util.Scanner;
public class SumPrimeDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Math.abs(sc.nextInt());
        int sum = 0;

        while (n > 0) {
            int digit = n % 10;

            if (digit == 2 || digit == 3 ||
                digit == 5 || digit == 7) {
                sum += digit;
            }

            n /= 10;
        }

        System.out.println("Sum = " + sum);
    }
}
