
import java.util.Scanner;

class PowerNumber {
    static long power(long x, int n) {
        if (n == 0)
            return 1;

        long half = power(x, n / 2);

        if (n % 2 == 0)
            return half * half;

        return x * half * half;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        long x = sc.nextLong();
        int n = sc.nextInt();

        System.out.println(power(x, n));
    }
}
