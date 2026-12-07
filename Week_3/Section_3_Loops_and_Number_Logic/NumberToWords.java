import java.util.Scanner;

public class NumberToWords {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] ones = {"Zero", "One", "Two", "Three", "Four", "Five",
                "Six", "Seven", "Eight", "Nine", "Ten", "Eleven",
                "Twelve", "Thirteen", "Fourteen", "Fifteen", "Sixteen",
                "Seventeen", "Eighteen", "Nineteen"};
        String[] tens = {"", "", "Twenty", "Thirty", "Forty",
                "Fifty", "Sixty", "Seventy", "Eighty", "Ninety"};

        System.out.print("Enter a three-digit number: ");
        int n = sc.nextInt();

        if (n < 100 || n > 999) {
            System.out.println("Invalid input. Enter a number from 100 to 999.");
        } else {
            int hundreds = n / 100;
            int remainder = n % 100;
            System.out.print(ones[hundreds] + " Hundred");

            if (remainder > 0 && remainder < 20) {
                System.out.print(" " + ones[remainder]);
            } else if (remainder >= 20) {
                System.out.print(" " + tens[remainder / 10]);
                if (remainder % 10 != 0) {
                    System.out.print(" " + ones[remainder % 10]);
                }
            }
            System.out.println();
        }
        sc.close();
    }
}
