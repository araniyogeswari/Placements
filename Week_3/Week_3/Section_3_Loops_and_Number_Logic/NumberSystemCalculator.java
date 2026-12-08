import java.util.Scanner;

public class NumberSystemCalculator {
    static String convert(long number, int base) {
        char[] symbols = "0123456789ABCDEF".toCharArray();
        if (number == 0) return "0";

        String result = "";
        while (number > 0) {
            int remainder = (int) (number % base);
            result = symbols[remainder] + result;
            number /= base;
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a non-negative decimal number: ");
        long n = sc.nextLong();

        if (n < 0) {
            System.out.println("Invalid input.");
        } else {
            System.out.println("Binary: " + convert(n, 2));
            System.out.println("Octal: " + convert(n, 8));
            System.out.println("Hexadecimal: " + convert(n, 16));
        }
        sc.close();
    }
}
