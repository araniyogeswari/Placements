
import java.util.Scanner;

public class BinaryToDecimal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int binary = sc.nextInt();

        int decimal = 0;
        int power = 1;

        while (binary > 0) {
            int digit = binary % 10;

            if (digit != 0 && digit != 1) {
                System.out.println("Invalid Binary Number");
                return;
            }

            decimal += digit * power;
            power *= 2;
            binary /= 10;
        }

        System.out.println("Decimal = " + decimal);
    }
}
