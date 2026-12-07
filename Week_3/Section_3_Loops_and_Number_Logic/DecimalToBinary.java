import java.util.Scanner;

public class DecimalToBinary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a non-negative decimal number: ");
        long n = sc.nextLong();

        if (n < 0) {
            System.out.println("Invalid input.");
        } else if (n == 0) {
            System.out.println("Binary: 0");
        } else {
            String binary = "";
            while (n > 0) {
                int remainder = (int) (n % 2);
                binary = remainder + binary;
                n /= 2;
            }
            System.out.println("Binary: " + binary);
        }
        sc.close();
    }
}
