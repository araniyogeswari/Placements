import java.util.Scanner;

public class ArithmeticProgression {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first term: ");
        long first = sc.nextLong();
        System.out.print("Enter common difference: ");
        long difference = sc.nextLong();
        System.out.print("Enter number of terms: ");
        int count = sc.nextInt();

        if (count <= 0) {
            System.out.println("Number of terms must be positive.");
        } else {
            long term = first;
            long sum = 0;
            System.out.println("Arithmetic progression:");
            for (int i = 1; i <= count; i++) {
                System.out.print(term + (i == count ? "\n" : " "));
                sum += term;
                if (i < count) term += difference;
            }
            System.out.println("Sum: " + sum);
        }
        sc.close();
    }
}
