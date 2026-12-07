import java.util.Scanner;

public class HollowDiamondPattern {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter diamond half-height: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Enter a positive number.");
        } else {
            for (int i = 1; i <= n; i++) {
                for (int s = 1; s <= n - i; s++) System.out.print(" ");
                for (int j = 1; j <= 2 * i - 1; j++) {
                    if (j == 1 || j == 2 * i - 1) System.out.print("*");
                    else System.out.print(" ");
                }
                System.out.println();
            }

            for (int i = n - 1; i >= 1; i--) {
                for (int s = 1; s <= n - i; s++) System.out.print(" ");
                for (int j = 1; j <= 2 * i - 1; j++) {
                    if (j == 1 || j == 2 * i - 1) System.out.print("*");
                    else System.out.print(" ");
                }
                System.out.println();
            }
        }
        sc.close();
    }
}
