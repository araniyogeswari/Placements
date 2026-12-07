import java.util.Scanner;

public class NextPalindrome {
    static boolean isPalindrome(long number) {
        long original = number;
        long reverse = 0;
        long temp = number;

        while (temp > 0) {
            int digit = (int) (temp % 10);
            if (reverse > (Long.MAX_VALUE - digit) / 10) return false;
            reverse = reverse * 10 + digit;
            temp /= 10;
        }
        return original == reverse;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a non-negative number: ");
        long n = sc.nextLong();

        if (n < 0 || n == Long.MAX_VALUE) {
            System.out.println("Invalid input.");
        } else {
            long candidate = n + 1;
            while (candidate > 0 && !isPalindrome(candidate)) {
                if (candidate == Long.MAX_VALUE) break;
                candidate++;
            }
            if (candidate > 0 && isPalindrome(candidate)) {
                System.out.println("Next palindrome: " + candidate);
            } else {
                System.out.println("No result within the supported range.");
            }
        }
        sc.close();
    }
}
