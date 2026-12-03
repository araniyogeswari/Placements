import java.util.Scanner;
public class FirstLast {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = Math.abs(sc.nextInt());

        int last = n % 10;
        int first = n;

        while (first >= 10) {
            first = first / 10;
        }

        System.out.println("First Digit = " + first);
        System.out.println("Last Digit = " + last);
    }
}
