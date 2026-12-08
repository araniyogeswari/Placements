import java.util.Scanner;

public class StrongNumberRange {
    static int factorial(int digit) {
        int result = 1;
        for (int i = 2; i <= digit; i++) {
            result *= i;
        }
        return result;
    }

    static boolean isStrong(int number) {
        int temp = number;
        int sum = 0;
        do {
            int digit = temp % 10;
            sum += factorial(digit);
            temp /= 10;
        } while (temp > 0);
        return sum == number;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter starting number: ");
        int start = sc.nextInt();
        System.out.print("Enter ending number: ");
        int end = sc.nextInt();

        if (start < 0 || end < start) {
            System.out.println("Invalid range.");
        } else {
            System.out.println("Strong numbers in the range:");
            boolean found = false;
            for (int n = start; n <= end; n++) {
                if (isStrong(n)) {
                    System.out.println(n);
                    found = true;
                }
            }
            if (!found) System.out.println("None");
        }
        sc.close();
    }
}
