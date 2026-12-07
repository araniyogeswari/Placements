import java.util.Scanner;

public class NumberHourglassPattern {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of rows: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Enter a positive number.");
        } else {
            for (int i = n; i >= 1; i--) {
                for (int space = 0; space < n - i; space++) System.out.print(" ");
                for (int j = 1; j <= i; j++) System.out.print(j);
                System.out.println();
            }
            for (int i = 2; i <= n; i++) {
                for (int space = 0; space < n - i; space++) System.out.print(" ");
                for (int j = 1; j <= i; j++) System.out.print(j);
                System.out.println();
            }
        }
        sc.close();
    }
}
