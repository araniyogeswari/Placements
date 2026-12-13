
import java.util.Scanner;

class TransposeSymmetric {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[][] a = new int[n][n];
        boolean symmetric = true;

        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                a[i][j] = sc.nextInt();

        System.out.println("Transpose:");

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(a[j][i] + " ");

                if (a[i][j] != a[j][i])
                    symmetric = false;
            }
            System.out.println();
        }

        System.out.println(symmetric ? "Symmetric: Yes" : "Symmetric: No");
    }
}
