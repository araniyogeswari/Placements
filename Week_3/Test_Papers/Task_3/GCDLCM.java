
import java.util.Scanner;

class GCDLCM {
    static int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();

        int g = gcd(a, b);
        int l = (a / g) * b;

        System.out.println("GCD: " + g);
        System.out.println("LCM: " + l);
    }
}
