import java.util.Scanner;

public class MatrixDiagonalAnalysis {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter order of square matrix: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Order must be positive.");
            sc.close();
            return;
        }

        int[][] matrix = new int[n][n];
        System.out.println("Enter matrix elements:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) matrix[i][j] = sc.nextInt();
        }

        long primary = 0, secondary = 0;
        for (int i = 0; i < n; i++) {
            primary += matrix[i][i];
            secondary += matrix[i][n - 1 - i];
        }

        System.out.println("Primary diagonal sum: " + primary);
        System.out.println("Secondary diagonal sum: " + secondary);

        if (primary > secondary) System.out.println("Primary diagonal is larger.");
        else if (secondary > primary) System.out.println("Secondary diagonal is larger.");
        else System.out.println("Both diagonal sums are equal.");

        sc.close();
    }
}
