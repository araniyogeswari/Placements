import java.util.Scanner;

public class AlphabetIncreasingPattern {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of rows (1 to 26): ");
        int n = sc.nextInt();

        if (n < 1 || n > 26) {
            System.out.println("Enter a value from 1 to 26.");
        } else {
            for (int i = 1; i <= n; i++) {
                for (int j = 0; j < i; j++) {
                    System.out.print((char) ('A' + j));
                }
                System.out.println();
            }
        }
        sc.close();
    }
}
